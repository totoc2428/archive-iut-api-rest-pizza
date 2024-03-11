package dao.ingredient;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import dao.SQL.SQLManager;
import dao.SQL.terminal.TerminalStyle;
import dto.ingredient.Ingredient;

public class IngredientDAODatabase {
    private SQLManager sqlManager;
    private final static String TABLE_NAME = "ingredients";

    public IngredientDAODatabase() {
        sqlManager = new SQLManager();
    }

    public Ingredient findById(int id) {
        sqlManager.connect();
        Ingredient ingredient = null;

        ResultSet rs = sqlManager.selectInTableWhere(TABLE_NAME, "*", "i_id =" + id);
        try {
            while (rs.next()) {
                ingredient = new Ingredient(rs.getInt(1), rs.getString(2), rs.getInt(3));
            }
        } catch (SQLException e) {
            TerminalStyle.showError(e.getMessage());
        }

        sqlManager.connectionClose();

        return ingredient;
    }

    public Ingredient findByIdAndName(int id, String name) {
        sqlManager.connect();
        Ingredient ingredient = null;

        ResultSet rs = sqlManager.selectInTableWhere(TABLE_NAME, "*", "i_id =" + id + " AND name ='" + name + "'");
        try {
            while (rs.next()) {
                ingredient = new Ingredient(rs.getInt(1), rs.getString(2), rs.getInt(3));
            }
        } catch (SQLException e) {
            TerminalStyle.showError(e.getMessage());
        }

        sqlManager.connectionClose();

        return ingredient;
    }

    public void removeIngredientById(int id) {
        sqlManager.connect();
        sqlManager.deleteInTableWhere(TABLE_NAME,
                "i_id = " + id);
        sqlManager.connectionClose();
    }

    public ArrayList<Ingredient> findAll() {
        sqlManager.connect();
        ArrayList<Ingredient> ingredients = new ArrayList<Ingredient>();

        ResultSet rs = sqlManager.selectInTable("ingredients", "*");
        try {
            while (rs.next()) {
                ingredients.add(new Ingredient(rs.getInt(1), rs.getString(2), rs.getInt(3)));
            }
        } catch (SQLException e) {
            TerminalStyle.showError(e.getMessage());
        }

        sqlManager.connectionClose();
        return ingredients;
    }

    public boolean add(Ingredient ingredient) {
        sqlManager.connect();
        boolean added = sqlManager.insertInTable(
                TABLE_NAME, new String[] { "i_id", "name", "price" },
                new String[] { (ingredient.getId() + ""), ingredient.getName(), (ingredient.getPrice() + "") });
        sqlManager.connectionClose();
        return added;
    }

    public boolean edit(Ingredient ingredient) {
        if (findById(ingredient.getId()) != null) {
            sqlManager.connect();

            sqlManager.selectQueryExecutor("UPDATE " + TABLE_NAME + " SET name='" + ingredient.getName() + "', price="
                    + ingredient.getPrice() + " WHERE i_id=" + ingredient.getId());

            sqlManager.connectionClose();

            return true;

        }

        return false;
    }

}
