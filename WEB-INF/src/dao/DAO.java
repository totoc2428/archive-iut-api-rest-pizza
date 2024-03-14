package dao;

import dao.SQL.SQLManager;

public abstract class DAO {
    protected static SQLManager sqlManager = new SQLManager();

    public SQLManager getSqlManager() {
        return sqlManager;
    }
}
