#!/bin/sh
set -eu

project_dir=$(CDPATH= cd -- "$(dirname -- "$0")/.." && pwd)
cd "$project_dir"

if command -v gitleaks >/dev/null 2>&1; then
  exec gitleaks git . --config .gitleaks.toml --redact --no-banner
fi

printf '%s\n' 'gitleaks is not installed; running the repository fallback scan.'

patterns='AKIA[0-9A-Z]{16}|gh[pousr]_[A-Za-z0-9]{30,}|sk-[A-Za-z0-9_-]{20,}|-----BEGIN ([A-Z ]+ )?PRIVATE KEY-----'
if git grep -IEn "$patterns" -- . ':!scripts/scan-secrets.sh'; then
  printf '%s\n' 'Potential sensitive value detected.' >&2
  exit 1
fi

printf '%s\n' 'Fallback sensitive information scan passed.'
