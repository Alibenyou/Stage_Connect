<%-- 
    Document   : register-entreprise
    Created on : 23 mai 2026, 18:21:02
    Author     : ALI
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Inscription Entreprise - StageConnect</title>
    
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Font Awesome -->
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    
    <style>
        :root {
            --primary-color: #2563eb;
            --secondary-color: #1e40af;
            --success-color: #10b981;
            --warning-color: #f59e0b;
            --danger-color: #ef4444;
        }

        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            padding: 2rem 0;
        }

        .register-container {
            background: white;
            border-radius: 20px;
            box-shadow: 0 20px 60px rgba(0, 0, 0, 0.3);
            overflow: hidden;
            width: 100%;
            max-width: 800px;
            margin: 20px;
        }

        .register-header {
            background: linear-gradient(135deg, #f59e0b, #d97706);
            color: white;
            padding: 2rem;
            text-align: center;
        }

        .register-header h2 {
            font-size: 2rem;
            font-weight: 700;
            margin-bottom: 0.5rem;
        }

        .register-header p {
            opacity: 0.9;
            font-size: 1rem;
        }

        .register-header i {
            font-size: 3rem;
            margin-bottom: 1rem;
        }

        .register-body {
            padding: 2.5rem;
        }

        .user-type-selector {
            display: flex;
            gap: 1rem;
            margin-bottom: 2rem;
            justify-content: center;
        }

        .user-type-btn {
            flex: 1;
            padding: 1rem;
            border: 2px solid #e2e8f0;
            border-radius: 15px;
            text-align: center;
            cursor: pointer;
            transition: all 0.3s ease;
            background: white;
            color: var(--warning-color);
            text-decoration: none;
        }

        .user-type-btn.active {
            border-color: var(--warning-color);
            background: linear-gradient(135deg, var(--warning-color), #d97706);
            color: white;
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(245, 158, 11, 0.3);
        }

        .user-type-btn i {
            font-size: 2rem;
            margin-bottom: 0.5rem;
            display: block;
        }

        .form-label {
            font-weight: 600;
            color: #1e293b;
            margin-bottom: 0.5rem;
        }

        .form-label i {
            color: var(--warning-color);
            width: 20px;
        }

        .form-control, .form-select {
            border: 2px solid #e2e8f0;
            border-radius: 10px;
            padding: 0.75rem 1rem;
            transition: all 0.3s ease;
        }

        .form-control:focus, .form-select:focus {
            border-color: var(--warning-color);
            box-shadow: 0 0 0 0.2rem rgba(245, 158, 11, 0.25);
        }

        .btn-register {
            background: linear-gradient(135deg, var(--warning-color), #d97706);
            color: white;
            border: none;
            padding: 1rem 2rem;
            border-radius: 10px;
            font-size: 1.1rem;
            font-weight: 600;
            width: 100%;
            transition: all 0.3s ease;
            margin-top: 1rem;
        }

        .btn-register:hover {
            transform: translateY(-2px);
            box-shadow: 0 10px 30px rgba(245, 158, 11, 0.3);
            color: white;
        }

        .login-link {
            text-align: center;
            margin-top: 1.5rem;
            color: #64748b;
        }

        .login-link a {
            color: var(--warning-color);
            font-weight: 600;
            text-decoration: none;
        }

        .login-link a:hover {
            text-decoration: underline;
        }

        .password-field {
            position: relative;
        }

        .password-toggle {
            position: absolute;
            right: 10px;
            top: 50%;
            transform: translateY(-50%);
            cursor: pointer;
            color: #64748b;
            background: none;
            border: none;
        }

        .required-field::after {
            content: " *";
            color: var(--danger-color);
        }

        .info-box {
            background: #fef3c7;
            border-left: 4px solid var(--warning-color);
            padding: 1rem;
            border-radius: 5px;
            margin-bottom: 1.5rem;
        }

        .info-box i {
            color: var(--warning-color);
            margin-right: 10px;
        }

        @media (max-width: 768px) {
            .register-body {
                padding: 1.5rem;
            }
            
            .user-type-selector {
                flex-direction: column;
            }
        }
    </style>
</head>
<body>
    <div class="register-container">
        <div class="register-header">
            <i class="fas fa-building"></i>
            <h2>Inscription Entreprise</h2>
            <p>Rejoignez notre réseau et publiez vos offres de stage</p>
        </div>
        
        <div class="register-body">
            <!-- Sélecteur de type d'utilisateur -->
            <div class="user-type-selector">
                <a href="register-etudiant.jsp" class="user-type-btn">
                    <i class="fas fa-user-graduate"></i>
                    Étudiant
                </a>
                <a href="register-entreprise.jsp" class="user-type-btn active">
                    <i class="fas fa-building"></i>
                    Entreprise
                </a>
            </div>
            
            <!-- Message d'information -->
            <div class="info-box">
                <i class="fas fa-info-circle"></i>
                La date de partenariat sera automatiquement générée à la date de création de votre compte.
            </div>
            
            <!-- Formulaire d'inscription entreprise -->
            <form action="RegisterServlet" method="POST" onsubmit="return validateForm()">
                <!-- Raison sociale -->
                <div class="mb-3">
                    <label for="raisonSociale" class="form-label required-field">
                        <i class="fas fa-building"></i> Raison sociale
                    </label>
                    <input type="text" class="form-control" id="raisonSociale" name="raisonSociale" 
                           placeholder="Nom officiel de votre entreprise" required>
                </div>
                
                <div class="row">
                    <!-- Secteur d'activité -->
                    <div class="col-md-6 mb-3">
                        <label for="secteur" class="form-label required-field">
                            <i class="fas fa-industry"></i> Secteur d'activité
                        </label>
                        <select class="form-select" id="secteur" name="secteur" required>
                            <option value="">Sélectionnez un secteur</option>
                            <option value="Informatique et Technologie">Informatique et Technologie</option>
                            <option value="Banque et Finance">Banque et Finance</option>
                            <option value="Santé">Santé</option>
                            <option value="Éducation">Éducation</option>
                            <option value="Industrie">Industrie</option>
                            <option value="Commerce">Commerce</option>
                            <option value="Transport et Logistique">Transport et Logistique</option>
                            <option value="Énergie">Énergie</option>
                            <option value="Agriculture">Agriculture</option>
                            <option value="BTP et Construction">BTP et Construction</option>
                            <option value="Télécommunications">Télécommunications</option>
                            <option value="Conseil">Conseil</option>
                            <option value="Marketing et Communication">Marketing et Communication</option>
                            <option value="Autre">Autre</option>
                        </select>
                    </div>
                    
                    <!-- Ville -->
                    <div class="col-md-6 mb-3">
                        <label for="ville" class="form-label required-field">
                            <i class="fas fa-map-marker-alt"></i> Ville
                        </label>
                        <input type="text" class="form-control" id="ville" name="ville" 
                               placeholder="Ville de l'entreprise" required>
                        
                    </div>
                </div>
                
                <div class="row">
                    <!-- Téléphone -->
                    <div class="col-md-6 mb-3">
                        <label for="telephone" class="form-label required-field">
                            <i class="fas fa-phone"></i> Téléphone
                        </label>
                        <input type="tel" class="form-control" id="telephone" name="telephone" 
                               placeholder="+33 1 23 45 67 89" required pattern="[0-9+\s]{10,}">
                    </div>
                    
                    <!-- Email de contact -->
                    <div class="col-md-6 mb-3">
                        <label for="emailContact" class="form-label required-field">
                            <i class="fas fa-envelope"></i> Email de contact
                        </label>
                        <input type="email" class="form-control" id="emailContact" name="emailContact" 
                               placeholder="contact@entreprise.com" required>
                    </div>
                </div>
                
                <!-- Contact principal (Responsable RH/Maître de stage) -->
                <div class="mb-3">
                    <label for="contactPrincipal" class="form-label required-field">
                        <i class="fas fa-user-tie"></i> Contact principal (Responsable RH/Maître de stage)
                    </label>
                    <input type="text" class="form-control" id="contactPrincipal" name="contactPrincipal" 
                           placeholder="Nom et prénom du responsable" required>
                </div>
                
                <div class="row">
                    <!-- Mot de passe -->
                    <div class="col-md-6 mb-3">
                        <label for="password" class="form-label required-field">
                            <i class="fas fa-lock"></i> Mot de passe
                        </label>
                        <div class="password-field">
                            <input type="password" class="form-control" id="password" name="password" 
                                   placeholder="Minimum 8 caractères" required minlength="8">
                            <button type="button" class="password-toggle" onclick="togglePassword('password')">
                                <i class="fas fa-eye" id="togglePasswordIcon"></i>
                            </button>
                        </div>
                    </div>
                    
                    <!-- Confirmation du mot de passe -->
                    <div class="col-md-6 mb-3">
                        <label for="confirmPassword" class="form-label required-field">
                            <i class="fas fa-lock"></i> Confirmer le mot de passe
                        </label>
                        <div class="password-field">
                            <input type="password" class="form-control" id="confirmPassword" name="confirmPassword" 
                                   placeholder="Répétez votre mot de passe" required minlength="8">
                            <button type="button" class="password-toggle" onclick="togglePassword('confirmPassword')">
                                <i class="fas fa-eye" id="toggleConfirmPasswordIcon"></i>
                            </button>
                        </div>
                        <div id="passwordMatch" class="form-text"></div>
                    </div>
                </div>
                
                <!-- Date de partenariat (cachée, sera générée automatiquement) -->
                <input type="hidden" name="datePartenariat" id="datePartenariat">
                
                <!-- Conditions d'utilisation -->
                <div class="mb-3 form-check">
                    <input type="checkbox" class="form-check-input" id="terms" required>
                    <label class="form-check-label" for="terms">
                        J'accepte les <a href="#" style="color: var(--warning-color);">conditions d'utilisation</a> 
                        et la <a href="#" style="color: var(--warning-color);">politique de confidentialité</a>
                    </label>
                </div>
                <input type="hidden" name="userType" value="entreprise">
                <button type="submit" class="btn-register">
                    <i class="fas fa-handshake"></i> Créer mon compte entreprise
                </button>
            </form>
            
            <div class="login-link">
                Déjà partenaire ? <a href="login.jsp">Connectez-vous ici</a>
            </div>
        </div>
    </div>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    
    <script>
        // Générer automatiquement la date de partenariat
        window.onload = function() {
            const today = new Date();
            const dateString = today.getFullYear() + '-' + 
                             String(today.getMonth() + 1).padStart(2, '0') + '-' + 
                             String(today.getDate()).padStart(2, '0');
            document.getElementById('datePartenariat').value = dateString;
        };
        
        // Validation du formulaire
        function validateForm() {
            const password = document.getElementById('password').value;
            const confirmPassword = document.getElementById('confirmPassword').value;
            const telephone = document.getElementById('telephone').value;
            
            // Vérification des mots de passe
            if (password !== confirmPassword) {
                alert('Les mots de passe ne correspondent pas !');
                return false;
            }
            
            // Vérification de la force du mot de passe
            if (password.length < 8) {
                alert('Le mot de passe doit contenir au moins 8 caractères !');
                return false;
            }
            
            // Vérification du téléphone
            if (telephone.replace(/[\s+]/g, '').length < 10) {
                alert('Veuillez entrer un numéro de téléphone valide !');
                return false;
            }
            
            return true;
        }
        
        // Toggle password visibility
        function togglePassword(inputId) {
            const input = document.getElementById(inputId);
            const icon = document.getElementById('toggle' + inputId.charAt(0).toUpperCase() + inputId.slice(1) + 'Icon');
            
            if (input.type === 'password') {
                input.type = 'text';
                icon.classList.remove('fa-eye');
                icon.classList.add('fa-eye-slash');
            } else {
                input.type = 'password';
                icon.classList.remove('fa-eye-slash');
                icon.classList.add('fa-eye');
            }
        }
        
        // Vérification en temps réel de la correspondance des mots de passe
        document.getElementById('confirmPassword').addEventListener('input', function() {
            const password = document.getElementById('password').value;
            const confirmPassword = this.value;
            const messageDiv = document.getElementById('passwordMatch');
            
            if (password === confirmPassword) {
                messageDiv.innerHTML = '<span style="color: #10b981;">✓ Les mots de passe correspondent</span>';
            } else {
                messageDiv.innerHTML = '<span style="color: #ef4444;">✗ Les mots de passe ne correspondent pas</span>';
            }
        });
    </script>
</body>
</html>
