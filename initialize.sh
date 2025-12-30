#!/usr/bin/env bash
set -euo pipefail

if [[ $# -ne 1 ]]; then
  echo "Usage: $0 <new-name>" >&2
  exit 1
fi

NEW="$1"
NEW_UPPER=$(printf "%s" "$NEW" | tr '[:lower:]' '[:upper:]')
NEW_CAP=${NEW^} # first letter uppercased, rest unchanged
ROOT="${ROOT_DIR:-.}"

# 1) Update file contents
# Skips .git by default via find’s -path check; adjust excludes if needed.
find "$ROOT" -type f ! -path "*/.git/*" -print0 |
  xargs -0 perl -0777 -pi -e \
    's/NETBOT/'"$NEW_UPPER"'/g;
     s/Netbot/'"$NEW_CAP"'/g;
     s/netbot/'"$NEW"'/g;'

# 2) Rename paths containing netbot (bottom-up to avoid collisions)
find "$ROOT" -depth -name '*netbot*' ! -path "*/.git/*" -print0 |
  while IFS= read -r -d '' path; do
    dir=$(dirname "$path")
    base=$(basename "$path")
    newbase=${base//NETBOT/$NEW_UPPER}
    newbase=${newbase//Netbot/$NEW_CAP}
    newbase=${newbase//netbot/$NEW}
    if [[ "$base" != "$newbase" ]]; then
      mv "$path" "$dir/$newbase"
    fi
  done

echo "Done. Replaced netbot variants with \"$NEW\" under $ROOT"