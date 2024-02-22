const url = "http://localhost:8080/sae401-pizza/";

let isEditAuthorised = false;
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

function checkValueOfAutorisation(tokenId) {
    console.log(tokenId);
    isAlterAuthorised = checkIsAutorisedToAlter(tokenId).finally(e => {
        isEditAuthorised = checkIsAutorisedToEdit(tokenId);
    });
    
}

function checkIsAutorisedToEdit(tokenId) {
    if (isAlterAuthorised) {
        return true;
    } else {
        const autoUrl = url + "authorization/check/" + tokenId;
        return fetch(autoUrl).then(response => {
            return response.json();
        }
        ).then(jsonResponse => {
            console.log("check de edit : "+jsonResponse.level.includes("LEVEL_1"));
            return (jsonResponse.level.includes("LEVEL_1"));
        });
    }

}

async function checkIsAutorisedToAlter(tokenId) {
    const autoUrl = url + "authorization/check/" + tokenId;
    try {
        const response = await fetch(autoUrl);
        const jsonResponse = await response.json();
        console.log(jsonResponse.level);
        return jsonResponse.level.includes("LEVEL_3") || jsonResponse.level.includes("LEVEL_4");
    } catch (e) {
        console.error(e);
        return false;
    }
}

////INGREDIENTS
function initIngredients() {
    console.log("init ingredient");
    console.log(token);
    console.log("edit :" + isEditAuthorised);
    console.log("alter :" + isAlterAuthorised);

    const ingredientsSection = document.querySelector('section.ingredients');
    
    //ingredients data table :
    const ingredientsData = ingredientsSection.querySelector('div.data');
    const  ingredientsDataReload = ingredientsData.querySelector('button.reload');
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
    if (isEditAuthorised) {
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
        renderIngredientsTab(json,ingredientDataTab);
    }).catch(e => console.log("error " + e));
}

//render the ingredients in html tab
function renderIngredientsTab(ingredientsTab,ingredientDataTab) {
    const thead = ingredientDataTab.querySelector("thead");
    const tbody = ingredientDataTab.querySelector("tbody");
    
    
    if (isEditAuthorised) {
        thead.querySelector("tr").innerHTML = "<td>ID</td><td>Nom</td><td>Prix</td><td>✏️ Editer</td><td>🗑️ Supprimer</td>";
    }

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
