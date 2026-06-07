<%-- 
    Document   : register-etudiant
    Created on : 23 mai 2026, 18:14:50
    Author     : ALI
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Inscription Étudiant - StageConnect</title>
    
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
            background: linear-gradient(135deg, var(--primary-color), var(--secondary-color));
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
            color: var(--primary-color);
            text-decoration: none;
        }

        .user-type-btn.active {
            border-color: var(--primary-color);
            background: linear-gradient(135deg, var(--primary-color), var(--secondary-color));
            color: white;
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(37, 99, 235, 0.3);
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
            color: var(--primary-color);
            width: 20px;
        }

        .form-control, .form-select {
            border: 2px solid #e2e8f0;
            border-radius: 10px;
            padding: 0.75rem 1rem;
            transition: all 0.3s ease;
        }

        .form-control:focus, .form-select:focus {
            border-color: var(--primary-color);
            box-shadow: 0 0 0 0.2rem rgba(37, 99, 235, 0.25);
        }

        .btn-register {
            background: linear-gradient(135deg, var(--primary-color), var(--secondary-color));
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
            box-shadow: 0 10px 30px rgba(37, 99, 235, 0.3);
            color: white;
        }

        .login-link {
            text-align: center;
            margin-top: 1.5rem;
            color: #64748b;
        }

        .login-link a {
            color: var(--primary-color);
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
            <i class="fas fa-user-graduate"></i>
            <h2>Inscription Étudiant</h2>
            <p>Créez votre compte pour accéder aux offres de stage</p>
        </div>
        
        <div class="register-body">
            <!-- Sélecteur de type d'utilisateur -->
            <div class="user-type-selector">
                <a href="register-etudiant.jsp" class="user-type-btn active">
                    <i class="fas fa-user-graduate"></i>
                    Étudiant
                </a>
                <a href="register-entreprise.jsp" class="user-type-btn">
                    <i class="fas fa-building"></i>
                    Entreprise
                </a>
            </div>
            
            <!-- Formulaire d'inscription étudiant -->
            <form action="RegisterServlet" method="POST" onsubmit="return validateForm()">
                <div class="row">
                    <!-- Matricule -->
                    <div class="col-md-6 mb-3">
                        <label for="matricule" class="form-label required-field">
                            <i class="fas fa-id-card"></i> Matricule
                        </label>
                        <input type="text" class="form-control" id="matricule" name="matricule" 
                               placeholder="Ex: 2024ETU001" required maxlength="20">
                    </div>
                    
                    <!-- Email -->
                    <div class="col-md-6 mb-3">
                        <label for="email" class="form-label required-field">
                            <i class="fas fa-envelope"></i> Email universitaire
                        </label>
                        <input type="email" class="form-control" id="email" name="email" 
                               placeholder="prenom.nom@universite.edu" required>
                    </div>
                </div>
                
                <div class="row">
                    <!-- Nom -->
                    <div class="col-md-6 mb-3">
                        <label for="nom" class="form-label required-field">
                            <i class="fas fa-user"></i> Nom
                        </label>
                        <input type="text" class="form-control" id="nom" name="nom" 
                               placeholder="Votre nom" required>
                    </div>
                    
                    <!-- Prénom -->
                    <div class="col-md-6 mb-3">
                        <label for="prenom" class="form-label required-field">
                            <i class="fas fa-user"></i> Prénom
                        </label>
                        <input type="text" class="form-control" id="prenom" name="prenom" 
                               placeholder="Votre prénom" required>
                        
                    </div>
                </div>
                
                <div class="row">
                    <!-- Téléphone -->
                    <div class="col-md-6 mb-3">
                        <label for="telephone" class="form-label required-field">
                            <i class="fas fa-phone"></i> Téléphone
                        </label>
                        <input type="tel" class="form-control" id="telephone" name="telephone" 
                               placeholder="+33 6 12 34 56 78" required pattern="[0-9+\s]{10,}">
                    </div>
                    
                    <!-- Filière -->
                    <div class="col-md-6 mb-3">
                        <label for="filiere" class="form-label required-field">
                            <i class="fas fa-graduation-cap"></i> Filière
                        </label>
                        <select class="form-select" id="filiere" name="filiere" required>
                            <option value="">Sélectionnez votre filière</option>
                            <option value="Informatique">Informatique</option>
                            <option value="Génie Logiciel">Génie Logiciel</option>
                            <option value="Réseaux et Télécommunications">Réseaux et Télécommunications</option>
                            <option value="Intelligence Artificielle">Intelligence Artificielle</option>
                            <option value="Sécurité Informatique">Sécurité Informatique</option>
                            <option value="Data Science">Data Science</option>
                            <option value="Génie Civil">Génie Civil</option>
                            <option value="Génie Électrique">Génie Électrique</option>
                            <option value="Génie Mécanique">Génie Mécanique</option>
                            <option value="Marketing">Marketing</option>
                            <option value="Finance">Finance</option>
                            <option value="Ressources Humaines">Ressources Humaines</option>
                            <option value="Autre">Autre</option>
                        </select>
                    </div>
                </div>
                
                <div class="row">
                    <!-- Niveau -->
                    <div class="col-md-6 mb-3">
                        <label for="niveau" class="form-label required-field">
                            <i class="fas fa-layer-group"></i> Niveau d'études
                        </label>
                        <select class="form-select" id="niveau" name="niveau" required>
                            <option value="">Sélectionnez votre niveau</option>
                            <option value="L1">Licence 1 (L1)</option>
                            <option value="L2">Licence 2 (L2)</option>
                            <option value="L3">Licence 3 (L3)</option>
                            <option value="M1">Master 1 (M1)</option>
                            <option value="M2">Master 2 (M2)</option>
                            <option value="DUT1">DUT 1ère année</option>
                            <option value="DUT2">DUT 2ème année</option>
                            <option value="Doctorat">Doctorat</option>
                        </select>
                    </div>
                    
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
                </div>
                
                <!-- Confirmation du mot de passe -->
                <div class="mb-3">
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
                
                <!-- Conditions d'utilisation -->
                <div class="mb-3 form-check">
                    <input type="checkbox" class="form-check-input" id="terms" required>
                    <label class="form-check-label" for="terms">
                        J'accepte les <a href="#" style="color: var(--primary-color);">conditions d'utilisation</a> 
                        et la <a href="#" style="color: var(--primary-color);">politique de confidentialité</a>
                    </label>
                </div>
                <input type="hidden" name="userType" value="etudiant">
                <button type="submit" class="btn-register">
                    <i class="fas fa-user-plus"></i> Créer mon compte étudiant
                </button>
            </form>
            
            <div class="login-link">
                Déjà inscrit ? <a href="login.jsp">Connectez-vous ici</a>
            </div>
        </div>
    </div>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    
    <script>
        // Validation du formulaire
        function validateForm() {
            const password = document.getElementById('password').value;
            const confirmPassword = document.getElementById('confirmPassword').value;
            const email = document.getElementById('email').value;
            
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
            
            // Vérification de l'email universitaire
            if (!email.includes('@') || !email.includes('.')) {
                alert('Veuillez entrer une adresse email valide !');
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
