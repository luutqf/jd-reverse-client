#!/usr/bin/env python3
"""CLI 管理：查看还原进度 / 搜索包 / 浏览索引。

用法：
    python3 manage.py stats
    python3 manage.py packages [--status restored|unrestored] [--query 关键字] [--limit 30]
    python3 manage.py mapping
    python3 manage.py search 关键字
"""
import argparse
import json
import os
import sys

ROOT = os.path.dirname(os.path.abspath(__file__))
DATA = os.path.join(ROOT, 'app', 'src', 'main', 'assets', 'data')


def load(name):
    path = os.path.join(DATA, name)
    if not os.path.exists(path):
        sys.exit(f'缺少 {path}，请先运行 python3 export_data.py --repo ../jd-reverse')
    with open(path, encoding='utf-8') as fh:
        return json.load(fh)


def cmd_stats(_):
    s = load('stats.json')
    c = s.get('coverage', {})
    print(f"仓库: {s['repo']['name']} ({s['repo']['url']})")
    lc = s['repo'].get('last_commit') or {}
    if lc:
        print(f"最后提交: {lc.get('hash')} {lc.get('message')} ({lc.get('date')})")
    print(f"混淆顶层包: {s['obf_packages']}    混淆类: {s['obf_classes']}")
    print(f"已还原包: {s['restored_packages']}    未还原包: {s['unrestored_packages']}    "
          f"包还原率: {s['restored_ratio']}%")
    print(f"readable Java: {s['readable_java']}    已还原 java: {s['restored_java']}")
    print(f"INDEX 条目: {s['index_rows']}    docs 批次: {s['docs_batches']}    "
          f"ROUNDS: {s['rounds']}    NATIVE 小节: {s['native_sections']}")
    if c:
        print('覆盖指标: ' + '; '.join(f'{k}={v}' for k, v in c.items()))
    done = s['restored_packages']
    total = s['obf_packages'] or 1
    bar = '█' * int(done / total * 40) + '░' * (40 - int(done / total * 40))
    print(f'进度: [{bar}] {done}/{total}')


def cmd_packages(args):
    pkgs = load('packages.json')
    if args.status:
        pkgs = [p for p in pkgs if p['status'] == args.status]
    if args.query:
        q = args.query.lower()
        pkgs = [p for p in pkgs if q in p['obf_package'].lower()
                or q in (p.get('semantic_package') or '').lower()]
    for p in pkgs[:args.limit]:
        sem = p.get('semantic_package') or '—'
        print(f"{p['obf_package']:<6} 类 {p['class_count']:>4}  已还原 java {p['restored_java']:>3}  "
              f"{p['status']:<10} {sem}")
    print(f'共 {len(pkgs)} 个包（显示 {min(len(pkgs), args.limit)}）')


def cmd_mapping(_):
    for m in load('mapping.json'):
        print(f"{m['obf']:<4} -> {m['semantic']:<45} 类 {m['class_count']:>3} "
              f"java {m['restored_java']:>2}  {m['desc']}")


def cmd_search(args):
    q = args.query.lower()
    pkgs = [p for p in load('packages.json')
            if q in p['obf_package'] or q in (p.get('semantic_package') or '').lower()]
    idx = [r for r in load('index.json')
           if q in r['path'].lower() or q in r['orig'].lower() or q in r['desc'].lower()]
    docs = [d for d in load('docs.json') if q in d['path'].lower() or q in d['title'].lower()]
    print(f'== 包（{len(pkgs)}）')
    for p in pkgs[:20]:
        print(f"  {p['obf_package']}  {p['class_count']} 类  {p.get('semantic_package') or ''}")
    print(f'== INDEX（{len(idx)}）')
    for r in idx[:20]:
        print(f"  #{r['num']} {r['path']}  {r['desc'][:60]}")
    print(f'== 文档（{len(docs)}）')
    for d in docs[:20]:
        print(f"  [{d['group']}] {d['path']}  {d['title']}")


def main():
    ap = argparse.ArgumentParser()
    sub = ap.add_subparsers(dest='cmd', required=True)
    sub.add_parser('stats').set_defaults(fn=cmd_stats)
    p = sub.add_parser('packages')
    p.add_argument('--status', choices=['restored', 'unrestored'])
    p.add_argument('--query')
    p.add_argument('--limit', type=int, default=30)
    p.set_defaults(fn=cmd_packages)
    sub.add_parser('mapping').set_defaults(fn=cmd_mapping)
    s = sub.add_parser('search')
    s.add_argument('query')
    s.set_defaults(fn=cmd_search)
    args = ap.parse_args()
    args.fn(args)
    return 0


if __name__ == '__main__':
    sys.exit(main())
