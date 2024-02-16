package dao;

import java.util.ArrayList;

import dto.Ingredient;

public interface IngredientDAO {
    public Ingredient findById(int id);

    public ArrayList<Ingredient> findAll();

    public boolean doPost(Ingredient ingredient);

}
