package carconfigurator;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {

    public static final String CONNECTION_URL =
            "jdbc:sqlserver://localhost:1433;"
            + "databaseName=CarConfiguratorDB;"
            + "encrypt=true;trustServerCertificate=true;";
    public static final String DB_USER = "sa";
    public static final String DB_PASSWORD = "YourPassword123";

    private static final String SQL_SELECT_ALL =
            "SELECT Id, ModelName, TrimLevel, FuelType, Engine, Transmission, BodyStyle, "
            + "ExteriorColor, InteriorMaterial, InteriorColor, InfotainmentOption, "
            + "ClimateControl, CruiseControl, InteriorTrim "
            + "FROM CarConfigurations ORDER BY Id";

    private static final String SQL_INSERT =
            "INSERT INTO CarConfigurations (ModelName, TrimLevel, FuelType, Engine, Transmission, "
            + "BodyStyle, ExteriorColor, InteriorMaterial, InteriorColor, InfotainmentOption, "
            + "ClimateControl, CruiseControl, InteriorTrim) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String SQL_UPDATE =
            "UPDATE CarConfigurations SET ModelName = ?, TrimLevel = ?, FuelType = ?, Engine = ?, "
            + "Transmission = ?, BodyStyle = ?, ExteriorColor = ?, InteriorMaterial = ?, "
            + "InteriorColor = ?, InfotainmentOption = ?, ClimateControl = ?, CruiseControl = ?, "
            + "InteriorTrim = ? WHERE Id = ?";

    private static final String SQL_DELETE =
            "DELETE FROM CarConfigurations WHERE Id = ?";

    /** Отваря нова връзка към базата данни. */
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(CONNECTION_URL, DB_USER, DB_PASSWORD);
    }

    public List<CarConfiguration> getAllConfigurations() throws SQLException {
        List<CarConfiguration> result = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                CarConfiguration c = new CarConfiguration(
                        rs.getInt("Id"),
                        rs.getString("ModelName"),
                        rs.getString("TrimLevel"),
                        rs.getString("FuelType"),
                        rs.getString("Engine"),
                        rs.getString("Transmission"),
                        rs.getString("BodyStyle"),
                        rs.getString("ExteriorColor"),
                        rs.getString("InteriorMaterial"),
                        rs.getString("InteriorColor"),
                        rs.getString("InfotainmentOption"),
                        rs.getString("ClimateControl"),
                        rs.getString("CruiseControl"),
                        rs.getString("InteriorTrim"));
                result.add(c);
            }
        }
        return result;
    }

    public boolean insertConfiguration(CarConfiguration c) throws SQLException {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_INSERT)) {
            fillCommonParameters(ps, c);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateConfiguration(CarConfiguration c) throws SQLException {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {
            fillCommonParameters(ps, c);
            ps.setInt(14, c.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteConfiguration(int id) throws SQLException {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_DELETE)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private void fillCommonParameters(PreparedStatement ps, CarConfiguration c) throws SQLException {
        ps.setString(1, c.getModelName());
        ps.setString(2, c.getTrimLevel());
        ps.setString(3, c.getFuelType());
        ps.setString(4, c.getEngine());
        ps.setString(5, c.getTransmission());
        ps.setString(6, c.getBodyStyle());
        ps.setString(7, c.getExteriorColor());
        ps.setString(8, c.getInteriorMaterial());
        ps.setString(9, c.getInteriorColor());
        ps.setString(10, c.getInfotainmentOption());
        ps.setString(11, c.getClimateControl());
        ps.setString(12, c.getCruiseControl());
        ps.setString(13, c.getInteriorTrim());
    }
}
