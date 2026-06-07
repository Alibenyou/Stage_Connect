<%-- 
    Document   : dashboard-entreprise
    Created on : 23 mai 2026, 21:59:39
    Author     : ALI
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="beans.Entreprise" %>
<%
    if (session == null || session.getAttribute("user") == null || !"entreprise".equals(session.getAttribute("userType"))) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    Entreprise entreprise = (Entreprise) session.getAttribute("user");
    
    // Récupération d'un message flash éventuel (ex: "Offre publiée avec succès")
    String flashSuccess = (String) session.getAttribute("success");
    if (flashSuccess != null) {
        session.removeAttribute("success");
    }
    String flashError = (String) session.getAttribute("error");
    if (flashError != null) {
        session.removeAttribute("error");
    }
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard Entreprise - StageConnect</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    <style>
        :root {
            --primary-color: #2563eb;
            --secondary-color: #1e40af;
            --accent-color: #f59e0b;
        }
        body { background: #f8fafc; font-family: 'Segoe UI', sans-serif; }
        .navbar { background: white; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
        .navbar-brand { font-weight: bold; color: var(--primary-color) !important; font-size: 1.5rem; }
        .sidebar { background: white; min-height: calc(100vh - 56px); box-shadow: 2px 0 10px rgba(0,0,0,0.05); padding-top: 20px; }
        .sidebar .nav-link { color: #1e293b; font-weight: 500; padding: 10px 20px; margin: 5px 0; border-radius: 8px; transition: all 0.2s; }
        .sidebar .nav-link:hover, .sidebar .nav-link.active { background: var(--accent-color); color: white; }
        .main-content { padding: 30px; }
        .card { border: none; border-radius: 15px; box-shadow: 0 5px 15px rgba(0,0,0,0.05); transition: transform 0.2s; }
        .card:hover { transform: translateY(-3px); }
        .welcome-banner { background: linear-gradient(135deg, var(--accent-color), #d97706); color: white; border-radius: 15px; padding: 25px; margin-bottom: 25px; }
        .btn-warning { background: var(--accent-color); border: none; border-radius: 20px; padding: 8px 20px; color: white; }
        .btn-warning:hover { background: #d97706; color: white; }
        .stat-icon { font-size: 2rem; color: var(--accent-color); }
    </style>
</head>
<body>
    <nav class="navbar navbar-expand-lg">
        <div class="container-fluid">
            <a class="navbar-brand" href="${pageContext.request.contextPath}/dashboard">
                <i class="fas fa-building"></i> StageConnect
            </a>
            <div class="d-flex align-items-center">
                <span class="me-3">Société : <strong><%= entreprise.getRaisonSociale() %></strong></span>
                <a href="${pageContext.request.contextPath}/ProfileServlet" class="btn btn-outline-warning me-2"><i class="fas fa-user-edit"></i> Profil</a>
                <a href="${pageContext.request.contextPath}/LogoutServlet" class="btn btn-outline-danger"><i class="fas fa-sign-out-alt"></i> Déconnexion</a>
            </div>
        </div>
    </nav>

    <div class="container-fluid">
        <div class="row">
            <!-- Sidebar -->
            <div class="col-md-2 sidebar d-none d-md-block">
                <ul class="nav flex-column">
                    <li class="nav-item">
                        <a class="nav-link active" href="${pageContext.request.contextPath}/dashboard">
                            <i class="fas fa-tachometer-alt"></i> Tableau de bord
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/OffreServlet?action=publier">
                            <i class="fas fa-plus-circle"></i> Publier une offre
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/OffreServlet?action=mesOffres">
                            <i class="fas fa-list-alt"></i> Mes offres
                        </a>
                    </li>
                    <li class="nav-item">
                        <a href="${pageContext.request.contextPath}/OffreServlet?action=candidaturesRecues" class="nav-link">
                            <i class="fas fa-envelope"></i> Candidatures reçues
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/ProfileServlet">
                            <i class="fas fa-cog"></i> Paramètres
                        </a>
                    </li>
                </ul>
            </div>

            <!-- Main Content -->
            <div class="col-md-10 main-content">
                <% if (flashSuccess != null) { %>
                    <div class="alert alert-success alert-dismissible fade show" role="alert">
                        <i class="fas fa-check-circle"></i> <%= flashSuccess %>
                        <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
                    </div>
                <% } %>
                <% if (flashError != null) { %>
                    <div class="alert alert-danger alert-dismissible fade show" role="alert">
                        <i class="fas fa-exclamation-circle"></i> <%= flashError %>
                        <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
                    </div>
                <% } %>

                <div class="welcome-banner">
                    <h3><i class="fas fa-handshake"></i> Bienvenue, <%= entreprise.getRaisonSociale() %></h3>
                    <p class="mb-0">Partenariat depuis le <%= entreprise.getPartenaireDepuis() %> | Secteur : <%= entreprise.getSecteur() %></p>
                </div>

                <div class="row g-4">
                    <div class="col-md-4">
                        <div class="card p-3">
                            <div class="d-flex justify-content-between align-items-center">
                                <div>
                                    <h5 class="card-title">Offres publiées</h5>
                                    <h2 class="text-warning">5</h2>
                                </div>
                                <div class="stat-icon">
                                    <i class="fas fa-bullhorn"></i>
                                </div>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="card p-3">
                            <div class="d-flex justify-content-between align-items-center">
                                <div>
                                    <h5 class="card-title">Candidatures reçues</h5>
                                    <h2 class="text-primary">18</h2>
                                </div>
                                <div class="stat-icon">
                                    <i class="fas fa-file-alt"></i>
                                </div>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="card p-3">
                            <div class="d-flex justify-content-between align-items-center">
                                <div>
                                    <h5 class="card-title">Stages en cours</h5>
                                    <h2 class="text-success">2</h2>
                                </div>
                                <div class="stat-icon">
                                    <i class="fas fa-user-check"></i>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="mt-4">
                    <a href="${pageContext.request.contextPath}/OffreServlet?action=publier" class="btn btn-warning btn-lg">
                        <i class="fas fa-plus"></i> Publier une nouvelle offre
                    </a>
                </div>

                <!-- Liste des offres récentes (statique pour l'instant) -->
                <h4 class="mt-4"><i class="fas fa-history"></i> Mes dernières offres</h4>
                <div class="card p-3">
                    <ul class="list-group list-group-flush">
                        <li class="list-group-item d-flex justify-content-between align-items-center">
                            Développeur Full Stack
                            <span class="badge bg-success rounded-pill">Active</span>
                        </li>
                        <li class="list-group-item d-flex justify-content-between align-items-center">
                            Assistant Marketing
                            <span class="badge bg-secondary rounded-pill">Fermée</span>
                        </li>
                    </ul>
                    <a href="${pageContext.request.contextPath}/OffreServlet?action=mesOffres" class="btn btn-outline-warning mt-3">
                        Gérer mes offres
                    </a>
                </div>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
