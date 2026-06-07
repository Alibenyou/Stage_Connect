/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author ALI
 */


import beans.Candidature;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class CandidatureDAO {

    public boolean save(Candidature c) throws SQLException {
        String sql = "INSERT INTO candidature (etudiant_id, offre_id, cv_data, lettre_data, cv_nom, lettre_nom, date_candidature, status) VALUES (?,?,?,?,?,?,?, 'SOUMISE')";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, c.getEtudiantId());
            stmt.setLong(2, c.getOffreId());
            
            if (c.getCvData() != null) {
                stmt.setBytes(3, c.getCvData());
            } else {
                stmt.setNull(3, Types.BLOB);
            }
            if (c.getLettreData() != null) {
                stmt.setBytes(4, c.getLettreData());
            } else {
                stmt.setNull(4, Types.BLOB);
            }
            
            stmt.setString(5, c.getCvNom());
            stmt.setString(6, c.getLettreNom());
            stmt.setDate(7, new java.sql.Date(c.getDateCandidature().getTime()));
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean hasAlreadyApplied(Long etudiantId, Long offreId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM candidature WHERE etudiant_id = ? AND offre_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, etudiantId);
            stmt.setLong(2, offreId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return rs.getInt(1) > 0;
        }
        return false;
    }

    public List<Candidature> findByEtudiantId(Long etudiantId) throws SQLException {
        List<Candidature> list = new ArrayList<>();
        String sql = "SELECT * FROM candidature WHERE etudiant_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, etudiantId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(mapCandidature(rs));
            }
        }
        return list;
    }

    public List<Candidature> findByEntrepriseId(Long entrepriseId) throws SQLException {
        List<Candidature> list = new ArrayList<>();
        String sql = "SELECT c.* FROM candidature c JOIN offre_stage o ON c.offre_id = o.id WHERE o.entreprise_id = ? ORDER BY c.date_candidature DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, entrepriseId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(mapCandidature(rs));
            }
        }
        return list;
    }

    public List<Candidature> findByOffreId(Long offreId) throws SQLException {
        List<Candidature> list = new ArrayList<>();
        String sql = "SELECT * FROM candidature WHERE offre_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, offreId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(mapCandidature(rs));
            }
        }
        return list;
    }

    public boolean updateStatus(Long candidatureId, String newStatus) throws SQLException {
        String sql = "UPDATE candidature SET status = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, newStatus);
            stmt.setLong(2, candidatureId);
            return stmt.executeUpdate() > 0;
        }
    }

    // Mapper corrigé pour lire les nouvelles colonnes
    private Candidature mapCandidature(ResultSet rs) throws SQLException {
        Candidature c = new Candidature();
        c.setId(rs.getLong("id"));
        c.setEtudiantId(rs.getLong("etudiant_id"));
        c.setOffreId(rs.getLong("offre_id"));
        // lecture des BLOBs
        c.setCvData(rs.getBytes("cv_data"));
        c.setLettreData(rs.getBytes("lettre_data"));
        // noms des fichiers
        c.setCvNom(rs.getString("cv_nom"));
        c.setLettreNom(rs.getString("lettre_nom"));
        c.setDateCandidature(rs.getDate("date_candidature"));
        c.setStatus(rs.getString("status"));
        return c;
    }
    
    public Candidature findById(Long id) throws SQLException {
    String sql = "SELECT * FROM candidature WHERE id = ?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setLong(1, id);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            return mapCandidature(rs);
        }
    }
    return null;
    }
}
