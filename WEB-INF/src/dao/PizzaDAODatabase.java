package dao;

import dao.SQL.SQLManager;
import dto.Pizza;

public class PizzaDAODatabase {
    private SQLManager sqlManager;

    public PizzaDAODatabase(){
        sqlManager = new SQLManager();
    }


    public Pizza findById(int id){
        return null;
    }
}
