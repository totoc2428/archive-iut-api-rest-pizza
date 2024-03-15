package controleurs.pizza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.fasterxml.jackson.databind.ObjectMapper;

import dao.SQL.terminal.TerminalStyle;
import dao.pizza.PizzaDAO;
import dao.util.TokenDAO;
import dto.ingredient.Ingredient;
import dto.pizza.Pizza;
import dto.util.RESAPIToken;

@WebServlet("/pizzas/*")
public class PizzaRestApi extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            res.setContentType("application/json;charset=UTF-8");

            ObjectMapper mapper = new ObjectMapper();
            String info = req.getPathInfo();

            if (info == null || info.equals("/")) {
                List<Pizza> pizzas = PizzaDAO.findAll();
                String jsonString = mapper.writeValueAsString(pizzas);
                res.getWriter().println(jsonString);
            } else {
                String[] splits = info.split("/");
                if (splits.length == 2) {
                    String id = splits[1];
                    Pizza p = null;

                    p = PizzaDAO.findById(Integer.parseInt(id));
                    String jsonString = mapper.writeValueAsString(p);
                    res.getWriter().println(jsonString);

                    if (p == null) {
                        res.sendError(HttpServletResponse.SC_NOT_FOUND);
                    }
                } else if (splits.length == 3 && splits[2].equals("prixfinal")) {
                    String id = splits[1];
                    Pizza p = null;

                    p = PizzaDAO.findById(Integer.parseInt(id));
                    String jsonString = mapper.writeValueAsString(p.getFullPrice());
                    res.getWriter().println(jsonString);
                } else {
                    res.sendError(HttpServletResponse.SC_BAD_REQUEST);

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
                System.out.println(req);
                String infos = req.getPathInfo();
                ObjectMapper mapper = new ObjectMapper();

                if (infos == null || infos.equals("/")) {
                    String inputLine;
                    String readLine = "";

                    BufferedReader in = new BufferedReader(new InputStreamReader(req.getInputStream()));

                    while ((inputLine = in.readLine()) != null) {
                        readLine += inputLine;
                    }

                    TerminalStyle.showWarning(inputLine);

                    // String ingredientsString = getIngredientSubstring(readLine);
                    // String pizzaString = readLine.replace(",\"ingredients\":[" +
                    // ingredientsString + "]", "");
                    @SuppressWarnings("unchecked")
                    HashMap<String, String> p = mapper.readValue(readLine, HashMap.class);
                    System.out.println(p.toString());
                    if (p != null) {
                        System.out.println(("non null"));
                        if (PizzaDAO.add(p)) {
                            res.getWriter().print(mapper.writeValueAsString(p));
                        } else {
                            res.sendError(HttpServletResponse.SC_CONFLICT);
                        }
                    }

                } else {
                    String[] splits = infos.split("/");
                    if(splits.length == 2){
                        String inputLine;
                        String readLine = "";
                        BufferedReader in = new BufferedReader(new InputStreamReader(req.getInputStream()));

                        while((inputLine = in.readLine()) != null){
                            readLine += inputLine;
                        }
                        System.out.println(readLine);

                        HashMap<String,String> ingredients = mapper.readValue(readLine, HashMap.class);
                        String[] ilist = ingredients.get("ingredient").replace("[", "").replace("]", "").split(",");
                        System.out.println(ingredients);
                        if( ilist!= null){
                            for(String i : ilist){
                                System.out.println(i);
                                PizzaDAO.addIngredient(Integer.parseInt(splits[1]), Integer.parseInt(i));
                            }
                        }
                    }
                }

            }
        } catch (Exception e) {
            TerminalStyle.showError(e.getMessage());
        }
    }

    public void doDelete(HttpServletRequest req, HttpServletResponse res) {
        res.setContentType("application/json;charset=UTF-8");
        String info = req.getPathInfo();
        String[] splits = info.split("/");
        if (splits.length == 2) {
            String id = info.split("/")[1];
            PizzaDAO.removePizzaById(Integer.parseInt(id));
        } else if (splits.length == 3) {
            int pid = Integer.parseInt(splits[1]);
            int iid = Integer.parseInt(splits[2]);
            PizzaDAO.removeIngredientFromPizza(pid, iid);
        } else {
            try {
                res.sendError(HttpServletResponse.SC_NOT_ACCEPTABLE);
            } catch (IOException e) {
                TerminalStyle.showError(e.getMessage());
            }
        }

    }

    public static String getIngredientSubstring(String jsonString) {
        String res = "";
        int start = jsonString.indexOf('[');
        int end = jsonString.indexOf(']');
        res = jsonString.substring(start, end + 1);
        return res;
    }

    public static String[] getMap(String jsonString) {
        String[] res = jsonString.split(",");
        return res;
    }

    public static void main(String[] args) {
        String json = "{\"ingredients\":[\"id\": 45,\"name\":\"testing\", \"price\":45],\"name\": \"test\", \"p_id\": 9,\"pate\": \"spaghetti\", \"price\": 5}";
        String[] l = getMap(json);
        for (String s : l) {
            System.out.println(getMap(s));
        }
    }

    // a faire post, patch, post ingredient dans une pizza

}
