import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class GarageDAO {

    // a) Récupérer le nombre de pièces vendues par marque
    public List<MarqueVentes> getVentesParMarque(Connection conn) throws SQLException {
        String sql = "SELECT mv.marque, SUM(v.quantite) AS nbrePiece " +
                "FROM Vente v " +
                "JOIN Piece_auto pa ON v.id_piece_auto = pa.id " +
                "JOIN Modele_voiture mv ON pa.id_modele_voiture = mv.id " +
                "GROUP BY mv.marque;";

        List<MarqueVentes> resultats = new ArrayList<>();
        try (PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                MarqueVentes mv = new MarqueVentes();
                mv.setMarque(rs.getString("marque"));  // Setter pour associer le résultat
                mv.setNbrePiece(rs.getInt("nbrePiece"));  // Setter pour associer le résultat
                resultats.add(mv);
            }
        }
        return resultats;
    }

    // b) Récupérer le nombre de pièces vendues par modèle en une seule ligne
    public ModelesVentes getVentesParModele(Connection conn) throws SQLException {
        String sql = "SELECT " +
                "SUM(CASE WHEN mv.modele = 'GETZ' THEN v.quantite ELSE 0 END) AS nbrePiece_GETZ, " +
                "SUM(CASE WHEN mv.modele = 'PRIDE' THEN v.quantite ELSE 0 END) AS nbrePiece_PRIDE, " +
                "SUM(CASE WHEN mv.modele = 'LACETTI' THEN v.quantite ELSE 0 END) AS nbrePiece_LACETTI " +
                "FROM Vente v " +
                "JOIN Piece_auto pa ON v.id_piece_auto = pa.id " +
                "JOIN Modele_voiture mv ON pa.id_modele_voiture = mv.id;";

        ModelesVentes resultats = new ModelesVentes();
        try (PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                resultats.setNbrePieceGETZ(rs.getInt("nbrePiece_GETZ"));  // Setter pour associer le résultat
                resultats.setNbrePiecePRIDE(rs.getInt("nbrePiece_PRIDE"));  // Setter pour associer le résultat
                resultats.setNbrePieceLACETTI(rs.getInt("nbrePiece_LACETTI"));  // Setter pour associer le résultat
            }
        }
        return resultats;
    }

    // c) Récupérer le prix total pour KIA
    public double getTotalPrixKIA(Connection conn) throws SQLException {
        String sql = "SELECT SUM(v.quantite * pa.prix) AS total_prix_KIA " +
                "FROM Vente v " +
                "JOIN Piece_auto pa ON v.id_piece_auto = pa.id " +
                "JOIN Modele_voiture mv ON pa.id_modele_voiture = mv.id " +
                "WHERE mv.marque = 'KIA';";

        double total = 0.0;
        try (PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                total = rs.getDouble("total_prix_KIA");  // Pas de setter ici, valeur scalaire directe
            }
        }
        return total;
    }
}