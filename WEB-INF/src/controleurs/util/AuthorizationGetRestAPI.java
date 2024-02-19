package controleurs.util;

import java.io.PrintWriter;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.fasterxml.jackson.databind.ObjectMapper;

import dao.util.TokenDAO;
import dto.util.RESAPIToken;
import io.jsonwebtoken.io.IOException;

@WebServlet("/Authorization/check/*")
public class AuthorizationGetRestAPI extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException, java.io.IOException {
        res.setContentType("application/json;charset=UTF-8");
        PrintWriter out = res.getWriter();
        ObjectMapper objectMapper = new ObjectMapper();
        String info = req.getPathInfo();
        TokenDAO tokenDAO = new TokenDAO();
        if (info == null || info.equals("/")) {
            ArrayList<RESAPIToken> l = tokenDAO.findAll();
            String jsonstring = objectMapper.writeValueAsString(l);
            out.print(jsonstring);
        } else {
            String[] splits = info.split("/");
            if (splits.length != 2) {
                res.sendError(HttpServletResponse.SC_BAD_REQUEST);
            }
            String paramter = splits[1];
            RESAPIToken resapiToken = null;
            switch (paramter) {
                case "3":
                    resapiToken = RESAPIToken.generate(3);
                    break;
                case "2":
                    resapiToken = RESAPIToken.generate(2);
                    break;
                default:
                    resapiToken = RESAPIToken.generate(1);
                    break;
            }
            out.print(objectMapper.writeValueAsString(resapiToken));
        }
    }
}
