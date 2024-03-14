package controleurs.ingredient;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.fasterxml.jackson.databind.ObjectMapper;

import controleurs.HttpPatchServelet;
import dao.SQL.terminal.TerminalStyle;
import dao.ingredient.IngredientDAODatabase;
import dao.util.TokenDAO;
import dto.ingredient.Ingredient;
import dto.util.RESAPIToken;
import io.jsonwebtoken.io.IOException;

@WebServlet("/ingredients/*")
public class IngredientRestApi extends HttpPatchServelet {
    private final static String CONTENT_TYPE = "application/json;charset=UTF-8";
    IngredientDAODatabase ingredientDAO = new IngredientDAODatabase();

    /////////////////////////////// GET ////////////////////////////////
    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException, java.io.IOException {
        res.setContentType(CONTENT_TYPE);

        if (isGetAuthorised(req, res)) {
            ObjectMapper objectMapper = new ObjectMapper();
            String info = req.getPathInfo();

            if (info == null || info.equals("/")) {
                ArrayList<Ingredient> l = ingredientDAO.findAll();
                String jsonstring = objectMapper.writeValueAsString(l);
                res.getWriter().print(jsonstring);

            } else {
                String[] splits = info.split("/");
                String id = splits[1];
                Ingredient i = null;
                try {

                    i = ingredientDAO.findById(Integer.parseInt(id));
                } catch (Exception e) {
                    TerminalStyle.showError(e.getMessage());
                    i = ingredientDAO.findById(Integer.parseInt(id));
                }

                if (i == null) {
                    res.sendError(HttpServletResponse.SC_NOT_FOUND);
                }
                if(splits.length == 3 && splits[2].equals("name")){
                    res.getWriter().print(objectMapper.writeValueAsString(i.getName()));
                } else {
                    res.getWriter().print(objectMapper.writeValueAsString(i));
                }
            }
        } else {
            res.sendError(HttpServletResponse.SC_UNAUTHORIZED);
        }
    }

    private boolean isGetAuthorised(HttpServletRequest req, HttpServletResponse res) {
        return true;
    }

    /////////////////////////////// POST////////////////////////////////

    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException, java.io.IOException {
        res.setContentType(CONTENT_TYPE);
        if (isPostAuthorised(req, res)) {
            addElement(req, res);
        } else {
            res.sendError(HttpServletResponse.SC_UNAUTHORIZED);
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

        return true;
    }

    private void addElement(HttpServletRequest req, HttpServletResponse res) {
        ObjectMapper objectMapper = new ObjectMapper();
        String info = req.getPathInfo();

        if (info == null || info.equals("/")) {

            String inputLine;
            String readLine = "";

            BufferedReader in;
            try {
                in = new BufferedReader(new InputStreamReader(req.getInputStream()));
                while ((inputLine = in.readLine()) != null) {
                    readLine += inputLine;

                }
                Ingredient ingredient = objectMapper.readValue(readLine, Ingredient.class);
                if (ingredient != null) {
                    if (ingredientDAO.add(ingredient)) {
                        res.getWriter().print(objectMapper.writeValueAsString(ingredient));
                    } else {
                        res.sendError(HttpServletResponse.SC_CONFLICT);
                    }
                } else {
                    res.sendError(HttpServletResponse.SC_BAD_REQUEST);
                }
            } catch (java.io.IOException e) {
                TerminalStyle.showError(e.getMessage());
            }

        }
    }

    /////////////////////////////// DELETE ////////////////////////////////
    @Override
    public void doDelete(HttpServletRequest req, HttpServletResponse res) {
        res.setContentType("application/json;charset=UTF-8");
        if (isDeleteAuthorized(req, res)) {
            String info = req.getPathInfo();
            String id = info.split("/")[1];
            ingredientDAO.removeIngredientById(Integer.parseInt(id));
        } else {
            try {
                res.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            } catch (java.io.IOException e) {
                TerminalStyle.showError(e.getMessage());
            }
        }
    }

    private boolean isDeleteAuthorized(HttpServletRequest req, HttpServletResponse res) {
        boolean isValid = false;
        String tokenId = req.getParameter("key");
        TokenDAO tokenDAO = new TokenDAO();
        RESAPIToken resapiToken = tokenDAO.findById(tokenId);
        System.out.println(resapiToken);
        if (resapiToken != null) {
            isValid = resapiToken.getlevel().isDeleteAuthorized();
        }

        return true;
    }

    /////////////////////////////// PATCH ////////////////////////////////

    @Override
    public void doPatch(HttpServletRequest req, HttpServletResponse res) {

        if (patchRequestIsCorrect(req, res)) {
            if (isPatchAuthorized(req, res)) {
                String[] infos = req.getPathInfo().split("/");

                int id = Integer.parseInt(infos[1]);
                String name = req.getParameter("name");
                System.out.println(req.getParameter("price"));
                int price = Integer.parseInt(req.getParameter("price"));
                Ingredient ingredient = new Ingredient(id, name, price);
                ingredientDAO.edit(ingredient);
            } else {
                try {
                    res.sendError(HttpServletResponse.SC_UNAUTHORIZED);
                } catch (java.io.IOException e) {
                    TerminalStyle.showError(e.getMessage());
                }
            }
        } else {
            try {
                res.sendError(HttpServletResponse.SC_BAD_REQUEST);
            } catch (java.io.IOException e) {
                TerminalStyle.showError(e.getMessage());
            }
        }
    }

    private boolean patchRequestIsCorrect(HttpServletRequest req, HttpServletResponse res) {
        return (req.getPathInfo() != null && !req.getPathInfo().equals("/")) &&
                (req.getParameter("name") != null) && (req.getParameter("price") != null);

    }

    private boolean isPatchAuthorized(HttpServletRequest req, HttpServletResponse res) {
        boolean isValid = false;
        String tokenId = req.getParameter("key");
        TokenDAO tokenDAO = new TokenDAO();
        RESAPIToken resapiToken = tokenDAO.findById(tokenId);
        System.out.println(resapiToken);
        if (resapiToken != null) {
            isValid = resapiToken.getlevel().isPatchAuthorized();
        }

        return isValid;
    }

}
