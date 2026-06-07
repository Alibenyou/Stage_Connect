/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author ALI
 */


import beans.Entreprise;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import utils.PasswordUtil;

public class EntrepriseDAO {

    public boolean save(Entreprise e) throws SQLException {
        String sql = "INSERT INTO entreprise (raison_sociale, secteur, ville, telephone, email_contact, contact_principal, partenaire_depuis, password, date_inscription, statut) VALUES (?,?,?,?,?,?,?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, e.getRaisonSociale());
            stmt.setString(2, e.getSecteur());
            stmt.setString(3, e.getVille());
            stmt.setString(4, e.getTelephone());
            stmt.setString(5, e.getEmailContact());
            stmt.setString(6, e.getContactPrincipal());
            stmt.setDate(7, new java.sql.Date(e.getPartenaireDepuis().getTime()));
            stmt.setString(8, e.getPassword());
            stmt.setDate(9, new java.sql.Date(e.getDateInscription().getTime()));
            stmt.setString(10, e.getStatut());
            return stmt.executeUpdate() > 0;
        }
    }

    public Entreprise findById(Long id) throws SQLException {
        String sql = "SELECT * FROM entreprise WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapEntreprise(rs);
            }
        }
        return null;
    }

    public Entreprise findByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM entreprise WHERE email_contact = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapEntreprise(rs);
            }
        }
        return null;
    }

    public boolean emailExists(String email) throws SQLException {
        String sql = "SELECT COUNT(*) FROM entreprise WHERE email_contact = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return rs.getInt(1) > 0;
        }
        return false;
    }

    public boolean update(Entreprise e) throws SQLException {
        String sql = "UPDATE entreprise SET telephone=?, ville=?, contact_principal=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, e.getTelephone());
            stmt.setString(2, e.getVille());
            stmt.setString(3, e.getContactPrincipal());
            stmt.setLong(4, e.getId());
            return stmt.executeUpdate() > 0;
        }
    }

    // ⚠️ Méthode à réécrire pour BCrypt (voir plus bas)
    public boolean changePassword(Long entrepriseId, String oldPlainPassword, String newPlainPassword) throws SQLException {
    // 1. Récupérer l'entreprise
    Entreprise entreprise = findById(entrepriseId);
    if (entreprise == null) return false;

    // 2. Vérifier l'ancien mot de passe
    if (!PasswordUtil.checkPassword(oldPlainPassword, entreprise.getPassword())) {
        return false;   // ancien mot de passe incorrect
    }

    // 3. Hasher le nouveau mot de passe
    String newHash = PasswordUtil.hashPassword(newPlainPassword);

    // 4. Mettre à jour
    String sql = "UPDATE entreprise SET password = ? WHERE id = ?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, newHash);
        stmt.setLong(2, entrepriseId);
        return stmt.executeUpdate() > 0;
    }
 }

    public void saveResetToken(String email, String token) throws SQLException {
        String deleteSql = "DELETE FROM password_resets WHERE email = ? AND user_type = 'entreprise'";
        String insertSql = "INSERT INTO password_resets (email, token, user_type, expiry) VALUES (?, ?, 'entreprise', DATE_ADD(NOW(), INTERVAL 1 HOUR))";
        try (Connection conn = DatabaseConnection.getConnection()) {
            try (PreparedStatement stmt = conn.prepareStatement(deleteSql)) {
                stmt.setString(1, email);
                stmt.executeUpdate();
            }
            try (PreparedStatement stmt = conn.prepareStatement(insertSql)) {
                stmt.setString(1, email);
                stmt.setString(2, token);
                stmt.executeUpdate();
            }
        }
    }

    public boolean resetPassword(String token, String newHashedPassword) throws SQLException {
        String selectSql = "SELECT email FROM password_resets WHERE token = ? AND user_type = 'entreprise' AND expiry > NOW()";
        String updateSql = "UPDATE entreprise SET password = ? WHERE email_contact = ?";
        String deleteSql = "DELETE FROM password_resets WHERE token = ?";
        try (Connection conn = DatabaseConnection.getConnection()) {
            String email = null;
            try (PreparedStatement stmt = conn.prepareStatement(selectSql)) {
                stmt.setString(1, token);
                ResultSet rs = stmt.executeQuery();
                if (rs.next()) {
                    email = rs.getString("email");
                }
            }
            if (email == null) return false;

            try (PreparedStatement stmt = conn.prepareStatement(updateSql)) {
                stmt.setString(1, newHashedPassword);
                stmt.setString(2, email);
                stmt.executeUpdate();
            }
            try (PreparedStatement stmt = conn.prepareStatement(deleteSql)) {
                stmt.setString(1, token);
                stmt.executeUpdate();
            }
            return true;
        }
    }

    public boolean updatePassword(Long id, String newHashedPassword) throws SQLException {
    String sql = "UPDATE entreprise SET password = ? WHERE id = ?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, newHashedPassword);
        stmt.setLong(2, id);
        return stmt.executeUpdate() > 0;
    }
    }
    
    private Entreprise mapEntreprise(ResultSet rs) throws SQLException {
        Entreprise e = new Entreprise();
        e.setId(rs.getLong("id"));
        e.setRaisonSociale(rs.getString("raison_sociale"));
        e.setSecteur(rs.getString("secteur"));
        e.setVille(rs.getString("ville"));
        e.setTelephone(rs.getString("telephone"));
        e.setEmailContact(rs.getString("email_contact"));
        e.setContactPrincipal(rs.getString("contact_principal"));
        e.setPartenaireDepuis(rs.getDate("partenaire_depuis"));
        e.setPassword(rs.getString("password"));
        e.setDateInscription(rs.getDate("date_inscription"));
        e.setStatut(rs.getString("statut"));
        return e;
    }
}
