#!/bin/bash
# Génération de code avec Swagger Codegen à partir de la documentation OpenAPI de l'API.
# Prérequis : l'API tourne sur http://localhost:8080 et Docker est installé.
set -e
cd "$(dirname "$0")"
curl -sf http://localhost:8080/v3/api-docs.yaml -o openapi.yaml
echo "Spécification récupérée : $(wc -l < openapi.yaml) lignes"

# Serveur Python / Flask (un autre langage et framework que Java / Spring Boot)
docker run --rm -v "$PWD:/local" swaggerapi/swagger-codegen-cli-v3 generate \
  -i /local/openapi.yaml -l python-flask -o /local/generated/python-flask-server

# (optionnel) client TypeScript
docker run --rm -v "$PWD:/local" swaggerapi/swagger-codegen-cli-v3 generate \
  -i /local/openapi.yaml -l typescript-fetch -o /local/generated/typescript-client

ls generated/python-flask-server
