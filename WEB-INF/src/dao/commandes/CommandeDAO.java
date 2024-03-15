package dao.commandes;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;

import dao.DAO;
import dao.SQL.terminal.TerminalStyle;
import dao.pizza.PizzaDAO;
import dao.users.UserDAO;
import dto.commandes.Commande;
import dto.commandes.CommandeState;
import dto.pizza.Pizza;
import dto.utilisateur.User;

public abstract class CommandeDAO extends DAO {
    private final static String TABLE_NAME = "commandes";
    private final static String[] TABLE_COLUMMS = new String[] { "c_id", "date", "client", "state" };

    private final static String TABLE_NAME_2 = "commandes_compostions";
    private final static String[] TABLE_COLUMMS_2 = new String[] { "c_id", "p_id" };

    public static ArrayList<Commande> findAllCommand() {
        ArrayList<Commande> commandes = new ArrayList<Commande>();

        sqlManager.connect();

        ResultSet rs = sqlManager.selectInTable(TABLE_NAME, "*");

        try {
            while (rs.next()) {
                int c_id = rs.getInt(1);
                String date = rs.getString(2);
                int client = rs.getInt(3);
                String state = rs.getString(4);

                commandes.add(
                        buildCommande(c_id, date,
                                client, state));
            }
        } catch (SQLException e) {
            TerminalStyle.showError(e.getMessage());
        } finally {
            sqlManager.closeConnection();
        }

        return commandes;
    }

    public static Commande findById(int c_id) {
        Commande commande = null;

        sqlManager.connect();

        ResultSet rs = sqlManager.selectInTableWhere(TABLE_NAME, "*", TABLE_COLUMMS[0] + "=" + c_id);

        try {
            while (rs.next()) {
                String date = rs.getString(2);
                System.out.println(date);
                System.out.println(LocalDate.parse(date));
                int client = rs.getInt(3);
                String state = rs.getString(4);

                commande = buildCommande(c_id, date, client,
                        state);
            }
        } catch (SQLException e) {
            TerminalStyle.showError(e.getMessage());
        } finally {
            sqlManager.closeConnection();
        }

        return commande;
    }

    private static Commande buildCommande(int c_id, String date, int client, String state) {

        User user = UserDAO.findUserById(client);
        CommandeState commandeState = CommandeState.valueOf(state);

        ArrayList<Pizza> pizzas = new ArrayList<Pizza>();

        sqlManager.connect();

        ResultSet rs = sqlManager.selectInTableWhere(TABLE_NAME_2, TABLE_COLUMMS_2[1], TABLE_COLUMMS_2[0] + "=" + c_id);

        try {
            while (rs.next()) {
                int p_id = rs.getInt(1);
                Pizza pizza = PizzaDAO.findById(p_id);

                pizzas.add(pizza);
            }
        } catch (SQLException e) {
            TerminalStyle.showError(e.getMessage());
        } finally {
            sqlManager.closeConnection();
        }

        return new Commande(c_id, date, commandeState, user, pizzas);

    }

    public static boolean addCommand(Commande commande) {

        sqlManager.connect();

        boolean added = sqlManager.insertInTable(TABLE_NAME, TABLE_COLUMMS, new String[] { commande.getId() + "",
                commande.getDate().toString(), commande.getUser().getU_id() + "", commande.getState().name() });

        sqlManager.closeConnection();

        return added;
    }

    public static boolean addCommandWithMap(Map<String, String> map) {

        int c_id = Integer.parseInt(map.get("c_id"));
        String date = map.get("date");
        CommandeState commandeState = CommandeState.valueOf(map.get("state"));
        User user = UserDAO.findUserById(Integer.parseInt(map.get("client")));

        String[] pizzasList = map.get("pizzas").replace("[", "").replace("]", "").split(",");

        ArrayList<Pizza> pizzas = new ArrayList<Pizza>();
        for (String strId : pizzasList) {
            System.out.println(strId);
            int p_id = Integer.parseInt(strId);
            Pizza pizza = PizzaDAO.findById(p_id);

            pizzas.add(pizza);
        }

        Commande commande = new Commande(c_id, date, commandeState, user, pizzas);

        return addCommand(commande);
    }
}
