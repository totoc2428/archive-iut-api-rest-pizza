package dao.pizza;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import dao.DAO;
import dao.SQL.terminal.TerminalStyle;
import dto.ingredient.Ingredient;
import dto.pizza.Pizza;

public abstract class PizzaDAO extends DAO {
    private final static String TABLE_NAME = "pizzas";
    @SuppressWarnings("unused")
    private final static String[] TABLE_COLUMMS = new String[] { "p_id", "p_name", "pate", "basePrice" };

    public static Pizza findById(int id) {
        sqlManager.connect();

        Pizza pizza = null;

        ArrayList<Ingredient> ingredients = new ArrayList<Ingredient>();

        ResultSet rs = sqlManager.selectInTableWhere(TABLE_NAME, "*", "p_id=" + id);

        String query = "SELECT i.i_id, i.name, i.price FROM ingredients AS i JOIN compositions AS c USING(i_id) WHERE c.p_id="
                + id;

        ResultSet rsIngredients = sqlManager.selectQueryExecutor(query);

        try {
            while (rsIngredients.next()) {
                ingredients.add(new Ingredient(rsIngredients.getInt("i_id"), rsIngredients.getString("name"),
                        rsIngredients.getInt("price")));
            }
            while (rs.next()) {
                pizza = new Pizza(rs.getInt("p_id"), rs.getString("p_name"), rs.getString("pate"),
                        rs.getInt("basePrice"), ingredients);
            }
        } catch (Exception e) {
            TerminalStyle.showError(e.getMessage());
        } finally {
            sqlManager.closeConnection();
        }

        return pizza;
    }

    public static List<Pizza> findAll() {
        sqlManager.connect();

        ArrayList<Pizza> pizzas = new ArrayList<Pizza>();

        ResultSet rs = sqlManager.selectInTable(TABLE_NAME, "*");

        try {
            while (rs.next()) {
                String query = "SELECT i.i_id, i.name, i.price FROM ingredients AS i JOIN compositions AS c USING(i_id) WHERE c.p_id="
                        + rs.getInt("p_id");

                ResultSet rsIngredients = sqlManager.selectQueryExecutor(query);

                ArrayList<Ingredient> ingredients = new ArrayList<Ingredient>();

                while (rsIngredients.next()) {
                    ingredients.add(new Ingredient(rsIngredients.getInt(1), rsIngredients.getString(2),
                            rsIngredients.getInt(3)));
                }

                pizzas.add(new Pizza(rs.getInt("p_id"), rs.getString("p_name"), rs.getString("pate"),
                        rs.getInt("basePrice"), ingredients));
            }
        } catch (Exception e) {
            TerminalStyle.showError(e.getMessage());
        } finally {
            sqlManager.closeConnection();

        }
        return pizzas;
    }

    public static boolean add(Map<String, String> map) {
        sqlManager.connect();

        ArrayList<Ingredient> ingredients = new ArrayList<Ingredient>();

        Pizza pizza = new Pizza(Integer.parseInt(map.get("p_id")), map.get("name"), map.get("pate"),
                Integer.parseInt(map.get("price")), ingredients);

        if (!sqlManager.insertInTable("pizzas", new String[] { "p_id", "p_name", "pate", "basePrice" }, new String[] {
                (pizza.getP_id() + ""), (pizza.getName()), (pizza.getPate()), (pizza.getBasePrice() + "") })) {

            sqlManager.closeConnection();

            return false;
        }
        for (Ingredient ingredient : pizza.getIngredients()) {
            if (!sqlManager.insertInTable("ingredients", new String[] { "i_id", "name", "price" },
                    new String[] { (ingredient.getId() + ""), (ingredient.getName()), (ingredient.getPrice() + "") })) {
                sqlManager.closeConnection();

                return false;
            }
            if (!sqlManager.insertInTable("compositions", new String[] { "p_id", "i_id" },
                    new String[] { (pizza.getP_id() + ""), (ingredient.getId() + "") })) {

                return false;
            }
        }

        sqlManager.closeConnection();

        return true;
    }

    public static void removePizzaById(int id) {
        sqlManager.connect();
        sqlManager.deleteInTableWhere("compositions",
                "p_id = " + id);
        sqlManager.deleteInTableWhere("pizzas",
                "p_id = " + id);
        sqlManager.closeConnection();
    }

    public static void removeIngredientFromPizza(int pid, int iid) {
        sqlManager.connect();
        sqlManager.deleteInTableWhere("compositions", "p_id = " + pid + " AND i_id = " + iid);
        sqlManager.closeConnection();
    }

    public static void addIngredient(int pid, int iid) {
        sqlManager.connect();
        sqlManager.insertInTable("compositions", new String[] { "p_id", "i_id" }, new String[] { pid + "", iid + "" });
        sqlManager.closeConnection();
    }

}
