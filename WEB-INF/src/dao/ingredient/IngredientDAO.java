package dao.ingredient;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import dao.DAO;
import dao.SQL.terminal.TerminalStyle;
import dto.ingredient.Ingredient;

public class IngredientDAO extends DAO {
    private final static String TABLE_NAME = "ingredients";
    private final static String[] TABLE_COLUMMS = new String[] { "i_id", "name", "price" };

    public static Ingredient findById(int i_id) {
        sqlManager.connect();

        Ingredient ingredient = null;

        ResultSet rs = sqlManager.selectInTableWhere(TABLE_NAME, "*", TABLE_COLUMMS[0] + "=" + i_id);
        try {
            while (rs.next()) {
                ingredient = new Ingredient(rs.getInt(1), rs.getString(2), rs.getInt(3));
            }
        } catch (SQLException e) {
            TerminalStyle.showError(e.getMessage());
        } finally {
            sqlManager.closeConnection();
        }

        return ingredient;
    }

    public static Ingredient findByIdAndName(int id, String name) {
        sqlManager.connect();
        Ingredient ingredient = null;

        ResultSet rs = sqlManager.selectInTableWhere(TABLE_NAME, "*",
                TABLE_COLUMMS[0] + " =" + id + " AND " + TABLE_COLUMMS[1] + " ='" + name + "'");
        try {
            while (rs.next()) {
                ingredient = new Ingredient(rs.getInt(1), rs.getString(2), rs.getInt(3));
            }
        } catch (SQLException e) {
            TerminalStyle.showError(e.getMessage());
        } finally {
            sqlManager.closeConnection();
        }

        return ingredient;
    }

    public static void removeIngredientById(int id) {
        sqlManager.connect();
        sqlManager.deleteInTableWhere(TABLE_NAME,
                TABLE_COLUMMS[0] + "=" + id);
        sqlManager.closeConnection();
    }

    public static ArrayList<Ingredient> findAll() {
        sqlManager.connect();

        ArrayList<Ingredient> ingredients = new ArrayList<Ingredient>();

        ResultSet rs = sqlManager.selectInTable(TABLE_NAME, "*");

        try {
            while (rs.next()) {
                ingredients.add(new Ingredient(rs.getInt(1), rs.getString(2), rs.getInt(3)));
            }
        } catch (SQLException e) {
            TerminalStyle.showError(e.getMessage());
        } finally {
            sqlManager.closeConnection();
        }
        return ingredients;
    }

    public static boolean add(Ingredient ingredient) {
        sqlManager.connect();
        boolean added = sqlManager.insertInTable(
                TABLE_NAME,
                TABLE_COLUMMS,
                new String[] { (ingredient.getId() + ""), ingredient.getName(), (ingredient.getPrice() + "") });
        sqlManager.closeConnection();
        return added;
    }

    public static boolean edit(Ingredient ingredient) {
        if (findById(ingredient.getId()) != null) {
            sqlManager.connect();

            sqlManager.selectQueryExecutor("UPDATE " + TABLE_NAME + " SET " + TABLE_COLUMMS[1] + "='"
                    + ingredient.getName() + "', " + TABLE_COLUMMS[2] + "="
                    + ingredient.getPrice() + " WHERE " + TABLE_COLUMMS[0] + "=" + ingredient.getId());

            sqlManager.closeConnection();

            return true;

        }

        return false;
    }

}
