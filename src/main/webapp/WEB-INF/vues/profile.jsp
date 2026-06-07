<%-- 
    Document   : profile
    Created on : 25 mai 2026, 07:15:02
    Author     : ALI
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="beans.Etudiant, beans.Entreprise" %>
<%
    // Vérification de la session (bien que le forward vienne du servlet, sécurité supplémentaire)
    if (session == null || session.getAttribute("user") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    String userType = (String) session.getAttribute("userType");
    boolean isEtudiant = "etudiant".equals(userType);
    Etudiant etudiant = null;
    Entreprise entreprise = null;
    if (isEtudiant) {
        etudiant = (Etudiant) session.getAttribute("user");
    } else {
        entreprise = (Entreprise) session.getAttribute("user");
    }
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Mon Profil - StageConnect</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    <style>
        body { background: #f8fafc; font-family: 'Segoe UI', sans-serif; }
        .container { max-width: 800px; margin-top: 50px; }
        .card { border: none; border-radius: 15px; box-shadow: 0 5px 15px rgba(0,0,0,0.05); }
        .card-header { background: linear-gradient(135deg, #2563eb, #1e40af); color: white; border-radius: 15px 15px 0 0; }
        .form-label { font-weight: 600; }
        .btn-primary { background: #2563eb; border: none; border-radius: 20px; padding: 8px 25px; }
        .btn-primary:hover { background: #1e40af; }
        .alert { border-radius: 10px; }
    </style>
</head>
<body>
    <div class="container">
        <div class="card">
            <div class="card-header">
                <h3><i class="fas fa-user-edit"></i> Mon Profil</h3>
            </div>
            <div class="card-body">
                <!-- Affichage des messages -->
                <% if (request.getAttribute("error") != null) { %>
                    <div class="alert alert-danger"><i class="fas fa-exclamation-circle"></i> <%= request.getAttribute("error") %></div>
                <% } %>
                <% if (request.getAttribute("success") != null) { %>
                    <div class="alert alert-success"><i class="fas fa-check-circle"></i> <%= request.getAttribute("success") %></div>
                <% } %>

                <!-- Formulaire de mise à jour des informations -->
                <h4 class="mb-3">Informations personnelles</h4>
                <form action="${pageContext.request.contextPath}/ProfileServlet" method="post">
                    <input type="hidden" name="action" value="update">

                    <% if (isEtudiant) { %>
                        <div class="mb-3">
                            <label class="form-label">Matricule</label>
                            <input type="text" class="form-control" value="<%= etudiant.getMatricule() %>" readonly>
                        </div>
                        <div class="row">
                            <div class="col-md-6 mb-3">
                                <label class="form-label">Nom</label>
                                <input type="text" class="form-control" value="<%= etudiant.getNom() %>" readonly>
                            </div>
                            <div class="col-md-6 mb-3">
                                <label class="form-label">Prénom</label>
                                <input type="text" class="form-control" value="<%= etudiant.getPrenom() %>" readonly>
                            </div>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Email</label>
                            <input type="email" class="form-control" value="<%= etudiant.getEmail() %>" readonly>
                        </div>
                        <div class="mb-3">
                            <label for="telephone" class="form-label">Téléphone</label>
                            <input type="text" class="form-control" id="telephone" name="telephone" value="<%= etudiant.getTelephone() != null ? etudiant.getTelephone() : "" %>">
                        </div>
                        <div class="mb-3">
                            <label for="filiere" class="form-label">Filière</label>
                            <select class="form-select" id="filiere" name="filiere">
                                <option value="">Sélectionnez</option>
                                <option value="Informatique" <%= "Informatique".equals(etudiant.getFiliere()) ? "selected" : "" %>>Informatique</option>
                                <option value="Génie Logiciel" <%= "Génie Logiciel".equals(etudiant.getFiliere()) ? "selected" : "" %>>Génie Logiciel</option>
                                <option value="Réseaux" <%= "Réseaux".equals(etudiant.getFiliere()) ? "selected" : "" %>>Réseaux</option>
                                <!-- Ajoutez d'autres filières selon vos besoins -->
                            </select>
                        </div>
                        <div class="mb-3">
                            <label for="niveau" class="form-label">Niveau</label>
                            <select class="form-select" id="niveau" name="niveau">
                                <option value="L1" <%= "L1".equals(etudiant.getNiveau()) ? "selected" : "" %>>Licence 1</option>
                                <option value="L2" <%= "L2".equals(etudiant.getNiveau()) ? "selected" : "" %>>Licence 2</option>
                                <option value="L3" <%= "L3".equals(etudiant.getNiveau()) ? "selected" : "" %>>Licence 3</option>
                                <option value="M1" <%= "M1".equals(etudiant.getNiveau()) ? "selected" : "" %>>Master 1</option>
                                <option value="M2" <%= "M2".equals(etudiant.getNiveau()) ? "selected" : "" %>>Master 2</option>
                            </select>
                        </div>
                    <% } else { %>
                        <div class="mb-3">
                            <label class="form-label">Raison sociale</label>
                            <input type="text" class="form-control" value="<%= entreprise.getRaisonSociale() %>" readonly>
                        </div>
                        <div class="row">
                            <div class="col-md-6 mb-3">
                                <label class="form-label">Secteur</label>
                                <input type="text" class="form-control" value="<%= entreprise.getSecteur() != null ? entreprise.getSecteur() : "" %>" readonly>
                            </div>
                            <div class="col-md-6 mb-3">
                                <label class="form-label">Ville</label>
                                <input type="text" class="form-control" id="ville" name="ville" value="<%= entreprise.getVille() != null ? entreprise.getVille() : "" %>">
                            </div>
                        </div>
                        <div class="mb-3">
                            <label for="telephone" class="form-label">Téléphone</label>
                            <input type="text" class="form-control" id="telephone" name="telephone" value="<%= entreprise.getTelephone() != null ? entreprise.getTelephone() : "" %>">
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Email de contact</label>
                            <input type="email" class="form-control" value="<%= entreprise.getEmailContact() %>" readonly>
                        </div>
                        <div class="mb-3">
                            <label for="contactPrincipal" class="form-label">Contact principal (RH/Maître de stage)</label>
                            <input type="text" class="form-control" id="contactPrincipal" name="contactPrincipal" value="<%= entreprise.getContactPrincipal() != null ? entreprise.getContactPrincipal() : "" %>">
                        </div>
                    <% } %>

                    <button type="submit" class="btn btn-primary"><i class="fas fa-save"></i> Enregistrer les modifications</button>
                </form>

                <hr class="my-4">

                <!-- Formulaire de changement de mot de passe -->
                <h4 class="mb-3">Changer le mot de passe</h4>
                <form action="${pageContext.request.contextPath}/ProfileServlet" method="post">
                    <input type="hidden" name="action" value="changePassword">
                    <div class="mb-3">
                        <label for="currentPassword" class="form-label">Mot de passe actuel</label>
                        <input type="password" class="form-control" id="currentPassword" name="currentPassword" required>
                    </div>
                    <div class="mb-3">
                        <label for="newPassword" class="form-label">Nouveau mot de passe</label>
                        <input type="password" class="form-control" id="newPassword" name="newPassword" required minlength="8">
                    </div>
                    <div class="mb-3">
                        <label for="confirmPassword" class="form-label">Confirmer le nouveau mot de passe</label>
                        <input type="password" class="form-control" id="confirmPassword" name="confirmPassword" required minlength="8">
                    </div>
                    <button type="submit" class="btn btn-primary"><i class="fas fa-key"></i> Mettre à jour le mot de passe</button>
                </form>

                <div class="mt-3">
                    <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-outline-secondary">
                    <i class="fas fa-arrow-left"></i> Retour au tableau de bord
</                  a>
                </div>
            </div>
        </div>
    </div>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
