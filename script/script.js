const url = "http://localhost:8080/sae401-pizza/";
const isAuthorised = checkIsAutorisedToEdit();




console.log(isAuthorised);

function checkIsAutorisedToEdit() {
    let auto = true;


    return auto;
}

function ingredientsTabsRequest() {
    const ingredientsURL = url + "ingredients";
    
    fetch(ingredientsURL).then(response => {
        return response.json();
    }).then(json => {
        insertIngredientsInTable(json);
    }).catch(e => console.log("error "+ e));
}

function insertIngredientsInTable(ingredientsTab) {
    const table = document.querySelector(".ingredients").querySelector(".data").querySelector("table");
    const thead = table.querySelector("thead");
    if (isAuthorised) {
        thead.querySelector("tr").innerHTML += "<td>✏️Editer</td><td>🗑️Supprimer</td>";
    }
    const tbody = table.querySelector("tbody");

    let html = "";
    for (let i = 0; i < ingredientsTab.length; i++){
        html += "<tr><td>" + ingredientsTab[i].id + "</td>";
        html += "<td>" + ingredientsTab[i].name + "</td>";
        html += "<td>" + ingredientsTab[i].price + "</td>";
        if (isAuthorised) {
            html += "<td><button class='edit'>✏️Editer</button></td><td><button class='edit del'>🗑️Supprimer</button></td>";
        }
        html += "</tr>";
    }
    tbody.innerHTML = html;

}

ingredientsTabsRequest();