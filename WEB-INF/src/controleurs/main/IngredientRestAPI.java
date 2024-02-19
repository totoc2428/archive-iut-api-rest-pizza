package controleurs.main;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.fasterxml.jackson.databind.ObjectMapper;

import dao.main.IngredientDAO;
import dao.main.IngredientDAODatabase;
import dto.main.Ingredient;
import io.jsonwebtoken.io.IOException;

@WebServlet("/ingredients/*")
public class IngredientRestAPI extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException, java.io.IOException {
        res.setContentType("application/json;charset=UTF-8");
        PrintWriter out = res.getWriter();
        ObjectMapper objectMapper = new ObjectMapper();
        String info = req.getPathInfo();
        IngredientDAO ingredientDAO = new IngredientDAODatabase();
        if (info == null || info.equals("/")) {
            ArrayList<Ingredient> l = ingredientDAO.findAll();
            String jsonstring = objectMapper.writeValueAsString(l);
            out.print(jsonstring);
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
            out.print(objectMapper.writeValueAsString(i));
        }
    }

    public void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException, java.io.IOException {
        res.setContentType("application/json;charset=UTF-8");
        PrintWriter out = res.getWriter();
        ObjectMapper objectMapper = new ObjectMapper();
        String info = req.getPathInfo();

        IngredientDAO ingredientDAO = new IngredientDAODatabase();

        if (info == null || info.equals("/")) {

            String inputLine;
            String readLine = "";

            BufferedReader in = new BufferedReader(new InputStreamReader(req.getInputStream()));

            while ((inputLine = in.readLine()) != null) {
                readLine += inputLine;

            }
            Ingredient ingredient = objectMapper.readValue(readLine, Ingredient.class);
            if (ingredient != null) {
                if (ingredientDAO.doPost(ingredient)) {
                    out.print(objectMapper.writeValueAsString(ingredient));
                } else {
                    res.sendError(HttpServletResponse.SC_CONFLICT);
                }
            } else {
                res.sendError(HttpServletResponse.SC_BAD_REQUEST);
            }
        }
    }
}
