/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author ALI
 */


import beans.Stage;
import java.math.BigDecimal;
import java.sql.*;

public class StageDAO {

    public boolean save(Stage s) throws SQLException {
        String sql = "INSERT INTO stage (candidature_id, encadreur_university, encadreur_entreprise, date_debut, date_fin, status) VALUES (?,?,?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, s.getCandidatureId());
            stmt.setString(2, s.getEncadreurUniversity());
            stmt.setString(3, s.getEncadreurEntreprise());
            stmt.setDate(4, new java.sql.Date(s.getDateDebut().getTime()));
            stmt.setDate(5, new java.sql.Date(s.getDateFin().getTime()));
            stmt.setString(6, "ENCOURS");
            return stmt.executeUpdate() > 0;
        }
    }

    public Stage findByCandidatureId(Long candidatureId) throws SQLException {
        String sql = "SELECT * FROM stage WHERE candidature_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, candidatureId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapStage(rs);
            }
        }
        return null;
    }

    public boolean evaluerStage(Long stageId, BigDecimal noteEntreprise, BigDecimal noteSoutenance) throws SQLException {
        BigDecimal noteFinale = noteEntreprise.add(noteSoutenance).divide(new BigDecimal("2"));
        String sql = "UPDATE stage SET note_entreprise = ?, note_soutenance = ?, note_finale = ?, status = 'TERMINE' WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setBigDecimal(1, noteEntreprise);
            stmt.setBigDecimal(2, noteSoutenance);
            stmt.setBigDecimal(3, noteFinale);
            stmt.setLong(4, stageId);
            return stmt.executeUpdate() > 0;
        }
    }

    private Stage mapStage(ResultSet rs) throws SQLException {
        Stage s = new Stage();
        s.setId(rs.getLong("id"));
        s.setCandidatureId(rs.getLong("candidature_id"));
        s.setEncadreurUniversity(rs.getString("encadreur_university"));
        s.setEncadreurEntreprise(rs.getString("encadreur_entreprise"));
        s.setDateDebut(rs.getDate("date_debut"));
        s.setDateFin(rs.getDate("date_fin"));
        s.setNoteEntreprise(rs.getBigDecimal("note_entreprise"));
        s.setNoteSoutenance(rs.getBigDecimal("note_soutenance"));
        s.setNoteFinale(rs.getBigDecimal("note_finale"));
        s.setStatus(rs.getString("status"));
        return s;
    }
}
