 -- a) Le nombre de pièces vendues par marque de voiture
SQLSELECT mv.marque, SUM(v.quantite) AS nbrePiece
FROM Vente v
JOIN Piece_auto pa ON v.id_piece_auto = pa.id
JOIN Modele_voiture mv ON pa.id_modele_voiture = mv.id
GROUP BY mv.marque;

-- b) Le nombre de pièces vendues par modèle, retourné en une seule ligne
SELECT
    SUM(CASE WHEN mv.modele = 'GETZ' THEN v.quantite ELSE 0 END) AS nbrePiece_GETZ,
    SUM(CASE WHEN mv.modele = 'PRIDE' THEN v.quantite ELSE 0 END) AS nbrePiece_PRIDE,
    SUM(CASE WHEN mv.modele = 'LACETTI' THEN v.quantite ELSE 0 END) AS nbrePiece_LACETTI
FROM Vente v
JOIN Piece_auto pa ON v.id_piece_auto = pa.id
JOIN Modele_voiture mv ON pa.id_modele_voiture = mv.id;

 -- c) Le prix total de pièces vendues pour la marque KIA
SQLSELECT SUM(v.quantite * pa.prix) AS total_prix_KIA
FROM Vente v
JOIN Piece_auto pa ON v.id_piece_auto = pa.id
JOIN Modele_voiture mv ON pa.id_modele_voiture = mv.id
WHERE mv.marque = 'KIA';