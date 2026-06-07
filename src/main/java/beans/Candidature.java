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

public class Candidature {
    private Long id;
    private Long etudiantId;
    private Long offreId;
    private byte[] cvData;            // contenu binaire du CV
    private byte[] lettreData;        // contenu binaire de la lettre
    private String cvNom;             // nom original du fichier CV
    private String lettreNom;         // nom original du fichier lettre
    private Date dateCandidature;
    private String status;            // SOUMISE, RETENUE, REFUSEE

    public Candidature() {}

    public Candidature(Long id, Long etudiantId, Long offreId, byte[] cvData, byte[] lettreData,
                       String cvNom, String lettreNom, Date dateCandidature, String status) {
        this.id = id;
        this.etudiantId = etudiantId;
        this.offreId = offreId;
        this.cvData = cvData;
        this.lettreData = lettreData;
        this.cvNom = cvNom;
        this.lettreNom = lettreNom;
        this.dateCandidature = dateCandidature;
        this.status = status;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getEtudiantId() { return etudiantId; }
    public void setEtudiantId(Long etudiantId) { this.etudiantId = etudiantId; }

    public Long getOffreId() { return offreId; }
    public void setOffreId(Long offreId) { this.offreId = offreId; }

    public byte[] getCvData() { return cvData; }
    public void setCvData(byte[] cvData) { this.cvData = cvData; }

    public byte[] getLettreData() { return lettreData; }
    public void setLettreData(byte[] lettreData) { this.lettreData = lettreData; }

    public String getCvNom() { return cvNom; }
    public void setCvNom(String cvNom) { this.cvNom = cvNom; }

    public String getLettreNom() { return lettreNom; }
    public void setLettreNom(String lettreNom) { this.lettreNom = lettreNom; }

    public Date getDateCandidature() { return dateCandidature; }
    public void setDateCandidature(Date dateCandidature) { this.dateCandidature = dateCandidature; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}