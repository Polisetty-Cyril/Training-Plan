# Customer API requests (Day 4)

Base URL: http://localhost:8080/api/customers

## Create (expect 201)
curl -i -X POST http://localhost:8080/api/customers -H "Content-Type: application/json" -d '{"name":"Asha","email":"asha@x.com","phone":"9876543210"}'

## Create invalid (expect 400 + errors map)
curl -i -X POST http://localhost:8080/api/customers -H "Content-Type: application/json" -d '{"name":"","email":"nope","phone":"123"}'

## Broken JSON (expect 400)
curl -i -X POST http://localhost:8080/api/customers -H "Content-Type: application/json" -d '{"name":'

## Get missing (expect 404)
curl -i http://localhost:8080/api/customers/9999

## Non-numeric id (expect 400)
curl -i http://localhost:8080/api/customers/abc

## Update missing (expect 404)
curl -i -X PUT http://localhost:8080/api/customers/9999 -H "Content-Type: application/json" -d '{"name":"Asha","email":"asha@x.com","phone":"9876543210"}'

## Delete missing (expect 404)
curl -i -X DELETE http://localhost:8080/api/customers/9999

## List, page 2, size 10 (expect 200)
curl -s "http://localhost:8080/api/customers?page=2&size=10"

## Filter by name (expect 200)
curl -s "http://localhost:8080/api/customers?name=user2"

## Bad paging (expect 400)
curl -i "http://localhost:8080/api/customers?size=0"
curl -i "http://localhost:8080/api/customers?page=-1"