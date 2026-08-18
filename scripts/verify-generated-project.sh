#!/bin/sh
set -eu

project_dir=$(CDPATH= cd -- "$(dirname -- "$0")/.." && pwd)
smoke_root=$(mktemp -d "${TMPDIR:-/tmp}/jms-smoke.XXXXXX")
smoke_port=${SMOKE_PORT:-18080}
app_pid=""

cleanup() {
  if [ -n "$app_pid" ]; then
    kill "$app_pid" 2>/dev/null || true
    wait "$app_pid" 2>/dev/null || true
  fi
  rm -rf "$smoke_root"
}
trap cleanup EXIT INT TERM

cd "$project_dir"
if [ "${SKIP_SCAFFOLD_BUILD:-0}" != "1" ]; then
  ./mvnw --batch-mode package -DskipTests
fi

java -jar scaffold-cli/target/jms.jar create smoke-service \
  --group-id com.example \
  --features mysql,redis,dubbo \
  --output "$smoke_root" \
  --skip-verify

generated="$smoke_root/smoke-service"
cd "$generated"
./mvnw --batch-mode verify

java -jar target/smoke-service-0.0.1-SNAPSHOT.jar --server.port="$smoke_port" \
  >"$smoke_root/application.log" 2>&1 &
app_pid=$!

attempt=0
health=""
while [ "$attempt" -lt 60 ]; do
  if health=$(curl --fail --silent "http://127.0.0.1:$smoke_port/actuator/health" 2>/dev/null); then
    break
  fi
  if ! kill -0 "$app_pid" 2>/dev/null; then
    printf '%s\n' 'Generated application stopped before becoming healthy.' >&2
    sed -n '1,200p' "$smoke_root/application.log" >&2
    exit 1
  fi
  attempt=$((attempt + 1))
  sleep 1
done

printf '%s' "$health" | grep -q '"status":"UP"'
printf '%s\n' "Generated project smoke verification passed: $health"
