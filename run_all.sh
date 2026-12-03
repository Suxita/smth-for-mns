#!/bin/sh
# Compile and run all three tasks
cd "$(dirname "$0")"
for d in Week*/Task*; do
  t=$(basename "$d")
  echo "=== $d"
  (cd "$d" && javac "$t.java" && java "$t")
done
