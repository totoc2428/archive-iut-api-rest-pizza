package controleurs.util;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.fasterxml.jackson.databind.ObjectMapper;

import dao.SQL.terminal.TerminalStyle;
import dao.util.TokenDAO;
import dto.util.RESAPIToken;
import dto.util.RESAPITokenLevel;
import io.jsonwebtoken.io.IOException;

@WebServlet("/authorization/get/*")
public class AuthorizationGetRestAPI extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException, java.io.IOException {
        res.setContentType("application/json;charset=UTF-8");

        if (isAuthorised(req, res)) {
            addToken(req, res);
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
                    res.sendError(HttpServletResponse.SC_BAD_REQUEST);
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
        return true;
    }
}
