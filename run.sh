#!/usr/bin/env sh
set -eu

# Run the JavaFX demo gallery from any working directory.
ROOT_DIR=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
cd "$ROOT_DIR"
exec mvn javafx:run "$@"
