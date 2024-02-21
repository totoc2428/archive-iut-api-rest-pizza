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

}
