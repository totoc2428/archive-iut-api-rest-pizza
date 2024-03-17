package controleurs.commandes;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;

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
    public void doGet(HttpServletRequest req, HttpServletResponse res) {
        res.setContentType(CONTENT_TYPE);
        try {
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
                    if (splits.length == 3 && splits[2].equals("prixfinal")) {
                        c = CommandeDAO.findById(Integer.parseInt(id));
                        res.getWriter().print(c.getPrice());
                    } else {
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

                }
            } else {
                res.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            }
        } catch (Exception e) {
            TerminalStyle.showError(e.getMessage());
        }

    }

    /////////////////////////////// POST////////////////////////////////
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse res) {
        res.setContentType(CONTENT_TYPE);
        if (AuthorizationCheckRestAPI.isPostAuthorised(req, res)) {
            String infos = req.getPathInfo();
            ObjectMapper mapper = new ObjectMapper();

            if (infos == null || infos.equals("/")) {
                try {
                    String inputLine;
                    String readLine = "";

                    BufferedReader in = new BufferedReader(new InputStreamReader(req.getInputStream()));

                    while ((inputLine = in.readLine()) != null) {
                        readLine += inputLine;
                    }

                    TerminalStyle.showWarning(inputLine);

                    @SuppressWarnings("unchecked")
                    HashMap<String, String> mapC = mapper.readValue(readLine, HashMap.class);
                    if (mapC != null) {
                        if (CommandeDAO.addCommandWithMap(mapC)) {
                            res.getWriter().print(mapper.writeValueAsString(mapC));
                        } else {
                            res.sendError(HttpServletResponse.SC_CONFLICT);
                        }
                    }
                } catch (IOException e) {
                    TerminalStyle.showError(e.getMessage());
                }
            } else {
                try {
                    res.sendError(HttpServletResponse.SC_BAD_REQUEST);
                } catch (IOException e) {
                    TerminalStyle.showError(e.getMessage());
                }
            }
        } else {
            try {
                res.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            } catch (IOException e) {
                TerminalStyle.showError(e.getMessage());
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
