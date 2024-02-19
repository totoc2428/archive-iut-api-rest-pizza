const url = "http://localhost:8080/sae401-pizza/";
function ingredientsTabsRequest() {
    const ingredientsURL = url + "ingredients";
    
    fetch(ingredientsURL).then(response => {
        return response.json();
    }).then(json => {
        insertIngredientsInTable(json);
    }).catch(e => console.log("error "+ e));
}

function insertIngredientsInTable(ingredientsTab) {
    const tbody = document.querySelector(".ingredients").querySelector(".data").querySelector("table").querySelector("tbody");
    console.log(tbody);
    console.log(ingredientsTab);
    console.log(ingredientsTab[0]);

    let html = "";
    for (let i = 0; i < ingredientsTab.length; i++){
        html += "<tr><td>" + ingredientsTab[i].id + "</td>"
        html += "<td>" + ingredientsTab[i].name + "</td>"
        html += "<td>" + ingredientsTab[i].prix + "</td></tr>"
    }
    tbody.innerHTML = html;

}

ingredientsTabsRequest();