package controleurs.commandes;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.fasterxml.jackson.databind.ObjectMapper;

import controleurs.HttpPatchServelet;
import controleurs.util.AuthorizationCheckRestAPI;
import dao.SQL.terminal.TerminalStyle;
import dao.commandes.CommandeDAO;
import dto.commandes.Commande;

@WebServlet("/commandes/*")
public class CommandeRestApi extends HttpPatchServelet {
    private final static String CONTENT_TYPE = "application/json;charset=UTF-8";

    /////////////////////////////// GET ////////////////////////////////
    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException, java.io.IOException {
        res.setContentType(CONTENT_TYPE);
        if (AuthorizationCheckRestAPI.isGetAuthorised(req, res)) {
            ObjectMapper objectMapper = new ObjectMapper();
            String info = req.getPathInfo();

            if (info == null || info.equals("/")) {
                ArrayList<Commande> c = CommandeDAO.findAllCommand();
                String jsonstring = objectMapper.writeValueAsString(c);
                res.getWriter().print(jsonstring);

            } else {
                String[] splits = info.split("/");
                String id = splits[1];
                Commande c = null;
                try {

                    c = CommandeDAO.findById(Integer.parseInt(id));
                } catch (Exception e) {
                    TerminalStyle.showError(e.getMessage());
                    c = CommandeDAO.findById(Integer.parseInt(id));
                }

                if (c == null) {
                    res.sendError(HttpServletResponse.SC_NOT_FOUND);
                }
                if (splits.length == 3 && splits[2].equals("name")) {
                    res.getWriter().print(objectMapper.writeValueAsString(c));
                } else {
                    res.getWriter().print(objectMapper.writeValueAsString(c));
                }
            }
        } else {
            res.sendError(HttpServletResponse.SC_UNAUTHORIZED);
        }

    }

    /////////////////////////////// PATCH ////////////////////////////////
    @Override
    public void doPatch(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        throw new UnsupportedOperationException("Unimplemented method 'doPatch'");
    }

}
