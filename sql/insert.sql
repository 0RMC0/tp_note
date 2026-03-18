-- =========================
-- Candidats
-- =========================
INSERT INTO Candidat (nom, prenom, matricule) VALUES
('Candidat 3', 'Jean', 'MAT101');

-- =========================
-- Correcteurs
-- =========================
INSERT INTO Correcteur (nom) VALUES
('Correcteur 1'),
('Correcteur 2');

-- =========================
-- Matières
-- =========================
INSERT INTO Matiere (nom) VALUES
('PYTHON');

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
(1, 4.0, 3, 1),   -- diff <=2 -> plus petit
(1, 1.0, 3, 3);   -- diff <=4 -> plus petit

-- =========================
-- Notes
-- 3 correcteurs par matière
-- =========================

-- Candidat 1
INSERT INTO Note (id_candidat, id_matiere, id_correcteur, note) VALUES
(1,1,1,14.5),
(1,1,2,13);
