package dao.SQL;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;

import dao.SQL.terminal.TerminalStyle;

public class SQLManager {
    public static SQLDriver sqlDriver = SQLDriver.POSTGRESQL;
    public Connection con;

    private String urlMachine;
    private String urlBase;
    private String userName;
    private String pwd;

    public SQLManager() {
        this(sqlDriver.getDefaultMachineName(), sqlDriver.getDefaultBaseName(), sqlDriver.getDefaultUserName(),
                sqlDriver.getDefaultUserPassord());
    }

    public SQLManager(String urlMachine, String urlBase, String name, String pwd) {
        importDriver();
        this.urlMachine = urlMachine;
        this.urlBase = urlBase;
        this.userName = name;
        this.pwd = pwd;
    }

    public void initConfig(String file) {
        if (Paths.get(file).toFile().exists()) {
            Properties p = new Properties();
            try {
                p.load(new FileInputStream(file));
                String driver = p.getProperty("driver");
                String url = p.getProperty("url");
                String login = p.getProperty("login");
                String pwd = p.getProperty("pwd");

                initDriver(driver);
                con = makeConnection(url, login, pwd);
                TerminalStyle.showDone(" File init is done.");

            } catch (IOException e) {
                TerminalStyle.showError(e.getMessage());
                System.exit(1);

            }
        } else {
            TerminalStyle.showError(new FileNotFoundException(file + " not found \n").getMessage());
        }
    }

    private Connection makeConnection(String url, String name, String pwd) {
        try {

            TerminalStyle.showInformation(" Try to connect " + url);
            Connection c = DriverManager.getConnection(url, name, pwd);
            TerminalStyle.showDone(" Connected to :" + url);

            return c;
        } catch (SQLException e) {
            TerminalStyle.showError(e.getMessage());
            return null;
        }
    }

    public void importDriver() {
        try {
            TerminalStyle.showInformation("Try to import " + sqlDriver.getImportName() + "driver.");
            Class.forName(sqlDriver.getImportName());
            TerminalStyle.showDone("The import of " + sqlDriver.getImportName() + " is done.");

        } catch (ClassNotFoundException e) {
            TerminalStyle.showError(e.getMessage());
        }
    }

    public Connection setup(String urlMachine, String urlBase, String name, String pwd) {
        String url = "jdbc:" + sqlDriver.getAdress() + "://" + urlMachine + "/" + urlBase;
        return makeConnection(url, name, pwd);
    }

    public void connect() {
        if (con == null) {
            initConnection();
        } else {
            try {
                if (con.isClosed()) {
                    initConnection();
                }
            } catch (SQLException e) {
                TerminalStyle.showError(e.getMessage());
            }
        }
    }

    private void initConnection() {
        con = setup(urlMachine, urlBase, userName, pwd);
    }

    private void initDriver(String name) {
        if (SQLDriver.isInPath(name)) {
            sqlDriver = SQLDriver.getDriverWithPath(name);
        }
    }

    public void closeConnection() {
        if (con != null) {
            try {
                if (!con.isClosed()) {
                    try {
                        con.close();
                        TerminalStyle.showDone("Connection close.");
                        TerminalStyle.showWarning("Warning ! Connection is now closed ! ");
                    } catch (SQLException e) {
                        TerminalStyle.showError(e.getMessage());
                    }
                }
            } catch (SQLException e) {
                TerminalStyle.showError(e.getMessage());
            }
        }
    }

    /* CREATE Table */

    public void createTable(String tableName, String[] arguments) {
        tableName = tableName.toLowerCase();
        String argument = "";
        for (int i = 1; i < arguments.length; i++) {
            argument += i == arguments.length - 1 ? arguments[i] : arguments[i] + ",";
        }
        try {
            java.sql.Statement stmt = con.createStatement();

            String request = " CREATE TABLE " + tableName + "(" + arguments[0] + " PRIMARY KEY, " + argument + ")";
            TerminalStyle.showInformation(" Try : ' " + request + " ' SQL request.");
            stmt.executeUpdate(request);

            TerminalStyle.showDone("The table " + tableName + " weas created.");
        } catch (SQLException e) {
            TerminalStyle.showError(e.getMessage());
        }

    }

    /* DROP table */

    public void dropTable(String tableName) {
        TerminalStyle.showWarning(" Warning you will remove the table " + tableName + " and all his data.");
        try {
            java.sql.Statement stmt = con.createStatement();

            String request = "DROP TABLE IF EXISTS " + tableName;
            TerminalStyle.showInformation(" Try : ' " + request + " ' SQL request.");
            stmt.executeUpdate(request);

            TerminalStyle.showDone("The select resquest is done.");
        } catch (SQLException e) {
            TerminalStyle.showError(e.getMessage());
        }
    }

    /* TRUNCATE TABLE */
    public void truncateTable(String tableName) {
        TerminalStyle.showWarning(" Warning ! You will remove all the data of the table " + tableName);
        try {
            java.sql.Statement stmt = con.createStatement();

            String request = "TRUNCATE TABLE " + tableName;
            TerminalStyle.showInformation(" Try : ' " + request + " ' SQL request.");
            stmt.executeUpdate(request);

            TerminalStyle.showDone("The select resquest is done.");
        } catch (SQLException e) {
            TerminalStyle.showError(e.getMessage());
        }

    }
    /* SELECT IN TABLE */

    public ResultSet selectInTable(String table, String column) {
        try {
            java.sql.Statement stmt = con.createStatement();

            String request = "SELECT " + column + " FROM " + table;
            TerminalStyle.showInformation(" Try : ' " + request + " ' SQL request.");
            ResultSet rs = stmt.executeQuery(request);

            TerminalStyle.showDone("The select resquest is done.");

            return rs;
        } catch (SQLException e) {
            TerminalStyle.showError(e.getMessage());
            return null;
        }
    }

    public ResultSet selectInTableWhere(String table, String column, String condition) {
        try {
            java.sql.Statement stmt = con.createStatement();

            String request = "SELECT " + column + " FROM " + table + " WHERE " + condition;
            TerminalStyle.showInformation(" Try : ' " + request + " ' SQL request.");
            ResultSet rs = stmt.executeQuery(request);

            TerminalStyle.showDone("The select resquest is done.");
            return rs;
        } catch (SQLException e) {
            TerminalStyle.showError(e.getMessage());
            return null;
        }
    }

    public ResultSet selectInTableOrderBy(String table, String column, String filter) {
        try {
            java.sql.Statement stmt = con.createStatement();

            String request = "SELECT " + column + " FROM " + table + " ORDER BY " + filter;
            TerminalStyle.showInformation(" Try : ' " + request + " ' SQL request.");
            ResultSet rs = stmt.executeQuery(request);

            TerminalStyle.showDone("The select resquest is done.");

            return rs;
        } catch (SQLException e) {
            TerminalStyle.showError(e.getMessage());
            return null;
        }
    }

    public ResultSet selectInTableOrderByWhere(String table, String column, String condition, String filter) {
        try {
            java.sql.Statement stmt = con.createStatement();

            String request = "SELECT " + column + " FROM " + table + " WHERE " + condition + " ORDER BY " + filter;
            TerminalStyle.showInformation(" Try : ' " + request + " ' SQL request.");
            ResultSet rs = stmt.executeQuery(request);

            TerminalStyle.showDone("The select resquest is done.");

            return rs;
        } catch (SQLException e) {
            TerminalStyle.showError(e.getMessage());
            return null;
        }
    }

    /* DELETE IN TABLE */
    public ResultSet deleteInTableWhere(String table, String condition) {
        try {
            java.sql.Statement stmt = con.createStatement();

            TerminalStyle.showWarning("Warning ! You will delete data !");

            String request = "DELETE FROM " + table + " WHERE " + condition;
            TerminalStyle.showInformation(" Try : ' " + request + " ' SQL request.");

            ResultSet rs = stmt.executeQuery(request);

            TerminalStyle.showDone("The delete resquest is done.");

            return rs;
        } catch (SQLException e) {
            TerminalStyle.showError(e.getMessage());
            return null;
        }
    }

    /* INSERT IN TABLE */
    public boolean insertInTable(String nomTable, String[] valuesNames, String[] values) {
        TerminalStyle.showWarning("Warning ! Begin a insert request !");

        String request = "INSERT INTO " + nomTable + " (";
        String value = "";
        String valueValue = "";

        for (String valueName : valuesNames) {
            value += " " + valueName + ",";
            valueValue += " ? ,";

        }
        value = value.substring(0, value.length() - 1) + " ) ";
        valueValue = valueValue.substring(0, valueValue.length() - 1) + " ) ";
        request += value + " VALUES ( ";
        request += valueValue;

        TerminalStyle.showInformation(" Try : ' " + request + " ' SQL request.");
        PreparedStatement ps;
        try {
            ps = con.prepareStatement(request);
            for (int i = 0; i < values.length; i++) {
                try {
                    ps.setInt(i + 1, Integer.parseInt(values[i]));
                } catch (Exception e) {
                    TerminalStyle.showError("Error not a  int ! " + e.getMessage());
                    try {
                        ps.setDouble(i + 1, Double.parseDouble(values[i]));
                    } catch (Exception e2) {
                        TerminalStyle.showError("Error not a  double ! " + e.getMessage());
                        ps.setString(i + 1, values[i]);
                        TerminalStyle.showInformation("Element saved as a String.");
                    }
                }
            }

            ps.executeUpdate();
            TerminalStyle.showDone("The insert resquest is done.");

            return true;
        } catch (SQLException e) {
            TerminalStyle.showError(e.getMessage());
            TerminalStyle.showError(e.getLocalizedMessage());

            return false;
        }
    }

    /* QUERY */
    public ResultSet selectQueryExecutor(String query) {
        ResultSet rs = null;
        TerminalStyle.showInformation(" Try : ' " + query + " ' SQL request.");
        try {
            PreparedStatement ps = con.prepareStatement(query);
            rs = ps.executeQuery();
        } catch (Exception e) {
            TerminalStyle.showError(e.getMessage());
        }
        return rs;
    }

    /* commit */

    public void setAutoCommit(boolean value) {
        try {
            TerminalStyle.showWarning(" Warning ! Editing the autocomit value !");
            con.setAutoCommit(value);
            TerminalStyle.showWarning("Warning ! The autocomit value is now : " + value);
            TerminalStyle.showDone("Autocomit value updated.");
        } catch (SQLException e) {
            TerminalStyle.showError(e.getMessage());
        }
    }

}
