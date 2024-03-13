package controleurs.pizza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.fasterxml.jackson.databind.ObjectMapper;

import dao.SQL.terminal.TerminalStyle;
import dao.pizza.PizzaDAODatabase;
import dao.util.TokenDAO;
import dto.pizza.Pizza;
import dto.util.RESAPIToken;

@WebServlet("/pizzas/*")
public class PizzaRestApi extends HttpServlet {
    PizzaDAODatabase pizzaDao = new PizzaDAODatabase();

    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            res.setContentType("application/json;charset=UTF-8");

            ObjectMapper mapper = new ObjectMapper();
            String info = req.getPathInfo();

            if (info == null || info.equals("/")) {
                List<Pizza> pizzas = pizzaDao.findAll();
                String jsonString = mapper.writeValueAsString(pizzas);
                res.getWriter().println(jsonString);
            } else {
                String[] splits = info.split("/");
                if (splits.length != 2) {
                    res.sendError(HttpServletResponse.SC_BAD_REQUEST);
                } else {
                    String id = splits[1];
                    Pizza p = null;

                    p = pizzaDao.findById(Integer.parseInt(id));
                    String jsonString = mapper.writeValueAsString(p);
                    res.getWriter().println(jsonString);

                    if (p == null) {
                        res.sendError(HttpServletResponse.SC_NOT_FOUND);
                    }
                }

            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private boolean isPostAuthorised(HttpServletRequest req, HttpServletResponse res) {
        boolean isValid = false;
        String tokenId = req.getParameter("key");
        TokenDAO tokenDAO = new TokenDAO();
        RESAPIToken resapiToken = tokenDAO.findById(tokenId);
        if (resapiToken != null) {
            isValid = resapiToken.getlevel().isPostAuthorized();
        }

        return isValid;
    }

    public void doPost(HttpServletRequest req, HttpServletResponse res) {
        try {
            res.setContentType("application/json;charset=UTF-8");
            if (isPostAuthorised(req, res)) {
                String info = req.getPathInfo();
                ObjectMapper mapper = new ObjectMapper();

                if (info == null || info.equals("/")) {
                    String inputLine;
                    String readLine = "";

                    BufferedReader in = new BufferedReader(new InputStreamReader(req.getInputStream()));

                    while ((inputLine = in.readLine()) != null) {
                        readLine += inputLine;
                    }

                    String ingredientsString = getIngredientSubstring(readLine);
                    String pizzaString = readLine.replace(",\"ingredients\":[" + ingredientsString + "]", "");


                    Pizza p = mapper.readValue(pizzaString, Pizza.class);
                    if (p != null) {
                        if (pizzaDao.add(p)) {
                            res.getWriter().print(mapper.writeValueAsString(p));
                        } else {
                            res.sendError(HttpServletResponse.SC_CONFLICT);
                        }

                    } else {
                        
                    }

                }

            }
        } catch (Exception e) {
            TerminalStyle.showError(e.getMessage());
        }
    }

    public String getIngredientSubstring(String jsonString){
        String res = "";
        int start = jsonString.indexOf('[');
        int end = jsonString.indexOf(']');
        res = jsonString.substring(start, end);
        return res;
    }

    public String[] getIngredientList(String jsonString){
        String[] res = jsonString.split("{*}");
        return res;
    }

}
