package banque.modele;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class Transaction implements Comparable<Transaction> {
    private String type;
    private double montant;
    private LocalDateTime dateHeure;
    private String commentaire = "";
    
    public Transaction(String type, double montant, LocalDateTime dateHeure, String commentaire) {
        this.type = type;
        this.montant = montant;
        this.dateHeure = dateHeure;
        this.commentaire = commentaire;
    }
    
    public Transaction(String type, double montant, LocalDateTime dateHeure) {
        this.type = type;
        this.montant = montant;
        this.dateHeure = dateHeure;
        this.commentaire = "";
    }

    public String getCommentaire(){
        return commentaire;
    }
    public void setCommentaire(String commentaire){
        this.commentaire = commentaire;
    }
    
    public String getType() {
        return type;
    }
    
    public double getMontant() {
        return montant;
    }
    
    public LocalDateTime getDateHeure() {
        return dateHeure;
    }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
        return type + " de " + montant + " MAD le " + dateHeure.format(formatter)+ " de " + commentaire;
    }
    @Override
    public int compareTo(Transaction o) {
        return this.dateHeure.compareTo(o.dateHeure);
    }
}