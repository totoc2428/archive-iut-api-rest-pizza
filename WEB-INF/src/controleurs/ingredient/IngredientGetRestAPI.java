package controleurs.ingredient;

import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.fasterxml.jackson.databind.ObjectMapper;

import dao.ingredient.IngredientDAO;
import dao.ingredient.IngredientDAODatabase;
import dto.ingredient.Ingredient;
import io.jsonwebtoken.io.IOException;

@WebServlet("/ingredients/get/*")
public class IngredientGetRestAPI extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException, java.io.IOException {
        res.setContentType("application/json;charset=UTF-8");

        ObjectMapper objectMapper = new ObjectMapper();
        String info = req.getPathInfo();
        IngredientDAO ingredientDAO = new IngredientDAODatabase();

        if (info == null || info.equals("/")) {
            ArrayList<Ingredient> l = ingredientDAO.findAll();
            String jsonstring = objectMapper.writeValueAsString(l);
            res.getWriter().print(jsonstring);
        } else {
            String[] splits = info.split("/");
            if (splits.length != 2) {
                res.sendError(HttpServletResponse.SC_BAD_REQUEST);
            }
            String id = splits[1];
            Ingredient i = ingredientDAO.findById(Integer.parseInt(id));
            if (i == null) {
                res.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
            res.getWriter().print(objectMapper.writeValueAsString(i));
        }
    }

}
