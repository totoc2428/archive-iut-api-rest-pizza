const url = "http://localhost:8080/sae401-pizza/";

let isGetAuthorised = true;
let isPostAuthorised = false;
let isDeletedAuthorised = false;
let isAlterAuthorised = false;
let token = "";

window.onload = function () {
    initAuthorizations();
    initIngredients();
    initPizzas();
    initCommandes();

    document.querySelector('button.mamamia').addEventListener('click',function(){
        document.querySelector('audio.audiPlayer').play();
        document.querySelectorAll('section').forEach(element =>{
            if(element.classList.contains("mamamia")){
                element.classList.add('hide');
            }else{
                element.classList.remove('hide');
            }
        })
    })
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

    authorizationSectionFormTokenInput.addEventListener('change',event =>{
        event.preventDefault();

        token = authorizationSectionFormTokenInput.value;
        checkValueOfAutorisation(token);

        initIngredients();
        initPizzas();
    });

    //add event init
    authorizationSectionFormTokenSubmit.addEventListener('click', event => {
        event.preventDefault();

        token = authorizationSectionFormTokenInput.value;
        checkValueOfAutorisation(token);

        initIngredients();
        initPizzas();
    });



}

async function checkValueOfAutorisation(tokenId) {
    isGetAuthorised = await checkIsAutorisedToGet(tokenId);
    isPostAuthorised = await checkIsAutorisedToPost(tokenId);
    isDeletedAuthorised = await checkIsAutorisedToDelete(tokenId);
    isAlterAuthorised = await checkIsAutorisedToAlter(tokenId);

}

async function checkIsAutorisedToGet(tokenId) {
    return checkIsAutorisedToLevel(tokenId,["LEVEL_1","LEVEL_2","LEVEL_3","LEVEL_4"]);
}
async function checkIsAutorisedToPost(tokenId) {
    return checkIsAutorisedToLevel(tokenId,["LEVEL_2","LEVEL_3","LEVEL_4"]);
}

async function checkIsAutorisedToDelete(tokenId) {
    return checkIsAutorisedToLevel(tokenId,["LEVEL_3","LEVEL_4"]);

}

async function checkIsAutorisedToAlter(tokenId) {
    return checkIsAutorisedToLevel(tokenId,["LEVEL_4"]);
}


async function checkIsAutorisedToLevel(tokenId, level) {
    const autoUrl = url + "authorization/check/" + tokenId;
    try {
        const response = await fetch(autoUrl);
        const jsonResponse = await response.json();
        let check = false;
        level.forEach(element => {
           if(jsonResponse.level.includes(element)){
            check = true;
           } 
        });

        return check;
    } catch (error) {
        console.error(error);
        return false;
    }
}



////INGREDIENTS
function initIngredients() {
    console.log(" ");
    console.log(" ");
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
    if (isPostAuthorised) {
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

function initPizzas(){
    const pizzasSection = document.querySelector('section.pizzas');

    //pizzas data table :
    const pizzasData = pizzasSection.querySelector('div.data');
    const pizzasDataReload = pizzasData.querySelector('button.reload');
    const pizzasDataTab = pizzasData.querySelector('table');
    
    //do init request
    pizzasTabRequest(pizzasDataTab);
    
    // when we reload data
    pizzasDataReload.addEventListener('click', event => {
        event.preventDefault();
        pizzasTabRequest(pizzasDataTab);
    });

    //pizzas modif :
    const pizzasAdd = pizzasSection.querySelector('div.add');
    const pizzasAddForm = pizzasAdd.querySelector('form');
    const pizzasAddFormSubmit = pizzasAddForm.querySelector('button');

    if (isPostAuthorised) {
        pizzasAdd.style.display = 'flex';
        pizzasAddFormSubmit.addEventListener('click', event => {
            event.preventDefault();
            addIngredientsInTable(pizzasAddForm);
        });
    } else {
        pizzasAdd.style.display = 'none';
    }
}

//getAll the pizza :
function pizzasTabRequest(pizzaTab) {
    const pizzasUrl = url + "pizzas"

    fetch(pizzasUrl).then(response => {
        return response.json();
    }).then(json => {
        renderPizzasTab(json, pizzaTab);
    }).catch(er => {console.error(er);});
}

function renderPizzasTab(pizzaTab, pizzaHtmlTab) {
    console.log(pizzaHtmlTab);
    const thead = pizzaHtmlTab.querySelector("thead");
    const tbody = pizzaHtmlTab.querySelector("tbody");

    let headHtml = "<td>ID</td><td>Nom</td><td>Pate</td><td>Ingredients</td><td>Prix</td>";
    
    if (isDeletedAuthorised) {
        headHtml += "<td>❌ Supprimer</td>";
    }
    if (isAlterAuthorised) {
        headHtml += "<td>✏️ Modifier</td>";
    }
    
    thead.innerHTML = headHtml;

    let html = "";
    for (let i = 0; i < pizzaTab.length; i++) {
        html += "<tr><td>" + pizzaTab[i].p_id + "</td>";
        html += "<td>" + pizzaTab[i].name + "</td>";
        html += "<td>" + pizzaTab[i].pate + "</td>";
        let ingredients = "";
        
        pizzaTab[i].ingredients.forEach(element => {
            ingredients += element.name +" ";
        });

        html += "<td>" + ingredients + "</td>";
        html += "<td>" + pizzaTab[i].fullPrice + "</td>";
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

//add pizza with post request
function addPizzasInTable(pizzasAddForm) {

    const addIId = pizzasAddForm.querySelector('input[name=i_id]');
    const addName = pizzasAddForm.querySelector('input[name=name]');
    const addPate = pizzasAddForm.querySelector('input[name=pate]');
    const addIngredients = pizzasAddForm.querySelector('input[name=ingredients]');
    const addPrice = pizzasAddForm.querySelector('input[name=price]');

    const ingredients = [];

    addIngredients.value.split(" ").forEach(element => {
        fetch(url+'ingredients/'+element).then(response => {return response.json()}).then(json => {ingredients.push(json)});
    });

    const xhr = new XMLHttpRequest();

    xhr.open("POST", url + "pizzas/?key=" + token);
    xhr.setRequestHeader("Content-Type", "application/json");

    const pizza = {
        p_id: addIId.value,
        name: addName.value,
        pate: addPate.value,
        ingredients:ingredients,
        fullPrice: addPrice.value,
        basePrice: 0
    }

    xhr.send(JSON.stringify(pizza));
}

//Commandes :

function initCommandes(){
    const commandesSection = document.querySelector('section.commandes');

    //pizzas data table :
    const commandesData = commandesSection.querySelector('div.data');
    const commandesDataReload = commandesData.querySelector('button.reload');
    const commandesDataTab = commandesData.querySelector('table');
    
    //do init request
    commandesTabRequest(commandesDataTab);
    
    // when we reload data
    commandesDataReload.addEventListener('click', event => {
        event.preventDefault();
        commandesTabRequest(commandesDataTab);
    });

    //pizzas modif :
    const commandesAdd = commandesSection.querySelector('div.add');
    const commandesAddForm = commandesAdd.querySelector('form');
    const commandesAddFormSubmit = commandesAddForm.querySelector('button');

    if (isPostAuthorised) {
        commandesAdd.style.display = 'flex';
        commandesAddFormSubmit.addEventListener('click', event => {
            event.preventDefault();
            //addCommandesInTable(commandesAddForm);
        });
    } else {
        commandesAdd.style.display = 'none';
    }
}

function commandesTabRequest(commandeHtmlTab) {
    const commandesUrl = url + "commandes"

    console.log("je suis dans la commande de ta maman");
    fetch(commandesUrl).then(response => {
        return response.json();
    }).then(json => {
        renderCommandesTab(json, commandeHtmlTab);
    }).catch(er => {console.error(er);});
}

function renderCommandesTab(commandeTab, commandeHtmlTab) {
    console.log(commandeHtmlTab);
    const thead = commandeHtmlTab.querySelector("thead");
    const tbody = commandeHtmlTab.querySelector("tbody");

    let headHtml = "<td>ID</td><td>Nom</td><td>état</td><td>Pizza</td><td>date</td><td>Prix</td>";
    
    if (isDeletedAuthorised) {
        headHtml += "<td>❌ Supprimer</td>";
    }
    if (isAlterAuthorised) {
        headHtml += "<td>✏️ Modifier</td>";
    }
    
    thead.innerHTML = headHtml;

    let html = "";
    for (let i = 0; i < commandeTab.length; i++) {
        html += "<tr><td>" + commandeTab[i].id + "</td>";
        html += "<td>" + commandeTab[i].user.name + "</td>";
        
        html += "<td>" + commandeTab[i].state + "</td>";
        let pizzas = "";
        
        commandeTab[i].pizzas.forEach(element => {
            pizzas += element.name +" ";
        });

        
        html += "<td>" + pizzas + "</td>";
        html += "<td>" + commandeTab[i].date + "</td>";       
        html += "<td>" + commandeTab[i].price + "</td>";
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

//add commande with post request
function addCommandesInTable(pizzasAddForm) {

    const addIId = pizzasAddForm.querySelector('input[name=i_id]');
    const addName = pizzasAddForm.querySelector('input[name=name]');
    const addPate = pizzasAddForm.querySelector('input[name=pate]');
    const addIngredients = pizzasAddForm.querySelector('input[name=ingredients]');
    const addPrice = pizzasAddForm.querySelector('input[name=price]');

    const ingredients = [];

    addIngredients.value.split(" ").forEach(element => {
        fetch(url+'ingredients/'+element).then(response => {return response.json()}).then(json => {ingredients.push(json)});
    });

    const xhr = new XMLHttpRequest();

    xhr.open("POST", url + "pizzas/?key=" + token);
    xhr.setRequestHeader("Content-Type", "application/json");

    const pizza = {
        p_id: addIId.value,
        name: addName.value,
        pate: addPate.value,
        ingredients:ingredients,
        fullPrice: addPrice.value,
        basePrice: 0
    }

    xhr.send(JSON.stringify(pizza));
}
