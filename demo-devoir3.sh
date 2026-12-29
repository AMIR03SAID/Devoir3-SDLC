#!/bin/bash
# Démonstration des fonctionnalités du Devoir 3 (nécessite jq). API sur http://localhost:8080
B=http://localhost:8080/api; H='Content-Type: application/json'
t() { echo; echo "=== $*"; }

U=$(curl -s -X POST $B/users -H "$H" -d '{"title":"dr","firstName":"Sara","lastName":"Alami","email":"sara'$RANDOM'@mail.com","organization":"INPT","dateOfBirth":"1995-04-12"}' | jq -r .id)
for i in 1 2 3; do
  curl -s -X POST $B/models -H "$H" -d "{\"name\":\"resnet$i\",\"description\":\"Classifieur d'images numero $i\",\"framework\":\"pytorch\",\"version\":\"1.$i.0\",\"tags\":[\"vision\"],\"downloads\":$((i*100)),\"owner\":$U}" > /dev/null
done
M=$(curl -s -X POST $B/models -H "$H" -d "{\"name\":\"churn-xgb\",\"description\":\"Prediction du churn clients\",\"framework\":\"xgboost\",\"version\":\"2.0.0\",\"tags\":[\"tabular\"],\"owner\":$U}" | jq -r .id)
curl -s -X POST $B/evaluations -H "$H" -d "{\"metric\":\"accuracy\",\"value\":0.93,\"datasetName\":\"ImageNet\",\"author\":$U,\"model\":$M}" > /dev/null
curl -s -X POST $B/evaluations -H "$H" -d "{\"metric\":\"rmse\",\"value\":0.42,\"datasetName\":\"Churn-2026\",\"author\":$U,\"model\":$M}" > /dev/null

t "1. Pagination : page+limit"; curl -s "$B/models?page=0&limit=2" | jq '{total,page,limit,n:(.data|length)}'
t "1. Pagination : offset+limit";  curl -s "$B/models?offset=2&limit=2" | jq '{total,page,limit,n:(.data|length)}'
t "1. Tri"; curl -s "$B/models?sort=downloads,desc&limit=3" | jq '[.data[]|{name,downloads}]'
t "1. Filtre framework"; curl -s "$B/models?framework=xgboost" | jq '[.data[].name]'
t "1. Recherche (nom ou description)"; curl -s "$B/models?q=churn" | jq '[.data[].name]'
t "1. Filtre évaluations par métrique"; curl -s "$B/evaluations?metric=rmse" | jq '[.data[]|{metric,value}]'

t "2. Version dans l'URI : v1 (sans liens) puis v2 (avec liens)"
curl -s "$B/v1/models/$M" | jq 'has("_links")'; curl -s "$B/v2/models/$M" | jq 'has("_links")'
t "2. Version par en-tête X-API-Version"
curl -si -H "X-API-Version: 1" "$B/models/$M" | grep -i "^X-API-Version"; curl -s -H "X-API-Version: 1" "$B/models/$M" | jq 'has("_links")'
t "2. Version inconnue"; curl -s "$B/v3/models" | jq

t "3. Négociation de contenu : JSON"; curl -s -H "Accept: application/json" "$B/models?limit=2" | head -c 200; echo
t "3. CSV"; curl -s -H "Accept: text/csv" "$B/models?limit=2"
t "3. XML"; curl -s -H "Accept: application/xml" "$B/models/$M"; echo
t "3. Coefficients q (CSV préféré)"; curl -si -H "Accept: application/json;q=0.3, text/csv;q=0.9" "$B/models?limit=1" | grep -i "^Content-Type"
t "3. Format non supporté (406)"; curl -s -H "Accept: application/pdf" "$B/models" | jq -c '{status,error}'

t "4. CORS : origine autorisée"; curl -si -H "Origin: http://localhost:5173" "$B/models?limit=1" | grep -i "access-control"
t "4. CORS : preflight"; curl -si -X OPTIONS -H "Origin: http://localhost:5173" -H "Access-Control-Request-Method: PATCH" "$B/models/$M" | grep -i "access-control"
t "4. CORS : origine refusée"; curl -si -H "Origin: http://evil.example" "$B/models?limit=1" | head -1

t "5. Cache : Cache-Control, ETag, Vary"; curl -si "$B/models/$M" | grep -iE "^(cache-control|etag|vary)"
ET=$(curl -si "$B/models/$M" | grep -i "^etag" | cut -d' ' -f2 | tr -d '\r')
t "5. Requête conditionnelle (304)"; curl -si -H "If-None-Match: $ET" "$B/models/$M" | head -1

t "6. Compression : gzip"; curl -s -o /dev/null -D - -H "Accept-Encoding: gzip" "$B/models?limit=10" | grep -iE "content-(encoding|length)"
t "6. Compression : deflate"; curl -s -o /dev/null -D - -H "Accept-Encoding: deflate" "$B/models?limit=10" | grep -iE "content-(encoding|length)"
t "6. Coefficients q"; curl -s -o /dev/null -D - -H "Accept-Encoding: gzip;q=0.4, deflate;q=0.9" "$B/models?limit=10" | grep -i "content-encoding"
t "6. Sans compression"; curl -s -o /dev/null -D - -H "Accept-Encoding: identity" "$B/models?limit=10" | grep -ic "content-encoding"

t "7. i18n : français"; curl -s -H "Accept-Language: fr" "$B/models/99999" | jq -c '{error,message}'
t "7. i18n : anglais";  curl -s -H "Accept-Language: en" "$B/models/99999" | jq -c '{error,message}'
t "7. i18n : ?lang=fr (priorité sur l'en-tête)"; curl -s -H "Accept-Language: en" "$B/models/99999?lang=fr" | jq -c '{message}'
t "7. Dates fr / en"; curl -s "$B/users/$U?lang=fr" | jq -c '{dateOfBirth,registerDate}'; curl -s "$B/users/$U?lang=en" | jq -c '{dateOfBirth,registerDate}'

t "8. HATEOAS : point d'entrée"; curl -s "$B" | jq
t "8. HATEOAS : liens d'un modèle"; curl -s "$B/models/$M" | jq '._links'
t "8. HATEOAS : liens de pagination + en-tête Link"; curl -s "$B/models?limit=2" | jq '._links'; curl -si "$B/models?limit=2" | grep -i "^link"

t "9. Swagger UI : http://localhost:8080/swagger-ui.html"; curl -s -o /dev/null -w "%{http_code}\n" http://localhost:8080/swagger-ui.html
t "9. Spécification OpenAPI"; curl -s http://localhost:8080/v3/api-docs | jq '{openapi,title:.info.title,paths:(.paths|length)}'
