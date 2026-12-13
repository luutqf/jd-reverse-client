#!/usr/bin/env bash
# 从 jd-reverse 同步还原后的 Java 源码（readable/）到本客户端项目。
# 用法：scripts/sync_readable.sh [jd-reverse 路径，默认 ../jd-reverse]
set -euo pipefail
SRC="${1:-../jd-reverse}"
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
DEST="$ROOT/readable"
if [ ! -d "$SRC/readable" ]; then
  echo "找不到 $SRC/readable（请传入 jd-reverse 仓库路径）" >&2
  exit 1
fi
rsync -a --delete --exclude '.git' "$SRC/readable/" "$DEST/"
echo "已同步：$SRC/readable -> readable/"
echo "java 文件：$(find "$DEST" -name '*.java' | wc -l | tr -d ' ')  文档：$(find "$DEST" -name '*.md' | wc -l | tr -d ' ')"
