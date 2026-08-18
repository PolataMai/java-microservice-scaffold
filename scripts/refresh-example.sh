#!/bin/sh
set -eu

project_dir=$(CDPATH= cd -- "$(dirname -- "$0")/.." && pwd)
example="$project_dir/examples/work-item-service"

cd "$project_dir"
./mvnw --batch-mode package -DskipTests

if [ -e "$example" ]; then
  rm -rf "$example"
fi

java -jar scaffold-cli/target/jms.jar create work-item-service \
  --group-id dev.example \
  --features mysql,redis,dubbo \
  --description "Complete DDD sample with optional infrastructure adapters." \
  --output "$project_dir/examples" \
  --skip-verify

printf '%s\n' "Refreshed $example"
