#!/usr/bin/env bash
set -euo pipefail
jar=${1:?Indique la ruta del JAR}
staging=$(mktemp -d)
cp "$jar" "$staging/sate.jar"
java -cp "$staging/sate.jar" co.edu.uniajc.sate.controller.AlertaHttpServer >"$staging/api.log" 2>&1 &
pid=$!
limpiar() {
  kill "$pid" 2>/dev/null || true
  wait "$pid" 2>/dev/null || true
  cat "$staging/api.log"
  rm -rf "$staging"
}
trap limpiar EXIT
api=http://127.0.0.1:8080/api
for intento in {1..50}; do
  if ! kill -0 "$pid" 2>/dev/null; then exit 1; fi
  if grep -q 'http://127.0.0.1:' "$staging/api.log"; then break; fi
  sleep 0.1
done
grep -q 'http://127.0.0.1:' "$staging/api.log"
comprobar() {
  curl --fail --silent --show-error -X POST "$api/$1" |
    python3 -c 'import json, sys; alerta=json.load(sys.stdin)["alerta"]; assert (alerta or {}).get("tipoAlerta") == sys.argv[1], alerta' "$2"
  echo "Verificado: $2"
}
comprobar 'notas?idEstudiante=1&actividad=parcial&nota=2.9' AMARILLA
comprobar 'asistencias?idEstudiante=1&fecha=2026-11-30&presente=false' ROJA
comprobar 'asistencias?idEstudiante=1&fecha=2026-11-30&presente=true' AMARILLA
