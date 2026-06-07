/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package beans;

/**
 *
 * @author ALI
 */

import java.math.BigDecimal;
import java.util.Date;

public class Stage {
    private Long id;
    private Long candidatureId;
    private String encadreurUniversity;
    private String encadreurEntreprise;
    private Date dateDebut;
    private Date dateFin;
    private BigDecimal noteEntreprise;
    private BigDecimal noteSoutenance;
    private BigDecimal noteFinale;
    private String status;  // ENCOURS, TERMINE, VALIDE

    public Stage() {}

    public Stage(Long id, Long candidatureId, String encadreurUniversity, String encadreurEntreprise,
                 Date dateDebut, Date dateFin, BigDecimal noteEntreprise, BigDecimal noteSoutenance,
                 BigDecimal noteFinale, String status) {
        this.id = id;
        this.candidatureId = candidatureId;
        this.encadreurUniversity = encadreurUniversity;
        this.encadreurEntreprise = encadreurEntreprise;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.noteEntreprise = noteEntreprise;
        this.noteSoutenance = noteSoutenance;
        this.noteFinale = noteFinale;
        this.status = status;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getCandidatureId() { return candidatureId; }
    public void setCandidatureId(Long candidatureId) { this.candidatureId = candidatureId; }

    public String getEncadreurUniversity() { return encadreurUniversity; }
    public void setEncadreurUniversity(String encadreurUniversity) { this.encadreurUniversity = encadreurUniversity; }

    public String getEncadreurEntreprise() { return encadreurEntreprise; }
    public void setEncadreurEntreprise(String encadreurEntreprise) { this.encadreurEntreprise = encadreurEntreprise; }

    public Date getDateDebut() { return dateDebut; }
    public void setDateDebut(Date dateDebut) { this.dateDebut = dateDebut; }

    public Date getDateFin() { return dateFin; }
    public void setDateFin(Date dateFin) { this.dateFin = dateFin; }

    public BigDecimal getNoteEntreprise() { return noteEntreprise; }
    public void setNoteEntreprise(BigDecimal noteEntreprise) { this.noteEntreprise = noteEntreprise; }

    public BigDecimal getNoteSoutenance() { return noteSoutenance; }
    public void setNoteSoutenance(BigDecimal noteSoutenance) { this.noteSoutenance = noteSoutenance; }

    public BigDecimal getNoteFinale() { return noteFinale; }
    public void setNoteFinale(BigDecimal noteFinale) { this.noteFinale = noteFinale; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
