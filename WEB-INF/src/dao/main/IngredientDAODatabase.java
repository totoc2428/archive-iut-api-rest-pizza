package dao.main;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import dao.SQL.SQLManager;
import dao.SQL.terminal.TerminalStyle;
import dto.main.Ingredient;

public class IngredientDAODatabase implements IngredientDAO {
    private SQLManager sqlManager;

    public IngredientDAODatabase() {
        sqlManager = new SQLManager();
    }

    @Override
    public Ingredient findById(int id) {
        Ingredient ingredient = null;

        ResultSet rs = sqlManager.selectInTableWhere("ingredients", "*", "id =" + id);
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
    public boolean doPost(Ingredient ingredient) {
        /*
         * try {
         * if (findById(ingredient.getId()) == null) {
         * sqlManager.con.beginRequest();
         * String request = "INSERT INTO ingredients (id, name)" + " VALUES( ?, ?)";
         * PreparedStatement ps = sqlManager.con.prepareStatement(request);
         * 
         * System.out.println(request);
         * ps.setInt(1, ingredient.getId());
         * ps.setString(2, ingredient.getName() + "");
         * ps.executeUpdate();
         * 
         * return true;
         * } else {
         * return false;
         * }
         * 
         * } catch (SQLException e) {
         * System.out.println(e.getMessage());
         * }
         */
        return sqlManager.insertInTable("ingredients", new String[] { "id", "name", "price" },
                new String[] { (ingredient.getId() + ""), ingredient.getName(), (ingredient.getPrice() + "") });

    }

}
