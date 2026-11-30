#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
TMP="$(mktemp -d)"; trap 'rm -rf "$TMP"' EXIT
for dir in modulos/*; do javac -d "$TMP" "$dir/Exemplo.java"; java -cp "$TMP" Exemplo >/dev/null; done
for dir in exercicios/*/*; do javac -d "$TMP" "$dir/Solucao.java"; java -cp "$TMP" Solucao >/dev/null; done
for dir in projetos/*; do
 for src in "$dir"/src/*.java; do
  cls="$(basename "$src" .java)"
  javac -d "$TMP" "$src" "$dir/test/${cls}Test.java"
  java -cp "$TMP" "${cls}Test"
 done
done
echo 'Verificação concluída.'
