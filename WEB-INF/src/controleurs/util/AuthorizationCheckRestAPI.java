package controleurs.util;

import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.fasterxml.jackson.databind.ObjectMapper;

import dao.SQL.terminal.TerminalStyle;
import dao.util.TokenDAO;
import dto.util.RESAPIToken;
import io.jsonwebtoken.io.IOException;

@WebServlet("/authorization/check/*")
public class AuthorizationCheckRestAPI extends HttpServlet {
    private TokenDAO tokenDAO = new TokenDAO();
    private ObjectMapper objectMapper = new ObjectMapper();

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException, java.io.IOException {
        res.setContentType("application/json;charset=UTF-8");

        if (isAuthorised(req, res)) {
            String info = req.getPathInfo();
            if (info == null || info.equals("/")) {
                getAll(req, res);
            } else {
                getById(req, res, info);
            }
        }
    }

    private boolean isAuthorised(HttpServletRequest req, HttpServletResponse res) {
        return true;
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

    /////////////////////////////// GET ////////////////////////////////
    public static boolean isGetAuthorised(HttpServletRequest req, HttpServletResponse res) {
        return true;
    }

    /////////////////////////////// POST////////////////////////////////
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
    /////////////////////////////// DELETE ////////////////////////////////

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

    /////////////////////////////// PATCH ////////////////////////////////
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
