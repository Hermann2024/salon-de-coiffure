-- Script d'initialisation de la base de données Salon de Coiffure

-- Création de la base de données
CREATE DATABASE IF NOT EXISTS salon_coiffure;
\c salon_coiffure;

-- Création des tables (sera fait automatiquement par Hibernate)
-- Les tables seront créées lors du premier démarrage de l'application

-- Insertion des données d'exemple après création des tables

-- Salons
INSERT INTO salons (nom, adresse, telephone, email, ville, code_postal) VALUES
('Salon Élégance', '123 Rue de la Paix', '01 23 45 67 89', 'contact@salon-elegance.fr', 'Paris', '75001'),
('Salon Moderne', '456 Avenue des Champs', '01 98 76 54 32', 'contact@salon-moderne.fr', 'Paris', '75008');

-- Coiffeurs
INSERT INTO coiffeurs (nom, prenom, specialite, experience, telephone, email, salon_id) VALUES
('Dupont', 'Marie', 'Coloration', 8, '06 12 34 56 78', 'marie.dupont@salon-elegance.fr', 1),
('Martin', 'Sophie', 'Coupe femme', 12, '06 23 45 67 89', 'sophie.martin@salon-elegance.fr', 1),
('Bernard', 'Pierre', 'Coupe homme', 15, '06 34 56 78 90', 'pierre.bernard@salon-elegance.fr', 1),
('Petit', 'Julie', 'Mèches', 6, '06 45 67 89 01', 'julie.petit@salon-moderne.fr', 2),
('Roux', 'Thomas', 'Lissage', 10, '06 56 78 90 12', 'thomas.roux@salon-moderne.fr', 2),
('Moreau', 'Emma', 'Permanente', 9, '06 67 89 01 23', 'emma.moreau@salon-moderne.fr', 2);

-- Clients d'exemple
INSERT INTO clients (nom, prenom, email, telephone, adresse) VALUES
('Dubois', 'Alice', 'alice.dubois@email.com', '06 78 90 12 34', '789 Boulevard Saint-Germain, 75006 Paris'),
('Leroy', 'Marc', 'marc.leroy@email.com', '06 89 01 23 45', '321 Rue de Rivoli, 75001 Paris'),
('Garcia', 'Isabelle', 'isabelle.garcia@email.com', '06 90 12 34 56', '654 Avenue Montaigne, 75008 Paris');

-- Rendez-vous d'exemple
INSERT INTO rendez_vous (date_heure, service, statut, commentaire, client_id, coiffeur_id, salon_id) VALUES
('2024-01-15 10:00:00', 'Coupe femme', 'CONFIRME', 'Première visite', 1, 2, 1),
('2024-01-16 14:30:00', 'Coloration', 'CONFIRME', 'Coloration brune', 2, 1, 1),
('2024-01-17 11:00:00', 'Coupe homme', 'CONFIRME', 'Coupe classique', 3, 3, 1);

-- Avis d'exemple
INSERT INTO avis (note, commentaire, date_creation, client_id, coiffeur_id, salon_id) VALUES
(5, 'Excellente coiffure, très satisfaite du résultat !', '2024-01-15 12:00:00', 1, 2, 1),
(4, 'Bon service, coiffeur professionnel', '2024-01-16 16:00:00', 2, 1, 1),
(5, 'Parfait, je recommande vivement !', '2024-01-17 13:00:00', 3, 3, 1);

-- Affichage des données insérées
SELECT 'Salons créés :' as info;
SELECT * FROM salons;

SELECT 'Coiffeurs créés :' as info;
SELECT c.*, s.nom as salon_nom FROM coiffeurs c JOIN salons s ON c.salon_id = s.id;

SELECT 'Clients créés :' as info;
SELECT * FROM clients;

SELECT 'Rendez-vous créés :' as info;
SELECT rv.*, c.nom as client_nom, co.prenom as coiffeur_prenom, s.nom as salon_nom 
FROM rendez_vous rv 
JOIN clients c ON rv.client_id = c.id 
JOIN coiffeurs co ON rv.coiffeur_id = co.id 
JOIN salons s ON rv.salon_id = s.id;

SELECT 'Avis créés :' as info;
SELECT a.*, c.nom as client_nom, co.prenom as coiffeur_prenom, s.nom as salon_nom 
FROM avis a 
JOIN clients c ON a.client_id = c.id 
JOIN coiffeurs co ON a.coiffeur_id = co.id 
JOIN salons s ON a.salon_id = s.id;
