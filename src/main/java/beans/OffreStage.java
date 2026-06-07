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

public class OffreStage {
    private Long id;
    private Long entrepriseId;      // clé étrangère
    private String titre;
    private String description;
    private int dureeMois;
    private BigDecimal remunerationFcfa;
    private Date dateLimite;
    private int nbPostes;
    private String status;          // OUVERTE, FERMEE, POURVUE

    public OffreStage() {}

    public OffreStage(Long id, Long entrepriseId, String titre, String description, int dureeMois,
                      BigDecimal remunerationFcfa, Date dateLimite, int nbPostes, String status) {
        this.id = id;
        this.entrepriseId = entrepriseId;
        this.titre = titre;
        this.description = description;
        this.dureeMois = dureeMois;
        this.remunerationFcfa = remunerationFcfa;
        this.dateLimite = dateLimite;
        this.nbPostes = nbPostes;
        this.status = status;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getEntrepriseId() { return entrepriseId; }
    public void setEntrepriseId(Long entrepriseId) { this.entrepriseId = entrepriseId; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getDureeMois() { return dureeMois; }
    public void setDureeMois(int dureeMois) { this.dureeMois = dureeMois; }

    public BigDecimal getRemunerationFcfa() { return remunerationFcfa; }
    public void setRemunerationFcfa(BigDecimal remunerationFcfa) { this.remunerationFcfa = remunerationFcfa; }

    public Date getDateLimite() { return dateLimite; }
    public void setDateLimite(Date dateLimite) { this.dateLimite = dateLimite; }

    public int getNbPostes() { return nbPostes; }
    public void setNbPostes(int nbPostes) { this.nbPostes = nbPostes; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
