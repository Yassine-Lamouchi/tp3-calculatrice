package tn.fss.calculatrice;

/** Représentation JSON d'un calcul. */
public class Operation {
    private String operation;
    private double operande1;
    private double operande2;
    private double resultat;
    public Operation() { }
    public Operation(String operation, double operande1, double operande2, double resultat) {
        this.operation = operation; this.operande1 = operande1;
        this.operande2 = operande2; this.resultat = resultat;
    }
    public String getOperation() { return operation; }
    public double getOperande1() { return operande1; }
    public double getOperande2() { return operande2; }
    public double getResultat() { return resultat; }
}
