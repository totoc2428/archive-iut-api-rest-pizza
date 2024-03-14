package dao.pizza;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import dao.SQL.SQLManager;
import dao.SQL.terminal.TerminalStyle;
import dao.ingredient.IngredientDAODatabase;
import dto.ingredient.Ingredient;
import dto.pizza.Pizza;

public class PizzaDAODatabase {
    private SQLManager sqlManager;

    public PizzaDAODatabase() {
        sqlManager = new SQLManager();
    }

    public Pizza findById(int id) {
        sqlManager.connect();
        Pizza pizza = null;
        ArrayList<Ingredient> ingredients = new ArrayList<Ingredient>();
        ResultSet rs= sqlManager.selectInTableWhere("pizzas", "*", "p_id=" + id);
        String query = "SELECT i.i_id, i.name, i.price FROM ingredients AS i JOIN compositions AS c USING(i_id) WHERE c.p_id=" + id;
        ResultSet rsIngredients = sqlManager.selectQueryExecutor(query);
        
        try{
            while(rsIngredients.next()){
                ingredients.add(new Ingredient(rsIngredients.getInt("i_id"), rsIngredients.getString("name"), rsIngredients.getInt("price")));
            }
            while(rs.next()){
                pizza = new Pizza(rs.getInt("p_id"),rs.getString("p_name"),rs.getString("pate"),rs.getInt("basePrice"), ingredients);
            }
        } catch(Exception e ){
            TerminalStyle.showError(e.getMessage());
        }
        sqlManager.connectionClose();
        return pizza;
    }

    public List<Pizza> findAll(){
        sqlManager.connect();
        ArrayList<Pizza> pizzas = new ArrayList<Pizza>();
        ResultSet rs = sqlManager.selectInTable("pizzas", "*");
        

        try{
            while(rs.next()){
                String query = "SELECT i.i_id, i.name, i.price FROM ingredients AS i JOIN compositions AS c USING(i_id) WHERE c.p_id=" + rs.getInt("p_id");
                ResultSet rsIngredients = sqlManager.selectQueryExecutor(query);
                ArrayList<Ingredient> ingredients = new ArrayList<Ingredient>();
                while(rsIngredients.next()){
                    ingredients.add(new Ingredient(rsIngredients.getInt(1), rsIngredients.getString(2), rsIngredients.getInt(3)));
                }
                pizzas.add(new Pizza(rs.getInt("p_id"), rs.getString("p_name"), rs.getString("pate"), rs.getInt("basePrice"), ingredients));
            }
        }catch(Exception e){
            TerminalStyle.showError(e.getMessage());
        }

        sqlManager.connectionClose();
        return pizzas;
    }

    public boolean add(Map<String, String> map){
        
        sqlManager.connect();
        String[] idIngredients = map.get("ingredients").replace("[", "").replace("]", "").split(",");

        ArrayList<Ingredient> ingredients = new ArrayList<Ingredient>();
        
        for(String i : idIngredients){
            IngredientDAODatabase daoIng = new IngredientDAODatabase();
            Ingredient temp = daoIng.findById(Integer.parseInt(i));

            if(temp != null){
                ingredients.add(temp);
            }
        }

        //Pizza pizza = new Pizza(Integer.parseInt(p.get("p_id")), p.get("name"), p.get("pate"), Integer.parseInt(p.get("price")), ingredients);
        
        String name = map.get("name");
        
        int p_id = Integer.parseInt(map.get("p_id"));
        
        String pate = map.get("pate");
        
        int price = Integer.parseInt(map.get("price"));
        Pizza pizza = new Pizza(p_id, name, pate , price, ingredients);

        if(!sqlManager.insertInTable("pizzas", new String[]{"p_id", "p_name", "pate", "basePrice"}, new String[]{(pizza.getP_id() + ""), (pizza.getName()), (pizza.getPate()), (pizza.getBasePrice() + "")})){
            sqlManager.connectionClose();
            return false;
        }
        for(Ingredient ingredient : pizza.getIngredients()){
            //if(!sqlManager.insertInTable("ingredients", new String[]{"i_id", "name", "price"}, new String[]{(ingredient.getId() + ""),(ingredient.getName()),(ingredient.getPrice() + "")})){
            //    sqlManager.connectionClose();
            //    return false;
            //}
            if(!sqlManager.insertInTable("compositions", new String[]{"p_id","i_id"}, new String[]{(pizza.getP_id() + ""), (ingredient.getId() + "")})){
                return false;
            }
        }

        sqlManager.connectionClose();
        return true;
    }

    public void removePizzaById(int id){
        sqlManager.connect();
        sqlManager.deleteInTableWhere("compositions",
                "p_id = " + id);
        sqlManager.deleteInTableWhere("pizzas",
                "p_id = " + id);
        sqlManager.connectionClose();
    }

    public void removeIngredientFromPizza(int pid, int iid){
        sqlManager.connect();
        sqlManager.deleteInTableWhere("compositions", "p_id = " + pid + " AND i_id = " + iid);
        sqlManager.connectionClose();
    }


}
