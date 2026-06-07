/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

/**
 *
 * @author ALI
 */
import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;


public class EmailUtil {

    // Configuration SMTP (à adapter)
    private static final String SMTP_HOST = "smtp.gmail.com";  // exemple Gmail
    private static final String SMTP_PORT = "587";
    private static final String FROM_EMAIL = "votre-email@gmail.com";
    private static final String FROM_PASSWORD = "votre-mot-de-passe-d-application"; // Utiliser un mot de passe d'application pour Gmail

    /**
     * Envoie un email de réinitialisation de mot de passe.
     * @param destinataire adresse email du destinataire
     * @param resetLink lien de réinitialisation
     * @param typeUtilisateur "Étudiant" ou "Entreprise"
     * @return true si l'email a été envoyé avec succès, false sinon
     */
    public static boolean sendResetPasswordEmail(String destinataire, String resetLink, String typeUtilisateur) {
        // Configuration des propriétés SMTP
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", SMTP_HOST);
        props.put("mail.smtp.port", SMTP_PORT);

        // Authentification
        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(FROM_EMAIL, FROM_PASSWORD);
            }
        });

        try {
            // Création du message
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(FROM_EMAIL));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destinataire));
            message.setSubject("StageConnect - Réinitialisation de votre mot de passe");

            // Contenu HTML
            String contenu = "<div style='font-family: Arial, sans-serif; max-width: 600px; margin: auto; padding: 20px; border: 1px solid #ddd; border-radius: 10px;'>"
                    + "<h2 style='color: #2563eb;'>Réinitialisation de mot de passe</h2>"
                    + "<p>Bonjour,</p>"
                    + "<p>Vous avez demandé la réinitialisation de votre mot de passe pour votre compte " + typeUtilisateur + " sur <strong>StageConnect</strong>.</p>"
                    + "<p>Cliquez sur le bouton ci-dessous pour définir un nouveau mot de passe :</p>"
                    + "<div style='text-align: center; margin: 30px 0;'>"
                    + "<a href='" + resetLink + "' style='background-color: #2563eb; color: white; padding: 12px 30px; text-decoration: none; border-radius: 5px; font-weight: bold;'>Réinitialiser mon mot de passe</a>"
                    + "</div>"
                    + "<p><small>Ce lien expirera dans 1 heure.</small></p>"
                    + "<p>Si vous n'avez pas demandé cette réinitialisation, ignorez cet email.</p>"
                    + "<hr style='border: none; border-top: 1px solid #eee;'>"
                    + "<p style='color: #666; font-size: 12px;'>© " + java.time.Year.now().getValue() + " StageConnect - Tous droits réservés.</p>"
                    + "</div>";

            message.setContent(contenu, "text/html; charset=utf-8");

            // Envoi
            Transport.send(message);
            return true;

        } catch (MessagingException e) {
            e.printStackTrace();
            return false;
        }
    }
}