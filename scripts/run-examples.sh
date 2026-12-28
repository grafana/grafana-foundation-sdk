#!/usr/bin/env bash

# Exit on error. Append "|| true" if you expect an error.
set -o errexit
# Exit on error inside any functions or subshells.
set -o errtrace
# Do not allow use of undefined vars. Use ${VAR:-} to use an undefined VAR
set -o nounset
# Catch the error in case mysqldump fails (but gzip succeeds) in `mysqldump | gzip`
set -o pipefail

__dir="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
source "${__dir}/libs/logs.sh"

notice "Go"
${__dir}/examples/go.sh

notice "Java"
${__dir}/examples/java.sh

notice "PHP"
${__dir}/examples/php.sh

notice "Python"
${__dir}/examples/python.sh

notice "Typescript"
${__dir}/examples/typescript.sh
