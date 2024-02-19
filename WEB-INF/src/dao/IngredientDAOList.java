package dao;

import java.util.ArrayList;

import dto.Ingredient;

/**
 * IngredientDAOList
 */
public class IngredientDAOList implements IngredientDAO {
    private ArrayList<Ingredient> ingredients;

    public IngredientDAOList(ArrayList<Ingredient> ingredients) {
        this.ingredients = ingredients;
    }

    public IngredientDAOList() {
        this(new ArrayList<Ingredient>() {
            {
                add(new Ingredient(1, "lardons",25));
                add(new Ingredient(2, "jambon",6));
                add(new Ingredient(3, "champignons",4));
                add(new Ingredient(4, "fromage",7));
            }
        });
    }

    @Override
    public Ingredient findById(int id) {
        for (Ingredient ingredient : ingredients) {
            if (ingredient.getId() == id) {
                return ingredient;
            }
        }
        return null;
    }

    @Override
    public ArrayList<Ingredient> findAll() {
        return ingredients;
    }

    @Override
    public boolean doPost(Ingredient ingredient) {
        if (ingredient == findById(ingredient.getId())) {
            return false;
        } else {
            ingredients.add(ingredient);
            return true;
        }
    }

}