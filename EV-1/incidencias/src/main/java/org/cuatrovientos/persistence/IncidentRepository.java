package org.cuatrovientos.persistence;

import org.cuatrovientos.model.Incident;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class IncidentRepository {

    private ConnectionFactory connectionFactory;

    public IncidentRepository() {
        this.connectionFactory = new ConnectionFactory();
        new DatabaseInitializer(this.connectionFactory).initialize();
    }

    /**
     * Mapea una fila del ResultSet a un objeto Incident.
     */
    private Incident map(ResultSet rs) throws SQLException {
        Incident incident = new Incident();
        incident.setId(rs.getInt("id"));
        incident.setClassroom(rs.getString("classroom"));
        incident.setDescription(rs.getString("description"));
        incident.setCreatedDate(rs.getString("created_date"));
        incident.setStatus(rs.getString("status"));
        incident.setResolution(rs.getString("resolution"));
        return incident;
    }

    /**
     * READ (Lista de todas las incidencias)
     */
    public List<Incident> findAll() {
        List<Incident> incidents = new ArrayList<>();
        String sql = "SELECT id, classroom, description, created_date, status, resolution FROM incidents";

        try (Connection connection = connectionFactory.open();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                incidents.add(map(resultSet));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return incidents;
    }

    /**
     * READ (Buscar incidencia por ID)
     */
    public Incident findById(int id) {
        String sql = "SELECT id, classroom, description, created_date, status, resolution FROM incidents WHERE id = ?";

        try (Connection connection = connectionFactory.open();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return map(resultSet);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * CREATE (Registrar nueva incidencia)
     */
    public boolean crear(Incident incident) {
        String sql = """
                INSERT INTO incidents (classroom, description, created_date, status, resolution)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection connection = connectionFactory.open();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, incident.getClassroom());
            statement.setString(2, incident.getDescription());
            statement.setString(3, incident.getCreatedDate());
            statement.setString(4, incident.getStatus());
            statement.setString(5, incident.getResolution());

            int affectedRows = statement.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * UPDATE (Editar / Resolver incidencia: actualiza resolución y pasa estado a RESUELTA)
     */
    public boolean resolver(int id, String resolution) {
        String sql = """
                UPDATE incidents
                SET resolution = ?, status = 'RESUELTA'
                WHERE id = ?
                """;

        try (Connection connection = connectionFactory.open();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, resolution);
            statement.setInt(2, id);

            int affectedRows = statement.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * DELETE (Eliminar incidencia únicamente si está RESUELTA)
     */
    public boolean eliminar(int id) {
        String sql = "DELETE FROM incidents WHERE id = ? AND status = 'RESUELTA'";

        try (Connection connection = connectionFactory.open();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            int affectedRows = statement.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}