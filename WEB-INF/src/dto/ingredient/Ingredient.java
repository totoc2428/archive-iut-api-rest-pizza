package dto.ingredient;

/**
 * Ingredient
 */
public class Ingredient {
    private int i_id;
    private String name;
    private int price;

    public Ingredient(int i_id, String name, int price) {
        this.i_id = i_id;
        this.name = name;
        this.price = price;
    }

    public Ingredient() {

    }

    public int getId() {
        return i_id;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public void setId(int i_id) {
        this.i_id = i_id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Ingredient [i_id=" + i_id + ", name=" + name + ", price=" + price + "]";
    }

}