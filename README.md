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

**Attention** vous aurez besoin de tokens pour effectuer les requetes POST, DELETE et PATCH
POST : token level 1 : 933845da78cf4fbba37365cf0f48d4e4
DELETE : token level 3 : f50e7aaeffb75d2576e15184163929f8
PATCH : token level 4 : d1049e08363631e11367c606488b40df

# Client Web :

L'accès au client Web de la pizzeria se fait à cette adresse:

    http://localhost:8080/sae401-pizza/

# Ingredients :

## Get :

    Vous n'aurez pas besoin de token pour cette partie.

_Obtenir la liste de tous les ingrédients_ - http://localhost:8080/sae401-pizza/ingredients/

_Obtenir un ingrédient grace a son id_ - http://localhost:8080/sae401-pizza/ingredients/ **id**

_Obtenir uniquement le nom d'un ingrédient dont on connait l'id_ - http://localhost:8080/sae401-pizza/ingredients/ **id** /name

## Post :

    Vous aurez besoin du tokens level 1 : f2962d355fb8d610bdd224b7ae5d490a

Pour poster un ingredient, votre json devra avoir la forme suivante:

     "{"name":"<nom de l'ingrédient>","price":<prix de l'ingrédient>,"id":<id de l'ingredient>}"

## Delete :

    Vous aurez besoin du tokens level 3 : f50e7aaeffb75d2576e15184163929f8

    - curl DELETE http://localhost:8080/sae401-pizza/ingredients/3?key=f50e7aaeffb75d2576e15184163929f8

## Patch :

    Vous aurez besoin du tokens level 4 : d1049e08363631e11367c606488b40df
    - curl PATCH "http://localhost:8080/sae401-pizza/ingredients/4?key=d1049e08363631e11367c606488b40df&name=lardons&price=30"

# Pizza :

## Get :

    Vous n'aurez pas besoin de token pour cette partie.

Obtenir toutes les pizzas : - http://localhost:8080/sae401-pizza/pizzas/

Obtenir une pizza grâce à son id: - http://localhost:8080/sae401-pizza/pizzas/ **id**

Obtenir le prix final de la pizza - http://localhost:8080/sae401-pizza/pizzas/ **id** /prixfinal

## Post :

Ajouter une pizza
http://localhost:8080/sae401-pizza/pizzas?key=d1049e08363631e11367c606488b40df

    json: "{"p_id":"<id>", "name":"<nom de la pizza>","pate":"<type de pate>","price":"<prix>","ingredients":"[<id des différents ingredients séparés par des virgules>]"}"

Ajouter un ingredient à une pizza
http://localhost:8080/sae401-pizza/pizzas/ **id** ?key=d1049e08363631e11367c606488b40df

    json: "{[<id des ingredients à ajouter séparés par des virgules>]}

## Delete:

Supprimer une pizza
http://localhost:8080/sae401-pizza/pizzas/ **id** ?key=d1049e08363631e11367c606488b40df

Supprimer un ingrédient d'une pizza
http://localhost:8080/sae401-pizza/pizzas/ **id de la pizza** / **id de l'ingredient** ?key=d1049e08363631e11367c606488b40df

# Commandes:

## Get:

Obtenir toutes les commandes:
-http://localhost:8080/sae401-pizza/commandes/

Obtenir une commande grâce à son id:
-http://localhost:8080/sae401-pizza/commandes/ **id**

Obtenir le prix d'une commande grâce à son id:
-http://localhost:8080/sae401-pizza/commandes **id** /prixfinal

## Post:

Ajout d'une commande
-http://localhost:8080/sae401-pizza/commandes

    json:{"c_id":"<id>","date":"<date au format yyyy-mm-dd>","state":"<etat de la commande (DONE/DO/WAITING)>","client":"<id du client>","pizzas":\"[<id des différentes pizzas de la commande séparés par des virgules>]"}

# Token

## Fonctionement :

### Niveaux :

#### Explications :

- Les tokens fonctionnent avec des niveaux <levels>.
- Ces niveaux vont de 1 à 4.
- Il sont progréssifs :
  - Chaque niveau valide tout les niveau précédents.

#### Niveaux et significations :

- LEVEL_1 : GET
- LEVEL_2 : POST
- LEVEL_3 : DELETE
- LEVEL_4 : ALTER/PATCH

## Requêtes :

### Get :

- Pour verifier un token :
  curl -X GET -d http://localhost:8080/sae401-pizza/authorization/check/<tokenId>

Va donner null si le token n'est pas dans la base de données.
Sinon va renvoyer le token et c'est son niveau.

### Post :

- Pour obtenir un token de niveau 1 :
  curl -X POST -d "u_id=1&password=1234" http://localhost:8080/sae401-pizza/authorization/add/1
