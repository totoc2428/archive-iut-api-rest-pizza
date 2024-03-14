package dao.commandes;

import java.util.ArrayList;

import dao.DAO;
import dto.commandes.Commande;

public abstract class CommandeDAO extends DAO {
    private final static String TABLE_NAME = "commandes";
    private final static String[] TABLE_COLUMMS = new String[] { "c_id", "date", "client", "state" };

    private static ArrayList<Commande> findAllCommand() {
        ArrayList<Commande> commandes = new ArrayList<Commande>();

        return commandes;
    }
}
