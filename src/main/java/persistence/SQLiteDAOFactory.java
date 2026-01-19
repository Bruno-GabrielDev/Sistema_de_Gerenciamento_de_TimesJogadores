package persistence;

public class SQLiteDAOFactory extends DAOFactory {
    @Override
    public PlayerDAO createPlayerDAO() {
        return new SQLitePlayerDAO();
    }

    @Override
    public TeamDAO createTeamDAO() {
        return new SQLiteTeamDAO();
    }
}