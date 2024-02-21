# Ingredients :

## DoGet :

    Vous n'aurez pas besoin de token pour cette partie.

    - http POST http://localhost:8080/sae401-pizza/ingredients/
    - http POST http://localhost:8080/sae401-pizza/ingredients/3
    - http POST http://localhost:8080/sae401-pizza/ingredients/3/chorizo

## DoPost :

    Vous aurez besoin du tokens level 1 : f2962d355fb8d610bdd224b7ae5d490a

    - http POST http://localhost:8080/sae401-pizza/ingredients/?key=f2962d355fb8d610bdd224b7ae5d490a id=3 name="chorizo"

## DoDelete :

    Vous aurez besoin du tokens level 3 : d1049e08363631e11367c606488b40df

    - http DELETE http://localhost:8080/sae401-pizza/ingredients/3?key=d1049e08363631e11367c606488b40df
