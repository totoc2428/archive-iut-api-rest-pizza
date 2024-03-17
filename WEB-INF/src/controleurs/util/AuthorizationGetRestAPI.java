package controleurs.util;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.fasterxml.jackson.databind.ObjectMapper;

import controleurs.HttpPatchServelet;
import dao.SQL.terminal.TerminalStyle;
import dao.users.UserDAO;
import dao.util.TokenDAO;
import dto.util.RESAPIToken;
import dto.util.RESAPITokenLevel;
import dto.utilisateur.User;
import io.jsonwebtoken.io.IOException;

@WebServlet("/authorization/add/*")
public class AuthorizationGetRestAPI extends HttpPatchServelet {

    /////////////////////////////// GET ////////////////////////////////
    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse res) {
        try {
            res.sendError(HttpServletResponse.SC_NOT_IMPLEMENTED);
        } catch (Exception e) {
            TerminalStyle.showError(e.getMessage());
        }
    }

    /////////////////////////////// POST ////////////////////////////////

    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException, java.io.IOException {
        res.setContentType("application/json;charset=UTF-8");
        if (isAuthorised(req, res)) {
            addToken(req, res);
        } else {
            try {
                res.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            } catch (Exception e) {
                TerminalStyle.showError(e.getMessage());
            }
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

    private void addToken(HttpServletRequest req, HttpServletResponse res) {
        ObjectMapper objectMapper = new ObjectMapper();
        String info = req.getPathInfo();
        TokenDAO tokenDAO = new TokenDAO();

        if (info == null || info.equals("/")) {
            try {
                res.sendError(HttpServletResponse.SC_BAD_REQUEST);
            } catch (java.io.IOException e) {
                TerminalStyle.showError(e.getMessage());
            }
        } else {
            String[] splits = info.split("/");
            if (splits.length != 2) {
                try {
                    res.sendError(HttpServletResponse.SC_REQUESTED_RANGE_NOT_SATISFIABLE);
                } catch (java.io.IOException e) {
                    TerminalStyle.showError(e.getMessage());
                }
            }
            String paramter = splits[1];
            RESAPIToken resApiToken = null;
            switch (paramter) {
                case "4":
                    resApiToken = RESAPIToken.generate(RESAPITokenLevel.LEVEL_4, tokenDAO.findAll());
                    break;
                case "3":
                    resApiToken = RESAPIToken.generate(RESAPITokenLevel.LEVEL_3, tokenDAO.findAll());
                    break;
                case "2":
                    resApiToken = RESAPIToken.generate(RESAPITokenLevel.LEVEL_2, tokenDAO.findAll());
                    break;
                default:
                    resApiToken = RESAPIToken.generate(RESAPITokenLevel.LEVEL_1, tokenDAO.findAll());
                    break;
            }
            try {
                tokenDAO.add(resApiToken);
                res.getWriter().print(objectMapper.writeValueAsString(resApiToken));
            } catch (java.io.IOException e) {
                TerminalStyle.showError(e.getMessage());
            }
        }
    }

    private boolean isAuthorised(HttpServletRequest req, HttpServletResponse res) {
        boolean isAuthorised = false;
        String strU_id = req.getParameter("u_id");
        String paswword = req.getParameter("password");
        try {
            int u_id = Integer.parseInt(strU_id);
            User user = UserDAO.findUserById(u_id);
            if (user != null) {
                if (user.checPasword(paswword)) {
                    isAuthorised = true;
                }
            } else {
                try {
                    res.sendError(HttpServletResponse.SC_FORBIDDEN);
                } catch (java.io.IOException e1) {
                    TerminalStyle.showError(e1.getMessage());
                }
            }
        } catch (Exception e) {
            try {
                res.sendError(HttpServletResponse.SC_BAD_REQUEST);
            } catch (java.io.IOException e1) {
                TerminalStyle.showError(e1.getMessage());
            }
            TerminalStyle.showError(e.getMessage());
        }

        return isAuthorised;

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
}
