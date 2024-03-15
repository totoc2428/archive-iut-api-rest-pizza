package dto.commandes;

import java.time.LocalDate;
import java.util.ArrayList;

import dto.pizza.Pizza;
import dto.utilisateur.User;

public class Commande {
    private int id;
    private String date;
    private CommandeState state;
    private User user;
    private ArrayList<Pizza> pizzas;

    public Commande() {
    }

    public Commande(int id, String date, CommandeState state, User user, ArrayList<Pizza> pizzas) {
        this.id = id;
        this.date = date;
        this.state = state;
        this.user = user;
        this.pizzas = pizzas;
    }

    public int getId() {
        return id;
    }

    public String getDate() {
        return date;
    }

    public ArrayList<Pizza> getPizzas() {
        return pizzas;
    }

    public CommandeState getState() {
        return state;
    }

    public int getPrice() {
        int price = 0;
        for (Pizza pizza : pizzas) {
            price += pizza.getFullPrice();
        }

        return price;
    }

    public User getUser() {
        return user;
    }

}
