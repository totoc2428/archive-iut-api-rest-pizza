window.onload = function () {
        
    const url = "http://localhost:8080/sae401-pizza/";

    const token = document.querySelector('input[name=tokenKey]');

    let isAlterAuthorised = checkIsAutorisedToAlter(token.value);
    let isEditAuthorised = checkIsAutorisedToEdit(token.value);

    const tokenButton = document.querySelector('button.token');
    
    tokenButton.addEventListener('click', function (event) {
        event.preventDefault();
        console.log(token.value);
        isAlterAuthorised = checkIsAutorisedToAlter(token.value);
        isEditAuthorised = checkIsAutorisedToEdit(token.value);
        ingredientsTabsRequest();
    });


    function checkIsAutorisedToEdit(tokenId) {
        if (isAlterAuthorised) {
            return true;
        } else {
            const autoUrl = url + "authorization/check/" + tokenId;
            return fetch(autoUrl).then(response => {
                return response.json();
            }
            ).then(jsonResponse => {
                console.log(jsonResponse.level);
                console.log("level 3 includes "+jsonResponse.level.includes("LEVEL_3"));
                return jsonResponse.level.includes("LEVEL_2") || jsonResponse.level.includes("LEVEL_3") || jsonResponse.level.includes("LEVEL_4");
            });
        }

    }

    function checkIsAutorisedToAlter(tokenId) {

        const autoUrl = url + "authorization/check/" + tokenId;
        return fetch(autoUrl).then(response => {
            return response.json();
        }
        ).then(jsonResponse => {
            console.log(jsonResponse.level);
            console.log('include du alter '+jsonResponse.level.includes("LEVEL_3") || jsonResponse.level.includes("LEVEL_4"));
            return jsonResponse.level.includes("LEVEL_3") || jsonResponse.level.includes("LEVEL_4");
        });
    }

    function ingredientsTabsRequest() {
        const ingredientsUrl = url + "ingredients";
        console.log(isEditAuthorised,isAlterAuthorised)

        fetch(ingredientsUrl).then(response => {
            return response.json();
        }).then(json => {
            insertIngredientsInTable(json);
        }).catch(e => console.log("error " + e));
    }

    function insertIngredientsInTable(ingredientsTab) {
        const table = document.querySelector(".ingredients").querySelector(".data").querySelector("table");
        const thead = table.querySelector("thead");
        if (isEditAuthorised) {
            thead.querySelector("tr").innerHTML += "<td>✏️ Editer</td><td>🗑️ Supprimer</td>";
        }
        const tbody = table.querySelector("tbody");

        let html = "";
        for (let i = 0; i < ingredientsTab.length; i++) {
            html += "<tr><td>" + ingredientsTab[i].id + "</td>";
            html += "<td>" + ingredientsTab[i].name + "</td>";
            html += "<td>" + ingredientsTab[i].price + "</td>";
            if (isEditAuthorised) {
                html += "<td><button class='ingredient edit' value='"+i+"'>✏️ Editer</button></td><td><button class='ingredient edit del' value='"+i+"'>🗑️ Supprimer</button></td>";
            }
            html += "</tr>";
        }
        tbody.innerHTML = html;

    }

    function addIngredientsInTable() {
        const addForm = document.querySelector("form.ingredients.add");
        const addIId = addForm.querySelector('input[name=i_id]');
        const addName = addForm.querySelector('input[name=name]');
        const addPrice = addForm.querySelector('input[name=price]');


    }


    ingredientsTabsRequest();
}