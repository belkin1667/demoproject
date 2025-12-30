#!/usr/bin/env bash
set -euo pipefail

if [[ $# -ne 1 ]]; then
  echo "Usage: $0 <new-name>" >&2
  exit 1
fi

NEW="$1"

if [[ ! "$NEW" =~ ^[a-z_-]+$ ]]; then
  echo "Error: name must contain only a-z, '-' or '_'." >&2
  exit 1
fi

NEW_UPPER=$(printf "%s" "$NEW" | tr '[:lower:]' '[:upper:]')
first_char=${NEW:0:1}
rest_chars=${NEW:1}
# capitalize first character (works on macOS bash 3.x)
NEW_CAP="$(printf "%s%s" "$(printf "%s" "$first_char" | tr '[:lower:]' '[:upper:]')" "$rest_chars")"
ROOT="${ROOT_DIR:-.}"

# 1) Update file contents
# Skips .git by default via find’s -path check; adjust excludes if needed.
find "$ROOT" -type f ! -path "*/.git/*" ! -name "initialize.sh" -print0 |
  xargs -0 perl -0777 -pi -e \
    's/DEMOPROJECT/'"$NEW_UPPER"'/g;
     s/Demoproject/'"$NEW_CAP"'/g;
     
     s/demoproject/'"$NEW"'/g;'

# 2) Rename paths containing demopproject (bottom-up to avoid collisions)
find "$ROOT" -depth -name '*demoproject*' ! -path "*/.git/*" -print0 |
  while IFS= read -r -d '' path; do
    dir=$(dirname "$path")
    base=$(basename "$path")
    newbase=${base//DEMOPROJECT/$NEW_UPPER}
    newbase=${newbase//Demoproject/$NEW_CAP}
    newbase=${newbase//demoproject/$NEW}
    if [[ "$base" != "$newbase" ]]; then
      mv "$path" "$dir/$newbase"
    fi
  done

echo "Done. Replaced demoproject variants with \"$NEW\" under $ROOT"