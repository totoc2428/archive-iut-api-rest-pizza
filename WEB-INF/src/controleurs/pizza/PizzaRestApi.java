package controleurs.pizza;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.fasterxml.jackson.databind.ObjectMapper;

import dao.pizza.PizzaDAODatabase;
import dto.pizza.Pizza;

@WebServlet("/pizzas/*")
public class PizzaRestApi extends HttpServlet{
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
        try{
            res.setContentType("application/json;charset=UTF-8");

            ObjectMapper mapper = new ObjectMapper();
            String info = req.getPathInfo();
            PizzaDAODatabase pizzaDao = new PizzaDAODatabase();

            if(info == null || info.equals("/")){
                List<Pizza> pizzas = pizzaDao.findAll();
                String jsonString = mapper.writeValueAsString(pizzas);
                res.getWriter().println(jsonString);
            } else {
                String[] splits = info.split("/");
                if(splits.length != 2){
                    res.sendError(HttpServletResponse.SC_BAD_REQUEST);
                }else{
                    String id = splits[1];
                    Pizza p = null;

                    p = pizzaDao.findById(Integer.parseInt(id));
                    String jsonString = mapper.writeValueAsString(p);
                    res.getWriter().println(jsonString);

                    if(p == null){
                        res.sendError(HttpServletResponse.SC_NOT_FOUND);
                    }
                }


            }
        }catch(Exception e){
            e.getMessage();
        }
    }
}
