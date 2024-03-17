package controleurs.pizza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.List;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.fasterxml.jackson.databind.ObjectMapper;

import controleurs.HttpPatchServelet;
import controleurs.util.AuthorizationCheckRestAPI;
import dao.SQL.terminal.TerminalStyle;
import dao.pizza.PizzaDAO;
import dto.pizza.Pizza;

@WebServlet("/pizzas/*")
public class PizzaRestApi extends HttpPatchServelet {
    private final static String CONTENT_TYPE = "application/json;charset=UTF-8";

    /////////////////////////////// GET ////////////////////////////////
    public void doGet(HttpServletRequest req, HttpServletResponse res) {
        try {
            if (AuthorizationCheckRestAPI.isGetAuthorised(req, res)) {
                res.setContentType(CONTENT_TYPE);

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
            } else {
                res.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            }
        } catch (Exception e) {
            TerminalStyle.showError(e.getMessage());
        }
    }

    /////////////////////////////// POST////////////////////////////////

    public void doPost(HttpServletRequest req, HttpServletResponse res) {
        try {
            res.setContentType(CONTENT_TYPE);
            if (AuthorizationCheckRestAPI.isPostAuthorised(req, res)) {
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
                    if (splits.length == 2) {
                        String inputLine;
                        String readLine = "";
                        BufferedReader in = new BufferedReader(new InputStreamReader(req.getInputStream()));

                        while ((inputLine = in.readLine()) != null) {
                            readLine += inputLine;
                        }
                        System.out.println(readLine);

                        @SuppressWarnings("unchecked")
                        HashMap<String, String> ingredients = mapper.readValue(readLine, HashMap.class);
                        String[] ilist = ingredients.get("ingredient").replace("[", "").replace("]", "").split(",");
                        System.out.println(ingredients);
                        if (ilist != null) {
                            for (String i : ilist) {
                                System.out.println(i);
                                PizzaDAO.addIngredient(Integer.parseInt(splits[1]), Integer.parseInt(i));
                            }
                        }
                    } else {
                        res.sendError(HttpServletResponse.SC_REQUESTED_RANGE_NOT_SATISFIABLE);
                    }
                }

            } else {
                res.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            }
        } catch (Exception e) {
            TerminalStyle.showError(e.getMessage());
        }
    }

    /////////////////////////////// DELETE ////////////////////////////////

    public void doDelete(HttpServletRequest req, HttpServletResponse res) {
        if (AuthorizationCheckRestAPI.isDeleteAuthorized(req, res)) {
            res.setContentType(CONTENT_TYPE);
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

    }

    /////////////////////////////// PATCH ////////////////////////////////
    @Override
    public void doPatch(HttpServletRequest req, HttpServletResponse res) {
        try {
            res.sendError(HttpServletResponse.SC_NOT_IMPLEMENTED);
        } catch (IOException e) {
            TerminalStyle.showError(e.getMessage());
        }
    }
}
