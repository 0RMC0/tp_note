-- =========================
-- Candidats
-- =========================
INSERT INTO Candidat (nom, prenom, matricule) VALUES
('Candidat 1', '1', 'MAT101'),
('Candidat 2', '2', 'MAT102');

-- =========================
-- Correcteurs
-- =========================
INSERT INTO Correcteur (nom) VALUES
('Correcteur 1'),
('Correcteur 2'),
('Correcteur 3');

-- =========================
-- Matières
-- =========================
INSERT INTO Matiere (nom) VALUES
('JAVA'),
('PHP');

-- =========================
-- Résolutions
-- =========================
INSERT INTO Resolution (nom) VALUES
('plus petit'),
('plus grand'),
('moyenne');

-- =========================
-- Opérateurs
-- =========================
INSERT INTO Operateur (nom) VALUES
('<'),
('<='),
('>'),
('>=');

-- =========================
-- Paramètres
-- Plusieurs paramètres par matière
-- =========================

-- JAVA
INSERT INTO Parametres (id_matiere, seuil, id_operateur, id_resolution) VALUES
(1, 5.0, 4, 2),   -- diff < 1  -> moyenne
(1, 9.0, 1, 3);   -- diff <=2 -> plus petit

-- =========================
-- Notes
-- 3 correcteurs par matière
-- =========================

-- Candidat 1
INSERT INTO Note (id_candidat, id_matiere, id_correcteur, note) VALUES
(1,1,1,10),
(1,1,2,16);


-- Candidat 2
INSERT INTO Note (id_candidat, id_matiere, id_correcteur, note) VALUES
(2,1,1,9),
(2,1,2,11),
(2,1,3,10),

(2,2,1,16),
(2,2,2,14),
(2,2,3,15);