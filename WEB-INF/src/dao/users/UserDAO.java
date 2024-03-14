package dao.users;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import dao.DAO;
import dao.SQL.terminal.TerminalStyle;
import dto.utilisateur.User;

public abstract class UserDAO extends DAO {
    private final static String TABLE_NAME = "users";
    private final static String[] TABLE_COLUMMS = new String[] { "u_id", "name", "email", "password" };

    public static ArrayList<User> findAllUser() {
        ArrayList<User> users = new ArrayList<User>();

        sqlManager.connect();

        ResultSet rs = sqlManager.selectInTable(TABLE_NAME, "*");

        try {
            while (rs.next()) {
                int u_id = rs.getInt(1);
                String name = rs.getString(2);
                String email = rs.getString(3);
                String password = rs.getString(4);

                users.add(new User(u_id, name, email, password));
            }
        } catch (SQLException e) {
            TerminalStyle.showError(e.getMessage());
        } finally {
            sqlManager.closeConnection();
        }

        return users;
    }

    public static User findUserById(int u_id) {
        User user = null;

        sqlManager.connect();

        ResultSet rs = sqlManager.selectInTableWhere(TABLE_NAME, "*", TABLE_COLUMMS[0] + "=" + u_id);

        try {
            while (rs.next()) {
                String name = rs.getString(2);
                String email = rs.getString(3);
                String password = rs.getString(4);

                user = new User(u_id, name, email, password);
            }
        } catch (SQLException e) {
            TerminalStyle.showError(e.getMessage());
        } finally {
            sqlManager.closeConnection();
        }

        return user;
    }
}
