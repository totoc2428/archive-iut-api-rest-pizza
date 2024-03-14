package dto.commandes;

import java.util.Date;
import java.util.HashMap;

import dto.pizza.Pizza;
import dto.utilisateur.User;

public class Commande {
    private int id;
    private Date date;
    private CommandeState state;
    private User user;
    private HashMap<Pizza, Integer> pizzas;

    public Commande(int id, Date date, CommandeState state, User user, HashMap<Pizza, Integer> pizzas) {
        this.id = id;
        this.date = date;
        this.state = state;
        this.user = user;
        this.pizzas = pizzas;
    }

    public int getId() {
        return id;
    }

    public Date getDate() {
        return date;
    }

    public HashMap<Pizza, Integer> getPizzas() {
        return pizzas;
    }

    public CommandeState getState() {
        return state;
    }

    public int getPrice() {
        int price = 0;
        for (Pizza pizza : pizzas.keySet()) {
            price += pizza.getFullPrice();
        }

        return price;
    }

    public User getUser() {
        return user;
    }

}
