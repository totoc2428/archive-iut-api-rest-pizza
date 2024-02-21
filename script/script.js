window.onload = function () {
    
const url = "http://localhost:8080/sae401-pizza/";

const token = document.querySelector('input[name=tokenKey]');

let isAlterAuthorised = checkIsAutorisedToAlter(token.value);
let isEditAuthorised = checkIsAutorisedToEdit(token.value);

const tokenButton = document.querySelector('button.token');
    tokenButton.addEventListener('click', function () {
        isAlterAuthorised = checkIsAutorisedToAlter(token.value);
        isEditAuthorised = checkIsAutorisedToEdit(token.value);
        ingredientsTabsRequest();
     });


function checkIsAutorisedToEdit(tokenId) {
    let auto = false;
    if (!isAlterAuthorised) {
        const autoUrl = url + "authorization/check/" + tokenId;
        fetch(autoUrl).then(response => {
            return response.json();
        }
        ).then(jsonResponse => {
            if (jsonResponse.level == "LEVEL_2" || jsonResponse.level == "LEVEL_3") {
                auto = true;
            }
        });
    }

    return auto;
}

function checkIsAutorisedToAlter(tokenId) {
    let auto = false;

    const autoUrl = url + "authorization/check/" + tokenId;
    fetch(autoUrl).then(response => {
        return response.json();
    }
    ).then(jsonResponse => {
        if (jsonResponse.level == "LEVEL_3") {
            auto = true;
        }
    });

    return auto;
}

function ingredientsTabsRequest() {
    const ingredientsUrl = url + "ingredients";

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
        thead.querySelector("tr").innerHTML += "<td>✏️Editer</td><td>🗑️Supprimer</td>";
    }
    const tbody = table.querySelector("tbody");

    let html = "";
    for (let i = 0; i < ingredientsTab.length; i++) {
        html += "<tr><td>" + ingredientsTab[i].id + "</td>";
        html += "<td>" + ingredientsTab[i].name + "</td>";
        html += "<td>" + ingredientsTab[i].price + "</td>";
        if (isEditAuthorised) {
            html += "<td><button class='ingredient edit'>✏️Editer</button></td><td><button class='ingredient edit del'>🗑️Supprimer</button></td>";
        }
        html += "</tr>";
    }
    tbody.innerHTML = html;

}

ingredientsTabsRequest();
}