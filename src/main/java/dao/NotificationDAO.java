/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author ALI
 */

import beans.Notification;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NotificationDAO {

    // Sauvegarder une notification
    public boolean save(Notification n) throws SQLException {
        String sql = "INSERT INTO notification (etudiant_id, message, type, reference_id) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, n.getEtudiantId());
            stmt.setString(2, n.getMessage());
            stmt.setString(3, n.getType());
            if (n.getReferenceId() != null) {
                stmt.setLong(4, n.getReferenceId());
            } else {
                stmt.setNull(4, Types.BIGINT);
            }
            return stmt.executeUpdate() > 0;
        }
    }

    // Récupérer toutes les notifications d'un étudiant (les plus récentes d'abord)
    public List<Notification> findByEtudiantId(Long etudiantId) throws SQLException {
        List<Notification> list = new ArrayList<>();
        String sql = "SELECT * FROM notification WHERE etudiant_id = ? ORDER BY date_creation DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, etudiantId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(mapNotification(rs));
            }
        }
        return list;
    }

    // Compter les notifications non lues
    public int countNonLues(Long etudiantId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM notification WHERE etudiant_id = ? AND lu = FALSE";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, etudiantId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return rs.getInt(1);
        }
        return 0;
    }

    // Marquer une notification comme lue
    public boolean marquerLue(Long notificationId) throws SQLException {
        String sql = "UPDATE notification SET lu = TRUE WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, notificationId);
            return stmt.executeUpdate() > 0;
        }
    }

    // Mapper ResultSet -> Notification
    private Notification mapNotification(ResultSet rs) throws SQLException {
        Notification n = new Notification();
        n.setId(rs.getLong("id"));
        n.setEtudiantId(rs.getLong("etudiant_id"));
        n.setMessage(rs.getString("message"));
        n.setDateCreation(rs.getTimestamp("date_creation"));
        n.setLu(rs.getBoolean("lu"));
        n.setType(rs.getString("type"));
        long ref = rs.getLong("reference_id");
        if (!rs.wasNull()) {
            n.setReferenceId(ref);
        }
        return n;
    }
}
