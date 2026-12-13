/* jd-reverse-client 前端逻辑：加载 export_data.py 导出的 JSON 并渲染各视图。 */
const state = {
  stats: null,
  packages: [],
  mapping: [],
  index: [],
  docs: [],
  javaPackages: [],
  pkgView: { query: '', status: '', sort: 'class_count', limit: 100 },
  idxView: { query: '', limit: 100 },
  javaView: { query: '' },
};

const $ = (sel) => document.querySelector(sel);
const el = (tag, cls, text) => {
  const node = document.createElement(tag);
  if (cls) node.className = cls;
  if (text !== undefined) node.textContent = text;
  return node;
};

async function loadJSON(name) {
  const res = await fetch(`data/${name}?t=${Date.now()}`);
  if (!res.ok) throw new Error(`${name}: HTTP ${res.status}`);
  return res.json();
}

async function loadAll() {
  try {
    const [stats, packages, mapping, index, docs, javaPackages] = await Promise.all([
      loadJSON('stats.json'), loadJSON('packages.json'),
      loadJSON('mapping.json'), loadJSON('index.json'), loadJSON('docs.json'),
      loadJSON('java_packages.json'),
    ]);
    Object.assign(state, { stats, packages, mapping, index, docs, javaPackages });
    renderAll();
    setStatus('');
  } catch (e) {
    setStatus(`数据加载失败：${e.message}（请先运行 python3 export_data.py --repo ../jd-reverse）`);
  }
}

function setStatus(msg) {
  let node = $('#status');
  if (!node) {
    node = el('div', 'muted');
    node.id = 'status';
    node.style.margin = '0 0 12px';
    $('main').prepend(node);
  }
  node.textContent = msg;
  node.style.display = msg ? 'block' : 'none';
}

function renderAll() {
  renderDashboard();
  renderPackages();
  renderJava();
  renderMapping();
  renderIndex();
  renderDocs();
  const repo = state.stats.repo || {};
  $('#repoLink').href = repo.url || '#';
  $('#repoLink').textContent = `${repo.name || 'jd-reverse'} ↗`;
}

/* ---------- 仪表盘 ---------- */
function renderDashboard() {
  const s = state.stats;
  const cards = [
    ['混淆包', s.obf_packages, 'App 混淆顶层包（1–3 位小写/数字）'],
    ['混淆类', s.obf_classes.toLocaleString(), '上述包内 Java 类总数'],
    ['已还原包', s.restored_packages, `语义包 com.jd.security.jdguard.*（${s.restored_ratio}%）`],
    ['readable Java', s.readable_java, '可读化代码文件'],
    ['INDEX 条目', s.index_rows, '语义化索引条目'],
    ['批次 / 轮次', `${s.docs_batches} / ${s.rounds}`, 'READABILITY 批次 / ROUNDS 轮次'],
    ['NATIVE 小节', s.native_sections, '逆向笔记 §10.x'],
    ['Java 源码包', (s.code && s.code.java_packages) || '—', '本地 readable/ 包数（含 Java 还原源码）'],
  ];
  const wrap = $('#statCards');
  wrap.innerHTML = '';
  for (const [label, value, hint] of cards) {
    const card = el('div', 'card');
    card.append(el('div', 'label', label), el('div', 'value', String(value)), el('div', 'hint', hint));
    wrap.append(card);
  }
  const pct = Math.min(100, s.restored_ratio || 0);
  $('#progressBar').style.width = `${pct}%`;
  $('#progressText').textContent =
    `${s.restored_packages}/${s.obf_packages} 个包已还原（${s.restored_ratio}%），` +
    `已还原 java ${s.restored_java} 个；未还原 ${s.unrestored_packages} 个包待分批处理。`;

  const repo = s.repo || {};
  const lc = repo.last_commit || {};
  const kv = $('#repoInfo');
  kv.innerHTML = '';
  const rows = [
    ['仓库', repo.url || '—'],
    ['分支', repo.branch || '—'],
    ['最后提交', lc.hash ? `${lc.hash} · ${lc.message}` : '—'],
    ['提交时间', lc.date || '—'],
    ['数据导出', s.generated_by || '—'],
  ];
  for (const [k, v] of rows) {
    kv.append(el('div', 'k', k), el('div', 'v', String(v)));
  }
  const cov = $('#coverageInfo');
  cov.innerHTML = '';
  const cv = s.coverage || {};
  const keys = ['readable/ Java 文件', '其中语义化命名类（非混淆短名）', 'readable/ 文档（md）',
    'readable/INDEX.md 条目', 'docs/READABILITY.md 批次', 'reports/ROUNDS.md 轮次', 'NATIVE.md 章节'];
  if (!keys.some((k) => k in cv)) {
    cov.append(el('div', 'muted', '（COVERAGE 指标未解析，见 jd-reverse reports/COVERAGE.md）'));
  }
  for (const k of keys) {
    if (k in cv) cov.append(el('div', 'k', k), el('div', 'v', cv[k]));
  }
}

/* ---------- Java 源码 ---------- */
function renderJava() {
  const q = state.javaView.query.toLowerCase();
  let rows = state.javaPackages.slice();
  if (q) rows = rows.filter((p) => p.path.toLowerCase().includes(q) || p.package.toLowerCase().includes(q));
  const tbody = $('#javaTable tbody');
  tbody.innerHTML = '';
  for (const p of rows) {
    const tr = el('tr');
    const tdp = el('td', 'mono');
    const a = el('a', '', p.path || p.package);
    a.href = p.url; a.target = '_blank'; a.rel = 'noreferrer';
    tdp.append(a);
    tr.append(tdp);
    tr.append(el('td', 'mono', String(p.files)));
    tr.append(el('td', 'mono', p.names.slice(0, 6).join(', ') + (p.names.length > 6 ? ' …' : '')));
    const repo = el('td');
    const link = el('a', '', '查看');
    link.href = p.url; link.target = '_blank'; link.rel = 'noreferrer';
    repo.append(link);
    tr.append(repo);
    tbody.append(tr);
  }
  $('#javaCount').textContent = `共 ${rows.length} 个包 / ${rows.reduce((n, p) => n + p.files, 0)} 个 java 文件`;
}

/* ---------- 包清单 ---------- */
function filteredPackages() {
  const { query, status, sort } = state.pkgView;
  let rows = state.packages.slice();
  if (status) rows = rows.filter((p) => p.status === status);
  if (query) {
    const q = query.toLowerCase();
    rows = rows.filter((p) =>
      p.obf_package.toLowerCase().includes(q) ||
      (p.semantic_package || '').toLowerCase().includes(q));
  }
  rows.sort((a, b) => {
    if (sort === 'obf_package') return a.obf_package.localeCompare(b.obf_package);
    return (b[sort] || 0) - (a[sort] || 0);
  });
  return rows;
}

function renderPackages() {
  const rows = filteredPackages();
  const show = rows.slice(0, state.pkgView.limit);
  const tbody = $('#pkgTable tbody');
  tbody.innerHTML = '';
  const frag = document.createDocumentFragment();
  for (const p of show) {
    const tr = el('tr');
    tr.append(el('td', 'mono', p.obf_package));
    tr.append(el('td', 'mono', String(p.class_count)));
    const sem = el('td', 'mono');
    if (p.semantic_package) {
      const a = el('a', '', p.semantic_package);
      a.href = `https://github.com/luutqf/jd-reverse/tree/main/readable/${p.semantic_package.replace(/\./g, '/')}`;
      a.target = '_blank'; a.rel = 'noreferrer';
      sem.append(a);
    } else sem.textContent = '—';
    tr.append(sem);
    tr.append(el('td', 'mono', String(p.restored_java)));
    const td = el('td');
    td.append(el('span', `badge ${p.status === 'restored' ? 'ok' : 'no'}`,
      p.status === 'restored' ? '已还原' : '未还原'));
    tr.append(td);
    frag.append(tr);
  }
  tbody.append(frag);
  $('#pkgCount').textContent = `共 ${rows.length} 个包（显示 ${show.length}）`;
  $('#pkgMore').disabled = show.length >= rows.length;
}

/* ---------- 包名映射 ---------- */
function renderMapping() {
  const tbody = $('#mapTable tbody');
  tbody.innerHTML = '';
  for (const m of state.mapping) {
    const tr = el('tr');
    tr.append(el('td', 'mono', m.obf));
    const sem = el('td', 'mono');
    const a = el('a', '', m.semantic);
    a.href = m.github_url; a.target = '_blank'; a.rel = 'noreferrer';
    sem.append(a);
    tr.append(sem);
    tr.append(el('td', 'mono', String(m.class_count)));
    tr.append(el('td', 'mono', String(m.restored_java)));
    tr.append(el('td', '', m.desc));
    tbody.append(tr);
  }
}

/* ---------- 语义化索引 ---------- */
function filteredIndex() {
  const q = state.idxView.query.toLowerCase();
  if (!q) return state.index;
  return state.index.filter((r) =>
    r.path.toLowerCase().includes(q) || r.orig.toLowerCase().includes(q) ||
    r.desc.toLowerCase().includes(q));
}

function renderIndex() {
  const rows = filteredIndex();
  const show = rows.slice(0, state.idxView.limit);
  const tbody = $('#idxTable tbody');
  tbody.innerHTML = '';
  for (const r of show) {
    const tr = el('tr');
    tr.append(el('td', 'mono', String(r.num)));
    const td = el('td', 'mono');
    const a = el('a', '', r.path);
    a.href = r.file_url; a.target = '_blank'; a.rel = 'noreferrer';
    td.append(a);
    tr.append(td);
    tr.append(el('td', 'mono', r.orig.replaceAll('`', '')));
    tr.append(el('td', '', r.desc));
    tbody.append(tr);
  }
  $('#idxCount').textContent = `共 ${rows.length} 条（显示 ${show.length}）`;
  $('#idxMore').disabled = show.length >= rows.length;
}

/* ---------- 文档 ---------- */
function renderDocs() {
  const q = ($('#docSearch').value || '').toLowerCase();
  const docs = q
    ? state.docs.filter((d) => d.path.toLowerCase().includes(q) || d.title.toLowerCase().includes(q))
    : state.docs;
  const groups = {};
  for (const d of docs) (groups[d.group] = groups[d.group] || []).push(d);
  const wrap = $('#docList');
  wrap.innerHTML = '';
  for (const group of Object.keys(groups)) {
    const box = el('div', 'doc-group');
    box.append(el('h3', '', `${group}/（${groups[group].length}）`));
    const ul = el('ul');
    for (const d of groups[group]) {
      const li = el('li');
      const a = el('a', '', d.title);
      a.href = d.url; a.target = '_blank'; a.rel = 'noreferrer';
      li.append(a, el('span', 'path', d.path));
      ul.append(li);
    }
    box.append(ul);
    wrap.append(box);
  }
  $('#docCount').textContent = `共 ${docs.length} 份文档`;
}

/* ---------- 事件 ---------- */
function bindEvents() {
  $('#tabs').addEventListener('click', (e) => {
    const btn = e.target.closest('button[data-view]');
    if (!btn) return;
    document.querySelectorAll('#tabs button').forEach((b) => b.classList.toggle('active', b === btn));
    document.querySelectorAll('.view').forEach((v) => v.classList.remove('active'));
    $(`#view-${btn.dataset.view}`).classList.add('active');
  });
  $('#reload').addEventListener('click', loadAll);
  $('#pkgSearch').addEventListener('input', (e) => {
    state.pkgView.query = e.target.value.trim();
    state.pkgView.limit = 100;
    renderPackages();
  });
  $('#pkgStatus').addEventListener('change', (e) => {
    state.pkgView.status = e.target.value;
    state.pkgView.limit = 100;
    renderPackages();
  });
  $('#pkgSort').addEventListener('change', (e) => {
    state.pkgView.sort = e.target.value;
    renderPackages();
  });
  $('#pkgMore').addEventListener('click', () => {
    state.pkgView.limit += 200;
    renderPackages();
  });
  $('#idxSearch').addEventListener('input', (e) => {
    state.idxView.query = e.target.value.trim();
    state.idxView.limit = 100;
    renderIndex();
  });
  $('#idxMore').addEventListener('click', () => {
    state.idxView.limit += 200;
    renderIndex();
  });
  $('#docSearch').addEventListener('input', renderDocs);
  $('#javaSearch').addEventListener('input', (e) => {
    state.javaView.query = e.target.value.trim();
    renderJava();
  });
}

document.addEventListener('DOMContentLoaded', () => {
  bindEvents();
  loadAll();
});
