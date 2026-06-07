/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package beans;

/**
 *
 * @author ALI
 */

import java.util.Date;

public class Notification {
    private Long id;
    private Long etudiantId;
    private String message;
    private Date dateCreation;
    private boolean lu;
    private String type;        // ex: "CANDIDATURE_ACCEPTEE", "CANDIDATURE_REFUSEE"
    private Long referenceId;   // id de la candidature concernée (ou autre)

    public Notification() {}

    public Notification(Long id, Long etudiantId, String message, Date dateCreation, boolean lu, String type, Long referenceId) {
        this.id = id;
        this.etudiantId = etudiantId;
        this.message = message;
        this.dateCreation = dateCreation;
        this.lu = lu;
        this.type = type;
        this.referenceId = referenceId;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getEtudiantId() { return etudiantId; }
    public void setEtudiantId(Long etudiantId) { this.etudiantId = etudiantId; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Date getDateCreation() { return dateCreation; }
    public void setDateCreation(Date dateCreation) { this.dateCreation = dateCreation; }

    public boolean isLu() { return lu; }
    public void setLu(boolean lu) { this.lu = lu; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Long getReferenceId() { return referenceId; }
    public void setReferenceId(Long referenceId) { this.referenceId = referenceId; }
}
