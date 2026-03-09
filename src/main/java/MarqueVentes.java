// Pour a) : Résultats par marque
public class MarqueVentes {
    private String marque;
    private int nbrePiece;

    public MarqueVentes() {}

    // Getters et setters
    public String getMarque() { return marque; }
    public void setMarque(String marque) { this.marque = marque; }
    public int getNbrePiece() { return nbrePiece; }
    public void setNbrePiece(int nbrePiece) { this.nbrePiece = nbrePiece; }
}

// Pour b) : Résultats pivots par modèle (une seule ligne)
public class ModelesVentes {
    private int nbrePieceGETZ;
    private int nbrePiecePRIDE;
    private int nbrePieceLACETTI;

    public ModelesVentes() {}

    // Getters et setters
    public int getNbrePieceGETZ() { return nbrePieceGETZ; }
    public void setNbrePieceGETZ(int nbrePieceGETZ) { this.nbrePieceGETZ = nbrePieceGETZ; }
    public int getNbrePiecePRIDE() { return nbrePiecePRIDE; }
    public void setNbrePiecePRIDE(int nbrePiecePRIDE) { this.nbrePiecePRIDE = nbrePiecePRIDE; }
    public int getNbrePieceLACETTI() { return nbrePieceLACETTI; }
    public void setNbrePieceLACETTI(int nbrePieceLACETTI) { this.nbrePieceLACETTI = nbrePieceLACETTI; }
}

// Pour c) : Pas besoin de classe spécifique, juste un double pour le total