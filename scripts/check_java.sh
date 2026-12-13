#!/usr/bin/env bash
# 对 readable/ 下还原源码做 Java 语法检查（仅语义化参考源码，不要求可链接编译）。
set -uo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
cd "$ROOT"
TMP="$(mktemp -d)"
trap 'rm -rf "$TMP"' EXIT
find readable -name '*.java' -print0 | xargs -0 -n1 echo > "$TMP/files.txt"
javac -proc:none -d "$TMP/out" @"$TMP/files.txt" 2> "$TMP/err.txt" || true
COUNT=$(grep -cE "error: (illegal|expected|unclosed|reached end|class, interface|not a statement|';')" "$TMP/err.txt" || true)
echo "java 文件: $(wc -l < "$TMP/files.txt" | tr -d ' ')  语法错误: ${COUNT:-0}"
if [ "${COUNT:-0}" -ne 0 ]; then
  grep -E "error: (illegal|expected|unclosed|reached end|class, interface|not a statement|';')" "$TMP/err.txt" | head -10
  exit 1
fi
echo "语法检查通过"
