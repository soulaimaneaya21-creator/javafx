CREATE DATABASE gym_management1;
USE gym_management1;

-- Table des utilisateurs (Admin)
CREATE TABLE users (
                       id INT PRIMARY KEY AUTO_INCREMENT,
                       email VARCHAR(100) UNIQUE NOT NULL,
                       password VARCHAR(255) NOT NULL,
                       first_login BOOLEAN DEFAULT TRUE,
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table des membres (Member)
CREATE TABLE members (
                         member_id INT PRIMARY KEY AUTO_INCREMENT,
                         name VARCHAR(100) NOT NULL,
                         address VARCHAR(255),
                         phone_number VARCHAR(20),
                         gender VARCHAR(10),
                         status VARCHAR(20) DEFAULT 'ACTIF',
                         created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table des coachs (Coach)
CREATE TABLE coaches (
                         coach_id INT PRIMARY KEY AUTO_INCREMENT,
                         name VARCHAR(100) NOT NULL,
                         address VARCHAR(255),
                         gender VARCHAR(10),
                         phone_number VARCHAR(20),
                         status VARCHAR(20) DEFAULT 'DISPONIBLE',
                         created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table des abonnements (Abonnement)
CREATE TABLE subscriptions (
                               id INT PRIMARY KEY AUTO_INCREMENT,
                               date_debut DATE NOT NULL,
                               date_fin DATE NOT NULL,
                               member_id INT NOT NULL,
                               FOREIGN KEY (member_id) REFERENCES members(member_id) ON DELETE CASCADE
);

-- Table des paiements (Payment)
CREATE TABLE payments (
                          payment_id INT PRIMARY KEY AUTO_INCREMENT,
                          member_id INT NOT NULL,
                          amount DECIMAL(10,2) NOT NULL,
                          duree DATE NOT NULL, -- Durée de l'abonnement (date de fin)
                          due_date DATE NOT NULL, -- Date d'échéance du paiement
                          created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                          FOREIGN KEY (member_id) REFERENCES members(member_id) ON DELETE CASCADE
);


INSERT INTO users (email, password, first_login)
VALUES ('admin@gym.com', 'admin123', TRUE);