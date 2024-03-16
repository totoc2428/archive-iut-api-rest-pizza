# **SAE Pizzeria**

## Leo Djakam Tientcheu / Charles Coude

# Les Tables

Nos tables se découpent de la manière suivante

### Ingredients

| type | nom   |              |
| ---- | ----- | ------------ |
| int  | i_id  | clé primaire |
| text | name  |              |
| int  | price |              |

### Pizzas

| type | nom       |              |
| ---- | --------- | ------------ |
| int  | p_id      | clé primaire |
| text | p_name    |              |
| text | pate      |              |
| int  | baseprice |              |

### Compositions

| type | nom  |              |                             |
| ---- | ---- | ------------ | --------------------------- |
| int  | i_id | clé primaire | clé étrangère de Ingredient |
| int  | p_id | clé primaire | clé étrangère de Pizzas     |

### Users

| type        | nom      |              |
| ----------- | -------- | ------------ |
| int         | u_id     | clé primaire |
| varchar(30) | name     |              |
| varchar(50) | email    |              |
| varchar(30) | password |              |

### Commandes

| type        | nom    |                        |
| ----------- | ------ | ---------------------- |
| int         | c_id   | clé primaire           |
| varchar(10) | date   |                        |
| int         | client | clé étrangère de Users |
| varchar(10) | state  |                        |

### Commandes_compositions

| type | nom  |              |                            |
| ---- | ---- | ------------ | -------------------------- |
| int  | c_id | clé primaire | clé étrangère de Commandes |
| int  | p_id | clé primaire | clé étrangère de Pizzas    |

### Tokens

| type | nom        |              |
| ---- | ---------- | ------------ |
| int  | id         | clé primaire |
| int  | acessLevel | clé primaire |

# Client Web :

L'accès au client Web de la pizzeria se fait à cette adresse:

    http://localhost:8080/sae401-pizza/

# Ingredients :

## DoGet :

    Vous n'aurez pas besoin de token pour cette partie.

_Obtenir la liste de tous les ingrédients_ - http://localhost:8080/sae401-pizza/ingredients/

_Obtenir un ingrédient grace a son id_ - http://localhost:8080/sae401-pizza/ingredients/ **id**

_Obtenir uniquement le nom d'un ingrédient dont on connait l'id_ - http://localhost:8080/sae401-pizza/ingredients/ **id** /name

## DoPost :

    Vous aurez besoin du tokens level 1 : f2962d355fb8d610bdd224b7ae5d490a

_Poster un ingredient_ - curl -H 'Content-Type: application/json' -d '{"p_id":<id de la nouvelle pizza entre guillemets>,"name":"<nom de la pizza>", "pate":"<type de pate>","price":<prix entre guillemets>,"ingredients":"[<différents id d'ingrédients déjà existants séparé par des virgules>]" }' -X POST http://localhost:8080/sae401-pizza/ingredients/?key=f2962d355fb8d610bdd224b7ae5d490a id=3 name="chorizo"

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
