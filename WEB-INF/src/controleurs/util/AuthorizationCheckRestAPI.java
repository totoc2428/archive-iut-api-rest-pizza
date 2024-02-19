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
public class AuthorizationCheckRestAPI extends HttpServlet {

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
            String id = splits[1];
            RESAPIToken i = tokenDAO.findById(id);
            if (i == null) {
                res.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
            out.print(objectMapper.writeValueAsString(i));
        }
    }
}
