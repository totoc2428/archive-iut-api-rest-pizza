package dao.ingredient;

import java.util.ArrayList;

import dto.ingredient.Ingredient;

public interface IngredientDAO {
    public Ingredient findById(int id);

    public ArrayList<Ingredient> findAll();

    public boolean add(Ingredient ingredient);

}
