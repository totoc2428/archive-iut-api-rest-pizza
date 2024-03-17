package controleurs.util;

import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.fasterxml.jackson.databind.ObjectMapper;

import controleurs.HttpPatchServelet;
import dao.SQL.terminal.TerminalStyle;
import dao.util.TokenDAO;
import dto.util.RESAPIToken;
import io.jsonwebtoken.io.IOException;

@WebServlet("/authorization/check/*")
public class AuthorizationCheckRestAPI extends HttpPatchServelet {
    private TokenDAO tokenDAO = new TokenDAO();
    private ObjectMapper objectMapper = new ObjectMapper();

    /////////////////////////////// GET ////////////////////////////////
    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException, java.io.IOException {
        res.setContentType("application/json;charset=UTF-8");

        if (isGetAuthorised(req, res)) {
            String info = req.getPathInfo();
            if (info == null || info.equals("/")) {
                getAll(req, res);
            } else {
                getById(req, res, info);
            }
        } else {
            res.sendError(HttpServletResponse.SC_UNAUTHORIZED);
        }
    }

    private void getAll(HttpServletRequest req, HttpServletResponse res) {

        ArrayList<RESAPIToken> l = tokenDAO.findAll();
        String jsonstring;
        try {
            jsonstring = objectMapper.writeValueAsString(l);
            res.getWriter().print(jsonstring);
        } catch (java.io.IOException e) {
            TerminalStyle.showError(e.getMessage());

        }

    }

    private void getById(HttpServletRequest req, HttpServletResponse res, String info) {
        String[] splits = info.split("/");
        if (splits.length != 2) {
            try {
                res.sendError(HttpServletResponse.SC_BAD_REQUEST);
            } catch (java.io.IOException e) {
                TerminalStyle.showError(e.getMessage());
            }
        }
        String id = splits[1];
        RESAPIToken i = tokenDAO.findById(id);
        if (i == null) {
            try {
                res.sendError(HttpServletResponse.SC_NOT_FOUND);
            } catch (java.io.IOException e) {
                TerminalStyle.showError(e.getMessage());

            }
        }
        try {
            res.getWriter().print(objectMapper.writeValueAsString(i));
        } catch (java.io.IOException e) {
            TerminalStyle.showError(e.getMessage());

        }
    }

    /////////////////////////////// POST ////////////////////////////////
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse res) {
        try {
            res.sendError(HttpServletResponse.SC_NOT_IMPLEMENTED);
        } catch (Exception e) {
            TerminalStyle.showError(e.getMessage());
        }
    }

    /////////////////////////////// DELETE ////////////////////////////////
    @Override
    public void doDelete(HttpServletRequest req, HttpServletResponse res) {
        try {
            res.sendError(HttpServletResponse.SC_NOT_IMPLEMENTED);
        } catch (Exception e) {
            TerminalStyle.showError(e.getMessage());
        }
    }

    /////////////////////////////// PATCH ////////////////////////////////
    @Override
    public void doPatch(HttpServletRequest req, HttpServletResponse res) {
        try {
            res.sendError(HttpServletResponse.SC_NOT_IMPLEMENTED);
        } catch (Exception e) {
            TerminalStyle.showError(e.getMessage());
        }
    }

    /////////////////////////////// GET AUTHORISATION
    public static boolean isGetAuthorised(HttpServletRequest req, HttpServletResponse res) {
        return true;
    }

    /////////////////////////////// POST AUTHORISATION
    public static boolean isPostAuthorised(HttpServletRequest req, HttpServletResponse res) {
        boolean isValid = false;
        String tokenId = req.getParameter("key");
        TokenDAO tokenDAO = new TokenDAO();
        RESAPIToken resapiToken = tokenDAO.findById(tokenId);
        if (resapiToken != null) {
            isValid = resapiToken.getlevel().isPostAuthorized();
        }

        return isValid;
    }
    /////////////////////////////// DELETE AUTHORISATION

    public static boolean isDeleteAuthorized(HttpServletRequest req, HttpServletResponse res) {
        boolean isValid = false;
        String tokenId = req.getParameter("key");
        TokenDAO tokenDAO = new TokenDAO();
        RESAPIToken resapiToken = tokenDAO.findById(tokenId);
        System.out.println(resapiToken);
        if (resapiToken != null) {
            isValid = resapiToken.getlevel().isDeleteAuthorized();
        }

        return isValid;
    }

    /////////////////////////////// PATCH AUTHORISATION
    public static boolean isPatchAuthorized(HttpServletRequest req, HttpServletResponse res) {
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
