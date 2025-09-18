import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DecisionService<T extends Decision> {
    private static final String URL = "jdbc:mysql://127.0.0.1:3306/lab3";
    private static final String USER = "root";
    private static final String PASSWORD = "mysqlpassword";

    public void addDecision(T decision) {
        String query = "INSERT INTO logDecyzyjny (date, person, component, importance, description) VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setDate(1, Date.valueOf(decision.getDate()));
            preparedStatement.setString(2, decision.getPerson());
            preparedStatement.setString(3, decision.getComponent());
            preparedStatement.setInt(4, decision.getImportance());
            preparedStatement.setString(5, decision.getDescription());

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<T> viewDecisions() {
        return searchDecisions(null, null, null);
    }

    public List<T> searchDecisions(String person, String component, LocalDate date) {
        List<T> decisions = new ArrayList<>();
        StringBuilder query = new StringBuilder("SELECT * FROM logDecyzyjny WHERE 1=1");

        if (person != null && !person.isEmpty()) {
            query.append(" AND person LIKE ?");
        }
        if (component != null && !component.isEmpty()) {
            query.append(" AND component LIKE ?");
        }
        if (date != null) {
            query.append(" AND date = ?");
        }

        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement preparedStatement = connection.prepareStatement(query.toString())) {

            int index = 1;
            if (person != null && !person.isEmpty()) {
                preparedStatement.setString(index++, "%" + person + "%");
            }
            if (component != null && !component.isEmpty()) {
                preparedStatement.setString(index++, "%" + component + "%");
            }
            if (date != null) {
                preparedStatement.setDate(index++, Date.valueOf(date));
            }

            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                LocalDate decisionDate = resultSet.getDate("date").toLocalDate();
                String decisionPerson = resultSet.getString("person");
                String decisionComponent = resultSet.getString("component");
                int importance = resultSet.getInt("importance");
                String description = resultSet.getString("description");

                T decision = (T) new Decision(decisionDate, decisionPerson, decisionComponent, importance, description);
                decisions.add(decision);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return decisions;
    }
}