#!/usr/bin/env python3
"""从 jd-reverse 仓库导出客户端所需数据（docs/data/*.json）。

用法：
    python3 export_data.py --repo ../jd-reverse [--out docs/data]

数据：
    stats.json     仪表盘统计
    packages.json  全量混淆包清单 + 还原状态
    mapping.json   混淆包 → 语义包映射（含 JDG 说明）
    index.json     readable/INDEX.md 条目
    docs.json      docs/readable/reports 的 Markdown 文档导航
"""
import argparse
import csv
import json
import os
import re
import subprocess
import sys

ROOT = os.path.dirname(os.path.abspath(__file__))
REPO_URL = 'https://github.com/luutqf/jd-reverse'
CLIENT_URL = 'https://github.com/luutqf/jd-reverse-client'
BRANCH = 'main'
CLIENT_READABLE = os.path.join(os.path.dirname(os.path.abspath(__file__)), 'readable')


def count_java(base):
    n = 0
    for _, _, files in os.walk(base):
        n += sum(1 for f in files if f.endswith('.java'))
    return n


def count_lines_matching(path, pattern):
    if not os.path.exists(path):
        return 0
    n = 0
    with open(path, encoding='utf-8', errors='ignore') as fh:
        for line in fh:
            if re.match(pattern, line):
                n += 1
    return n


def git_last_commit(repo):
    try:
        out = subprocess.run(['git', '-C', repo, 'log', '-1', '--format=%h|%s|%ci'],
                             capture_output=True, text=True)
        if out.returncode == 0 and out.stdout.strip():
            parts = out.stdout.strip().split('|')
            return {'hash': parts[0], 'message': parts[1],
                    'date': parts[2] if len(parts) > 2 else ''}
    except OSError:
        pass
    return {}


def parse_coverage(path):
    """从 reports/COVERAGE.md 的 AUTO:scale 表提取指标。"""
    out = {}
    if not os.path.exists(path):
        return out
    text = open(path, encoding='utf-8', errors='ignore').read()
    m = re.search(r'<!-- AUTO:scale -->(.*?)<!-- /AUTO:scale -->', text, re.S)
    if not m:
        return out
    for line in m.group(1).splitlines():
        mm = re.match(r'\|\s*([^|]+?)\s*\|\s*\**([\d,]+)', line)
        if mm:
            out[mm.group(1).strip()] = mm.group(2).replace(',', '')
    return out


def parse_index(path):
    rows = []
    if not os.path.exists(path):
        return rows
    with open(path, encoding='utf-8', errors='ignore') as fh:
        for line in fh:
            if not line.lstrip().startswith('|'):
                continue
            cells = [c.strip() for c in line.strip().strip('|').split('|')]
            if len(cells) < 3 or not cells[0].isdigit():
                continue
            m = re.match(r'`([^`]+)`', cells[1])
            file_path = m.group(1) if m else cells[1]
            rows.append({
                'num': int(cells[0]),
                'path': file_path,
                'orig': cells[2].replace('`', ''),
                'desc': cells[3] if len(cells) > 3 else '',
                'round': cells[4] if len(cells) > 4 else '',
                'file_url': f'{REPO_URL}/blob/{BRANCH}/' + file_path,
            })
    return rows


def doc_title(path):
    try:
        with open(path, encoding='utf-8', errors='ignore') as fh:
            for line in fh:
                if line.startswith('# '):
                    return line[2:].strip()
                if line.strip() and not line.startswith('>'):
                    break
    except OSError:
        pass
    return os.path.basename(path)


def collect_java_packages(readable_dir):
    """本地 readable/ 的 Java 包清单（包路径 → java 文件数 + 客户端仓库链接）。"""
    pkgs = []
    if not os.path.isdir(readable_dir):
        return pkgs
    for dirpath, _, files in os.walk(readable_dir):
        java = sorted(f for f in files if f.endswith('.java'))
        if not java:
            continue
        rel = os.path.relpath(dirpath, readable_dir).replace(os.sep, '/')
        if rel == '.':
            rel = ''
        pkgs.append({
            'package': rel.replace('/', '.') if rel else '(default)',
            'path': rel,
            'files': len(java),
            'names': [f[:-5] for f in java],
            'url': f'{CLIENT_URL}/tree/{BRANCH}/readable/' + (rel + '/' if rel else ''),
        })
    pkgs.sort(key=lambda x: (-x['files'], x['path']))
    return pkgs


def collect_docs(repo):
    docs = []
    for base in ['docs', 'readable', 'reports']:
        root = os.path.join(repo, base)
        if not os.path.isdir(root):
            continue
        for dirpath, _, files in os.walk(root):
            for f in sorted(files):
                if not f.endswith('.md'):
                    continue
                full = os.path.join(dirpath, f)
                rel = os.path.relpath(full, repo).replace(os.sep, '/')
                docs.append({
                    'group': base,
                    'path': rel,
                    'title': doc_title(full),
                    'url': f'{REPO_URL}/blob/{BRANCH}/{rel}',
                })
    docs.sort(key=lambda d: (d['group'], d['path']))
    return docs


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('--repo', default=os.path.join(os.path.dirname(ROOT), 'jd-reverse'))
    ap.add_argument('--out', default=os.path.join(ROOT, 'docs', 'data'))
    args = ap.parse_args()
    repo = os.path.abspath(args.repo)
    if not os.path.isdir(os.path.join(repo, 'readable')):
        sys.exit(f'不是 jd-reverse 仓库: {repo}')
    os.makedirs(args.out, exist_ok=True)

    # 包清单
    packages = []
    csv_path = os.path.join(repo, 'reports', 'package_inventory.csv')
    if os.path.exists(csv_path):
        with open(csv_path, encoding='utf-8', newline='') as fh:
            for row in csv.DictReader(fh):
                row['class_count'] = int(row.get('class_count') or 0)
                row['restored_java'] = int(row.get('restored_java') or 0)
                row['status'] = row.get('status') or 'unrestored'
                packages.append(row)

    # 映射
    mapping = []
    map_path = os.path.join(repo, 'readable', 'PACKAGE_MAP.json')
    if os.path.exists(map_path):
        data = json.load(open(map_path, encoding='utf-8'))
        pkg_by_obf = {p['obf_package']: p for p in packages}
        for obf, info in data.get('packages', {}).items():
            p = pkg_by_obf.get(obf, {})
            mapping.append({
                'obf': obf,
                'semantic': info.get('target', '').strip('/').replace('/', '.'),
                'semantic_path': info.get('target', '').strip('/'),
                'desc': info.get('desc', ''),
                'class_count': p.get('class_count', 0),
                'restored_java': p.get('restored_java', 0),
                'github_url': f'{REPO_URL}/tree/{BRANCH}/readable/' + info.get('target', '').strip('/'),
            })

    # 索引
    index = parse_index(os.path.join(repo, 'readable', 'INDEX.md'))

    # 统计
    java_packages = collect_java_packages(CLIENT_READABLE)
    code_stats = {
        'java': sum(p['files'] for p in java_packages),
        'java_packages': len(java_packages),
        'java_docs': sum(1 for dp, _, fs in os.walk(CLIENT_READABLE) for f in fs if f.endswith('.md'))
        if os.path.isdir(CLIENT_READABLE) else 0,
        'repo': f'{CLIENT_URL}/tree/{BRANCH}/readable',
    }
    obf_packages = len(packages)
    obf_classes = sum(p['class_count'] for p in packages)
    restored_pkgs = [p for p in packages if p['status'] == 'restored']
    stats = {
        'repo': {'name': 'jd-reverse', 'url': REPO_URL, 'branch': BRANCH,
                 'last_commit': git_last_commit(repo)},
        'generated_by': 'jd-reverse-client/export_data.py',
        'obf_packages': obf_packages,
        'obf_classes': obf_classes,
        'restored_packages': len(restored_pkgs),
        'unrestored_packages': obf_packages - len(restored_pkgs),
        'restored_ratio': round(len(restored_pkgs) / obf_packages * 100, 2) if obf_packages else 0,
        'restored_java': sum(p['restored_java'] for p in restored_pkgs),
        'readable_java': count_java(os.path.join(repo, 'readable')),
        'index_rows': len(index),
        'docs_batches': count_lines_matching(os.path.join(repo, 'docs', 'READABILITY.md'), r'^## 第'),
        'rounds': count_lines_matching(os.path.join(repo, 'reports', 'ROUNDS.md'), r'^## Round'),
        'native_sections': count_lines_matching(os.path.join(repo, 'NATIVE.md'), r'^###? 10\.\d+|^## §10\.'),
        'coverage': parse_coverage(os.path.join(repo, 'reports', 'COVERAGE.md')),
        'code': code_stats,
        'client_repo': {'name': 'jd-reverse-client', 'url': CLIENT_URL,
                        'readable_url': f'{CLIENT_URL}/tree/{BRANCH}/readable'},
    }

    docs = collect_docs(repo)

    payloads = {
        'stats.json': stats,
        'packages.json': packages,
        'mapping.json': mapping,
        'index.json': index,
        'docs.json': docs,
        'java_packages.json': java_packages,
    }
    for name, data in payloads.items():
        with open(os.path.join(args.out, name), 'w', encoding='utf-8', newline='\n') as fh:
            json.dump(data, fh, ensure_ascii=False, indent=1)
        print(f'写出 {os.path.join(args.out, name)}（{len(data) if isinstance(data, list) else "obj"}）')
    print(f'统计：混淆包 {obf_packages} / 类 {obf_classes} / 已还原包 {len(restored_pkgs)}')
    return 0


if __name__ == '__main__':
    sys.exit(main())
