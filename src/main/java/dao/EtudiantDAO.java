/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author ALI
 */

import beans.Etudiant;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;

public class EtudiantDAO {

    public boolean save(Etudiant e) throws SQLException {
        String sql = "INSERT INTO etudiant (matricule, nom, prenom, telephone, email_contact, filiere, niveau, password, date_inscription) VALUES (?,?,?,?,?,?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, e.getMatricule());
            stmt.setString(2, e.getNom());
            stmt.setString(3, e.getPrenom());
            stmt.setString(4, e.getTelephone());
            stmt.setString(5, e.getEmail());
            stmt.setString(6, e.getFiliere());
            stmt.setString(7, e.getNiveau());
            stmt.setString(8, e.getPassword());
            stmt.setDate(9, new java.sql.Date(e.getDateInscription().getTime()));
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean emailExists(String email) throws SQLException {
        String sql = "SELECT COUNT(*) FROM etudiant WHERE email_contact = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return rs.getInt(1) > 0;
        }
        return false;
    }

    public boolean matriculeExists(String matricule) throws SQLException {
        String sql = "SELECT COUNT(*) FROM etudiant WHERE matricule = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, matricule);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return rs.getInt(1) > 0;
        }
        return false;
    }

    
    public Etudiant findByEmail(String email) throws SQLException {
    String sql = "SELECT * FROM etudiant WHERE email_contact = ?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, email);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            return mapEtudiant(rs);
        }
    }
    return null;
    }

    // Mapper un ResultSet vers Etudiant
    private Etudiant mapEtudiant(ResultSet rs) throws SQLException {
        Etudiant e = new Etudiant();
        e.setId(rs.getLong("id"));
        e.setMatricule(rs.getString("matricule"));
        e.setNom(rs.getString("nom"));
        e.setPrenom(rs.getString("prenom"));
        e.setTelephone(rs.getString("telephone"));
        e.setEmail(rs.getString("email_contact"));
        e.setFiliere(rs.getString("filiere"));
        e.setNiveau(rs.getString("niveau"));
        e.setPassword(rs.getString("password"));
        e.setDateInscription(rs.getDate("date_inscription"));
        return e;
    }
    
    public void saveResetToken(String email, String token) throws SQLException {
    // Supprimer anciens tokens pour cet email
    String deleteSql = "DELETE FROM password_resets WHERE email = ? AND user_type = 'etudiant'";
    String insertSql = "INSERT INTO password_resets (email, token, user_type, expiry) VALUES (?, ?, 'etudiant', DATE_ADD(NOW(), INTERVAL 1 HOUR))";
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
    String selectSql = "SELECT email FROM password_resets WHERE token = ? AND user_type = 'etudiant' AND expiry > NOW()";
    String updateSql = "UPDATE etudiant SET password = ? WHERE email_contact = ?";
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
    
    // Trouver un étudiant par son ID
    public Etudiant findById(Long id) throws SQLException {
    String sql = "SELECT * FROM etudiant WHERE id = ?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setLong(1, id);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            return mapEtudiant(rs);
        }
    }
    return null;
}

    // Mettre à jour les informations de l'étudiant (téléphone, filière, niveau)
    public boolean update(Etudiant e) throws SQLException {
    String sql = "UPDATE etudiant SET telephone = ?, filiere = ?, niveau = ? WHERE id = ?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, e.getTelephone());
        stmt.setString(2, e.getFiliere());
        stmt.setString(3, e.getNiveau());
        stmt.setLong(4, e.getId());
        return stmt.executeUpdate() > 0;
    }
}

    // Changer uniquement le mot de passe (pour BCrypt)
    public boolean updatePassword(Long id, String newHashedPassword) throws SQLException {
    String sql = "UPDATE etudiant SET password = ? WHERE id = ?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, newHashedPassword);
        stmt.setLong(2, id);
        return stmt.executeUpdate() > 0;
    }
    }
}
