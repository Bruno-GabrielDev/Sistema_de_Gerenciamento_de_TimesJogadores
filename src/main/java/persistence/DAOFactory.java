package persistence;

public abstract class DAOFactory {
    public abstract PlayerDAO createPlayerDAO();
    public abstract TeamDAO createTeamDAO();

    public static DAOFactory getDAOFactory(int factoryType) {
        switch (factoryType) {
            case 1:
                return new SQLiteDAOFactory();
            default:
                return null;
        }
    }
}