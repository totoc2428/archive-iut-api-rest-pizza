# Client Web :

    http://localhost:8080/sae401-pizza/

# Ingredients :

## DoGet :

    Vous n'aurez pas besoin de token pour cette partie.

    - curl http://localhost:8080/sae401-pizza/ingredients/
    - curl http://localhost:8080/sae401-pizza/ingredients/3
    - curl http://localhost:8080/sae401-pizza/ingredients/3/chorizo

## DoPost :

    Vous aurez besoin du tokens level 1 : f2962d355fb8d610bdd224b7ae5d490a

    - curl POST http://localhost:8080/sae401-pizza/ingredients/?key=f2962d355fb8d610bdd224b7ae5d490a id=3 name="chorizo"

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
