-- Données d'exemple (profil dev — H2 en mémoire)
-- Exécuté après la création du schéma par Hibernate (defer-datasource-initialization=true)

INSERT INTO realisateur (nom) VALUES ('Christopher Nolan');
INSERT INTO realisateur (nom) VALUES ('Denis Villeneuve');

INSERT INTO film (titre, annee, duree_minutes, realisateur_id)
SELECT 'Inception', 2010, 148, id FROM realisateur WHERE nom = 'Christopher Nolan';

INSERT INTO film (titre, annee, duree_minutes, realisateur_id)
SELECT 'Interstellar', 2014, 169, id FROM realisateur WHERE nom = 'Christopher Nolan';

INSERT INTO film (titre, annee, duree_minutes, realisateur_id)
SELECT 'Dune', 2021, 155, id FROM realisateur WHERE nom = 'Denis Villeneuve';
