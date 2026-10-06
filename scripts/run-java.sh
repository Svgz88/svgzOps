#!/usr/bin/env bash
set -euo pipefail 

# Här hittas den absoluta sökvägen där detta skript ligger.
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

#Här backar vi ett steg till svgzOps eftersom scriptet ligger i scripts.
cd "$SCRIPT_DIR/.."

#Här sätts igång databasen i en container.
docker compose --env-file app/.env up -d

#Här flyttar vi till app där java appen ligger och körs den.
cd app && ./mvnw spring-boot:run
