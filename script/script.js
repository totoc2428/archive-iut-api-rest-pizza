const url = "http://localhost:8080/sae401-pizza/";

let isGetAuthorised = true;
let isPostAuthorised = false;
let isDeletedAuthorised = false;
let isAlterAuthorised = false;
let token = "";

window.onload = function () {
    initAuthorizations();
    initIngredients();
}

////AUTHORISATIONS
function initAuthorizations() {
    const authorizationSection = document.querySelector('section.authorization');
    const authorizationSectionForm = authorizationSection.querySelector('form.edit');
    const authorizationSectionFormTokenInput = authorizationSectionForm.querySelector('input[name=tokenKey]');
    const authorizationSectionFormTokenSubmit = authorizationSectionForm.querySelector('button');


    //first init
    token = authorizationSectionFormTokenInput.value;
    checkValueOfAutorisation(token);

    //add event init
    authorizationSectionFormTokenSubmit.addEventListener('click', event => {
        event.preventDefault();

        token = authorizationSectionFormTokenInput.value;
        checkValueOfAutorisation(token);

        initIngredients();
    });



}

async function checkValueOfAutorisation(tokenId) {
    isGetAuthorised = await checkIsAutorisedToGet(tokenId);
    isPostAuthorised = await checkIsAutorisedToAlter(tokenId);
    isDeletedAuthorised = await checkIsAutorisedToDelete(tokenId);
    isAlterAuthorised = await checkIsAutorisedToAlter(tokenId);

}

async function checkIsAutorisedToGet(tokenId) {
    return checkIsAutorisedToLevel(tokenId, "LEVEL_1") || checkIsAutorisedToLevel(tokenId, "LEVEL_2") || checkIsAutorisedToLevel(tokenId, "LEVEL_3") || checkIsAutorisedToLevel(tokenId, "LEVEL_4");
}

async function checkIsAutorisedToPost(tokenId) {
    return checkIsAutorisedToLevel(tokenId, "LEVEL_2") || checkIsAutorisedToLevel(tokenId, "LEVEL_3") || checkIsAutorisedToLevel(tokenId, "LEVEL_4");
}

async function checkIsAutorisedToDelete(tokenId) {
    return checkIsAutorisedToLevel(tokenId, "LEVEL_3") || checkIsAutorisedToLevel(tokenId, "LEVEL_4");

}

async function checkIsAutorisedToAlter(tokenId) {
    return checkIsAutorisedToLevel(tokenId, "LEVEL_4");
}


async function checkIsAutorisedToLevel(tokenId, level) {
    const autoUrl = url + "authorization/check/" + tokenId;
    try {
        const response = await fetch(autoUrl);
        const jsonResponse = await response.json();
        return jsonResponse.level.includes(level);
    } catch (error) {
        return false;
    }
}



////INGREDIENTS
function initIngredients() {
    console.log("init ingredient");
    console.log(token);
    console.log("get :" + isGetAuthorised);
    console.log("post :" + isPostAuthorised);
    console.log("delete :" + isDeletedAuthorised);
    console.log("alter :" + isAlterAuthorised);

    const ingredientsSection = document.querySelector('section.ingredients');

    //ingredients data table :
    const ingredientsData = ingredientsSection.querySelector('div.data');
    const ingredientsDataReload = ingredientsData.querySelector('button.reload');
    const ingredientDataTab = ingredientsData.querySelector('table');
    //do init request
    ingredientsTabRequest(ingredientDataTab);
    // when we reload data
    ingredientsDataReload.addEventListener('click', event => {
        event.preventDefault();
        ingredientsTabRequest(ingredientDataTab);
    });

    //ingredients modif :
    const ingredientsAdd = ingredientsSection.querySelector('div.add');
    const ingredientsAddForm = ingredientsAdd.querySelector('form');
    const ingredientsAddFormSubmit = ingredientsAddForm.querySelector('button');

    //listening button of the form to do a post
    if (isAlterAuthorised) {
        ingredientsAdd.style.display = 'flex';
        ingredientsAddFormSubmit.addEventListener('click', event => {
            event.preventDefault();
            addIngredientsInTable(ingredientsAddForm);
        });
    } else {
        ingredientsAdd.style.display = 'none';
    }


}

//get all the ingredients
function ingredientsTabRequest(ingredientDataTab) {
    const ingredientsUrl = url + "ingredients";

    fetch(ingredientsUrl).then(response => {
        return response.json();
    }).then(json => {
        renderIngredientsTab(json, ingredientDataTab);
    }).catch(e => console.log("error " + e));
}

//render the ingredients in html tab
function renderIngredientsTab(ingredientsTab, ingredientHtmlTab) {
    const thead = ingredientHtmlTab.querySelector("thead");
    const tbody = ingredientHtmlTab.querySelector("tbody");

    let headHtml = "<td>ID</td><td>Nom</td><td>Prix</td>";
    if (isDeletedAuthorised) {
        headHtml += "<td>❌ Supprimer</td>";
    }
    if (isAlterAuthorised) {
        headHtml += "<td>✏️ Modifier</td>";
    }
    thead.innerHTML = headHtml;

    let html = "";
    for (let i = 0; i < ingredientsTab.length; i++) {
        html += "<tr><td>" + ingredientsTab[i].id + "</td>";
        html += "<td>" + ingredientsTab[i].name + "</td>";
        html += "<td>" + ingredientsTab[i].price + "</td>";
        if (isDeletedAuthorised) {
            html += "<td><button class='ingredient del' value='" + i + "'>❌ Supprimer</button></td>";
        }
        if (isAlterAuthorised) {
            html += "<td><button class='ingredient edit' value='" + i + "'>✏️ Modifier</button></td>";
        }
        html += "</tr>";
    }

    tbody.innerHTML = html;

}

//add ingredients with post request
function addIngredientsInTable(ingredientsAddForm) {

    const addIId = ingredientsAddForm.querySelector('input[name=i_id]');
    const addName = ingredientsAddForm.querySelector('input[name=name]');
    const addPrice = ingredientsAddForm.querySelector('input[name=price]');

    const xhr = new XMLHttpRequest();

    xhr.open("POST", url + "ingredients/?key=" + token);
    xhr.setRequestHeader("Content-Type", "application/json");

    const ingredient = {
        id: addIId.value,
        name: addName.value,
        price: addPrice.value
    }

    xhr.send(JSON.stringify(ingredient));
}

//delete ingredients with delete request 
function deleteIngredientsInTable(ingredientHtmlTab) {
    const ingredientDeletesButton = ingredientHtmlTab.querySelectorAll("button.ingredient.del");
    ingredientDeletesButton.forEach(element => {
        element.addEventListener('click', function () {
            const i = element.value;
            const xhr = new XMLHttpRequest();

            xhr.open("DELETE", url + "pizza/" + i + "?key=" + token);
            xhr.setRequestHeader("Content-Type", "application/json");
            xhr.send();
        })
    });
}

function editIngredientsInTable(ingredientHtmlTab) {
    const ingredientDeletesButton = ingredientHtmlTab.querySelectorAll("button.ingredient.edit");
    ingredientDeletesButton.forEach(element => {
        element.addEventListener('click', function () {
            const i = element.value;
            document.querySelector('section.listed').classList.add("hide");
            const xhr = new XMLHttpRequest();

            xhr.open("ALTER", url + "pizza/" + i + "?key=" + token);
            xhr.setRequestHeader("Content-Type", "application/json");
            xhr.send();
        })
    });
}


//PIZZA :

//getAll the pizza :
function pizzaTabRequest(pizzaTab) {
    const pizzasUrl = url + "pizza"

    fetch(pizzasUrl).then(response => {
        return response.json();
    }).then(json => {

    });
}

function renderPizzaTab(pizzaTab, pizzaHtmlTab) {
    const thead = pizzaHtmlTab.querySelector("thead");
    const tbody = pizzaHtmlTab.querySelector("tbody");

    let html = "";
    if (isPostAuthorised) {

    }
    for (let i = 0; i < pizzaTab.length; i++) {
        html += ""
    }
}
