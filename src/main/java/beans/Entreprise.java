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

public class Entreprise {
    private Long id;
    private String raisonSociale;
    private String secteur;
    private String ville;
    private String telephone;
    private String emailContact;
    private String contactPrincipal;
    private Date partenaireDepuis;
    private String password;         // nouveau
    private Date dateInscription;    // nouveau
    private String statut;           // nouveau (ACTIF, INACTIF...)

    public Entreprise() {}

    // Getters & Setters complets
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getRaisonSociale() { return raisonSociale; }
    public void setRaisonSociale(String raisonSociale) { this.raisonSociale = raisonSociale; }

    public String getSecteur() { return secteur; }
    public void setSecteur(String secteur) { this.secteur = secteur; }

    public String getVille() { return ville; }
    public void setVille(String ville) { this.ville = ville; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getEmailContact() { return emailContact; }
    public void setEmailContact(String emailContact) { this.emailContact = emailContact; }

    public String getContactPrincipal() { return contactPrincipal; }
    public void setContactPrincipal(String contactPrincipal) { this.contactPrincipal = contactPrincipal; }

    public Date getPartenaireDepuis() { return partenaireDepuis; }
    public void setPartenaireDepuis(Date partenaireDepuis) { this.partenaireDepuis = partenaireDepuis; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Date getDateInscription() { return dateInscription; }
    public void setDateInscription(Date dateInscription) { this.dateInscription = dateInscription; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
}