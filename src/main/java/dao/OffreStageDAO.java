/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author ALI
 */


import beans.OffreStage;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OffreStageDAO {

    public boolean save(OffreStage offre) throws SQLException {
        String sql = "INSERT INTO offre_stage (entreprise_id, titre, description, duree_mois, remuneration_fcfa, date_limite, nb_postes, status) VALUES (?,?,?,?,?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, offre.getEntrepriseId());
            stmt.setString(2, offre.getTitre());
            stmt.setString(3, offre.getDescription());
            stmt.setInt(4, offre.getDureeMois());
            stmt.setBigDecimal(5, offre.getRemunerationFcfa());
            stmt.setDate(6, new java.sql.Date(offre.getDateLimite().getTime()));
            stmt.setInt(7, offre.getNbPostes());
            stmt.setString(8, "OUVERTE"); // par défaut
            return stmt.executeUpdate() > 0;
        }
    }

    public List<OffreStage> findAllActives() throws SQLException {
        List<OffreStage> offres = new ArrayList<>();
        String sql = "SELECT * FROM offre_stage WHERE status = 'OUVERTE' ORDER BY id DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                offres.add(mapOffreStage(rs));
            }
        }
        return offres;
    }

    public OffreStage findById(Long id) throws SQLException {
        String sql = "SELECT * FROM offre_stage WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapOffreStage(rs);
            }
        }
        return null;
    }

    public List<OffreStage> findByEntrepriseId(Long entrepriseId) throws SQLException {
        List<OffreStage> offres = new ArrayList<>();
        String sql = "SELECT * FROM offre_stage WHERE entreprise_id = ? ORDER BY id DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, entrepriseId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                offres.add(mapOffreStage(rs));
            }
        }
        return offres;
    }

    public boolean updateStatus(Long offreId, String newStatus) throws SQLException {
        String sql = "UPDATE offre_stage SET status = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, newStatus);
            stmt.setLong(2, offreId);
            return stmt.executeUpdate() > 0;
        }
    }

    private OffreStage mapOffreStage(ResultSet rs) throws SQLException {
        OffreStage o = new OffreStage();
        o.setId(rs.getLong("id"));
        o.setEntrepriseId(rs.getLong("entreprise_id"));
        o.setTitre(rs.getString("titre"));
        o.setDescription(rs.getString("description"));
        o.setDureeMois(rs.getInt("duree_mois"));
        o.setRemunerationFcfa(rs.getBigDecimal("remuneration_fcfa"));
        o.setDateLimite(rs.getDate("date_limite"));
        o.setNbPostes(rs.getInt("nb_postes"));
        o.setStatus(rs.getString("status"));
        return o;
    }
}
