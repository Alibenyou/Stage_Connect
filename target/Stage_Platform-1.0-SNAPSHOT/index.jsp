<%-- 
    Document   : index
    Created on : 23 mai 2026, 17:52:16
    Author     : ALI
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>StageConnect - Plateforme de Stages Universitaires</title>
    
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Font Awesome pour les icônes -->
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    <link href="css/styles.css" rel="stylesheet"/>
    
  
</head>
<body>
    <!-- Navigation Bar -->
    <nav class="navbar navbar-expand-lg">
        <div class="container">
            <a class="navbar-brand" href="index.jsp">
                <i class="fas fa-briefcase"></i>
                StageConnect
            </a>
            
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                    <li class="nav-item">
                        <a class="nav-link active" href="index.jsp">
                            <i class="fas fa-home"></i> Accueil
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="offres.jsp">
                            <i class="fas fa-search"></i> Offres
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="entreprises.jsp">
                            <i class="fas fa-building"></i> Entreprises
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="apropos.jsp">
                            <i class="fas fa-info-circle"></i> À propos
                        </a>
                    </li>
                </ul>
                
                <div class="d-flex">
                    <a href="login.jsp" class="btn btn-login me-2">
                        <i class="fas fa-sign-in-alt"></i> Connexion
                    </a>
                    <a href="register-etudiant.jsp" class="btn btn-register">
                        <i class="fas fa-user-plus"></i> Inscription
                    </a>
                </div>
            </div>
        </div>
    </nav>

    <!-- Hero Section -->
    <div class="hero-section">
        <div class="container">
            <div class="row align-items-center">
                <div class="col-lg-7">
                    <div class="hero-content">
                        <h1 class="hero-title">
                            Trouvez le <span>stage</span> de vos rêves
                        </h1>
                        <p class="hero-description">
                            StageConnect est la plateforme qui connecte les étudiants talentueux 
                            avec les meilleures entreprises partenaires de l'université. 
                            Découvrez des opportunités de stage passionnantes et lancez votre carrière professionnelle.
                        </p>
                        
                        <div class="hero-buttons">
                            <a href="offres.jsp" class="btn-primary-custom">
                                <i class="fas fa-search"></i> Explorer les offres
                            </a>
                            <a href="register-etudiant.jsp" class="btn-outline-custom">
                                <i class="fas fa-user-graduate"></i> Je suis étudiant
                            </a>
                            <a href="register-entreprise.jsp" class="btn-outline-custom">
                                <i class="fas fa-building"></i> Je suis une entreprise
                            </a>
                        </div>
                        
                        <!-- Features Grid -->
                        <div class="features-grid">
                            <div class="feature-card">
                                <div class="feature-icon">
                                    <i class="fas fa-bullhorn"></i>
                                </div>
                                <h3 class="feature-title">Publiez des offres</h3>
                                <p class="feature-description">
                                    Les entreprises partenaires publient leurs offres de stage facilement
                                </p>
                            </div>
                            
                            <div class="feature-card">
                                <div class="feature-icon">
                                    <i class="fas fa-heart"></i>
                                </div>
                                <h3 class="feature-title">Interagissez</h3>
                                <p class="feature-description">
                                    Likez, commentez et partagez les offres qui vous intéressent
                                </p>
                            </div>
                            
                            <div class="feature-card">
                                <div class="feature-icon">
                                    <i class="fas fa-bookmark"></i>
                                </div>
                                <h3 class="feature-title">Sauvegardez</h3>
                                <p class="feature-description">
                                    Gardez vos offres favorites pour postuler plus tard
                                </p>
                            </div>
                        </div>
                    </div>
                </div>
                
                <div class="col-lg-5 d-none d-lg-block">
                    <div class="stats-section">
                        <div class="row">
                            <div class="col-6 stat-item">
                                <div class="stat-number">500+</div>
                                <div class="stat-label">Offres de stage</div>
                            </div>
                            <div class="col-6 stat-item">
                                <div class="stat-number">200+</div>
                                <div class="stat-label">Entreprises</div>
                            </div>
                            <div class="col-6 stat-item">
                                <div class="stat-number">5000+</div>
                                <div class="stat-label">Étudiants</div>
                            </div>
                            <div class="col-6 stat-item">
                                <div class="stat-number">85%</div>
                                <div class="stat-label">Taux de réussite</div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
