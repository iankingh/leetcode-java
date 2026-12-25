#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
tmp=$(mktemp -d)
trap 'rm -rf "$tmp"' EXIT
for file in [0-9]*.java; do
  number=${file%%.*}
  dir="$tmp/$number"
  mkdir "$dir"
  sources=("$file" tests/ListNode.java)
  if [[ -f "tests/Case$number.java" ]]; then
    sources+=("tests/Case$number.java")
  fi
  javac -d "$dir" "${sources[@]}"
  if [[ -f "$dir/Case$number.class" ]]; then
    java -ea -cp "$dir" "Case$number"
  fi
  echo "OK $file"
done
