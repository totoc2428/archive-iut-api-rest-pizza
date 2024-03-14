package dao.util;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import dao.SQL.SQLManager;
import dao.SQL.terminal.TerminalStyle;
import dto.util.RESAPIToken;
import dto.util.RESAPITokenLevel;

public class TokenDAO {
    private final static String TABLE_NAME = "tokens";
    private final static String[] TABLE_COLUMMS = new String[] { "id", "acessLevel" };
    private SQLManager sqlManager;

    public TokenDAO() {
        sqlManager = new SQLManager();
    }

    public RESAPIToken findById(String id) {
        sqlManager.connect();
        RESAPIToken resapiToken = null;
        ResultSet rs = sqlManager.selectInTableWhere(TABLE_NAME, "*", TABLE_COLUMMS[0] + "='" + id + "'");
        try {
            while (rs.next()) {
                resapiToken = new RESAPIToken(RESAPITokenLevel.valueOf(rs.getString(2)), rs.getString(1));
            }
        } catch (SQLException e) {
            TerminalStyle.showError(e.getMessage());
        } finally {
            sqlManager.closeConnection();
        }

        return resapiToken;
    }

    public ArrayList<RESAPIToken> findAll() {
        sqlManager.connect();
        ArrayList<RESAPIToken> tokens = new ArrayList<RESAPIToken>();

        ResultSet rs = sqlManager.selectInTable(TABLE_NAME, "*");

        try {
            while (rs.next()) {
                tokens.add(new RESAPIToken(RESAPITokenLevel.valueOf(rs.getString(2)), rs.getString(1)));
            }
        } catch (SQLException e) {
            TerminalStyle.showError(e.getMessage());
        } finally {
            sqlManager.closeConnection();
        }

        return tokens;
    }

    public boolean add(RESAPIToken resapiToken) {
        sqlManager.connect();
        boolean added = sqlManager.insertInTable(
                TABLE_NAME, TABLE_COLUMMS,
                new String[] { resapiToken.getId(), resapiToken.getlevel().name() });
        sqlManager.closeConnection();
        return added;
    }

}
