package dao.main;

import java.util.ArrayList;

import dto.main.Ingredient;

public interface IngredientDAO {
    public Ingredient findById(int id);

    public ArrayList<Ingredient> findAll();

    public boolean doPost(Ingredient ingredient);

}
