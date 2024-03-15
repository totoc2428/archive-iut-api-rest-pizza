## Commandes :

curl -H 'Content-Type: application/json' -d {
"c_id":"10",
"date":"2024-03-10",
"state","DONE",
"client":"1",
"pizzas":"[1,2,3,4]"
}

curl --request POST \
 --url 'http://localhost:8080/sae401-pizza/commandes?key=d1049e08363631e11367c606488b40df' \
 --header 'Content-Type: application/json' \
 --data '{ "c_id":"10", "date":"2024-03-10", "client":"1", "pizzas":"[1,2,3,4]", "state":"DONE"}'
