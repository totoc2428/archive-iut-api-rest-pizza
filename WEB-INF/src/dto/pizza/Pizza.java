package dto.pizza;

import java.util.ArrayList;

import dto.ingredient.Ingredient;

public class Pizza {
    private int p_id;
    private String name;
    private String pate;
    private int price;
    private ArrayList<Ingredient> ingredients;

    public Pizza() {
    }

    public Pizza(int p_id, String name, String pate, int price, ArrayList<Ingredient> ingredients) {
        this.p_id = p_id;
        this.name = name;
        this.pate = pate;
        this.ingredients = ingredients;
        this.price = 0;
        for(Ingredient i: ingredients){
            this.price += i.getPrice();
        }
    }

    public int getP_id() {
        return p_id;
    }

    public void setP_id(int p_id) {
        this.p_id = p_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPate() {
        return pate;
    }

    public void setPate(String pate) {
        this.pate = pate;
    }

    public int getBasePrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public ArrayList<Ingredient> getIngredients() {
        return ingredients;
    }

    public void setIngredients(ArrayList<Ingredient> ingredients) {
        this.ingredients = ingredients;
    }

    public int getFullPrice(){
        int price = this.price;
        for(Ingredient i : ingredients){
            price += i.getPrice();
        }
        return price;
    }

    @Override
    public String toString() {
        return "Pizza [p_id=" + p_id + ", name=" + name + ", pate=" + pate + ", price=" + price + ", ingredients="
                + ingredients + "]";
    }


    

}
