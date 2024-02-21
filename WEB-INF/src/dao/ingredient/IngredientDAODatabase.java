package dao.ingredient;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import dao.SQL.SQLManager;
import dao.SQL.terminal.TerminalStyle;
import dto.ingredient.Ingredient;

public class IngredientDAODatabase implements IngredientDAO {
    private SQLManager sqlManager;

    public IngredientDAODatabase() {
        sqlManager = new SQLManager();
    }

    @Override
    public Ingredient findById(int id) {
        Ingredient ingredient = null;

        ResultSet rs = sqlManager.selectInTableWhere("ingredients", "*", "i_id =" + id);
        try {
            while (rs.next()) {
                ingredient = new Ingredient(rs.getInt(1), rs.getString(2), rs.getInt(3));
            }
        } catch (SQLException e) {
            TerminalStyle.showError(e.getMessage());
        }

        return ingredient;
    }

    public Ingredient findByIdAndName(int id, String name) {
        Ingredient ingredient = null;

        ResultSet rs = sqlManager.selectInTableWhere("ingredients", "*", "i_id =" + id + " AND name ='" + name + "'");
        try {
            while (rs.next()) {
                ingredient = new Ingredient(rs.getInt(1), rs.getString(2), rs.getInt(3));
            }
        } catch (SQLException e) {
            TerminalStyle.showError(e.getMessage());
        }

        return ingredient;
    }

    @Override
    public ArrayList<Ingredient> findAll() {
        ArrayList<Ingredient> ingredients = new ArrayList<Ingredient>();

        ResultSet rs = sqlManager.selectInTable("ingredients", "*");
        try {
            while (rs.next()) {
                ingredients.add(new Ingredient(rs.getInt(1), rs.getString(2), rs.getInt(3)));
            }
        } catch (SQLException e) {
            TerminalStyle.showError(e.getMessage());
        }

        return ingredients;
    }

    @Override
    public boolean add(Ingredient ingredient) {
        return sqlManager.insertInTable("ingredients", new String[] { "i_id", "name", "price" },
                new String[] { (ingredient.getId() + ""), ingredient.getName(), (ingredient.getPrice() + "") });

    }

}
