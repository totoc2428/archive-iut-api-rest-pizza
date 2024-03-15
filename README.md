# **_SAE Pizzeria_**

## _Leo Djakam Tientcheu / Charles Coude_

# Les Tables

Nos tables se découpent de la manière suivante

### Ingredients

Composée des champs **i_id** **_int_** (clé primaire), **name** **_text_** et **price** **_int_** . Cette table représente les différents ingrédients disponibles.

### Pizzas

Composée des champs **p_id** **_int_** (clé primaire), **p_name** **_text_** , **pate** **_text_** ainsi que **baseprice** **_int_**;

### Compositions

Composée des champs

# Client Web :

L'accès au client Web de la pizzeria se fait à cette adresse:

    http://localhost:8080/sae401-pizza/

# Ingredients :

## DoGet :

    Vous n'aurez pas besoin de token pour cette partie.

    - curl http://localhost:8080/sae401-pizza/ingredients/
    - curl http://localhost:8080/sae401-pizza/ingredients/3
    - curl http://localhost:8080/sae401-pizza/ingredients/3/chorizo

## DoPost :

    Vous aurez besoin du tokens level 1 : f2962d355fb8d610bdd224b7ae5d490a

    - curl -H 'Content-Type: application/json' -d '{"p_id":<id de la nouvelle pizza entre guillemets>,"name":"<nom de la pizza>", "pate":"<type de pate>","price":<prix entre guillemets>,"ingredients":"[<différents id d'ingrédients déjà existants séparé par des virgules>]" }' -X POST http://localhost:8080/sae401-pizza/ingredients/?key=f2962d355fb8d610bdd224b7ae5d490a id=3 name="chorizo"

## DoDelete :

    Vous aurez besoin du tokens level 3 : f50e7aaeffb75d2576e15184163929f8

    - curl DELETE http://localhost:8080/sae401-pizza/ingredients/3?key=f50e7aaeffb75d2576e15184163929f8

## DOPatch :

    Vous aurez besoin du tokens level 4 : d1049e08363631e11367c606488b40df
    - curl PATCH "http://localhost:8080/sae401-pizza/ingredients/4?key=d1049e08363631e11367c606488b40df&name=lardons&price=30"

# Pizza :

## DoGet :

    Vous n'aurez pas besoin de token pour cette partie.

    - curl http://localhost:8080/sae401-pizza/pizzas/
    - curl http://localhost:8080/sae401-pizza/pizzas/3

# base de la requete

curl --request POST \
 --url 'http://localhost:8080/sae401-pizza/pizzas?key=d1049e08363631e11367c606488b40df' \
 --header 'Content-Type: application/json' \
 --data '{"p_id":"99", "name":"brunos special deluxe","pate":"onctueuse","price":"23","ingredients":"[1,2,3]"}'
