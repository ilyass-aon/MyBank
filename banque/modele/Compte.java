package banque.modele;

import java.util.ArrayList;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;


public abstract class Compte {
    private String numero;
    private String titulaire;
    private double solde;
    private ArrayList<Transaction> historiqueTransactions;
    

    public Compte(String numero, String titulaire, double solde) {
        this.numero = numero;
        this.titulaire = titulaire;
        this.solde = solde;
        this.historiqueTransactions = new ArrayList<>();
    }
    
    // Getters
    public String getNumero() {
        return numero;
    }
    
    public String getTitulaire() {
        return titulaire;
    }
    
    public double getSolde() {
        return solde;
    }
    

    public abstract void retirer(double montant);
    
    public double consulterSolde() {
        return solde;
    }
    
    public void deposer(double montant) {
        if (montant > 0) {
            solde += montant;
            System.out.println("Dépôt de " + montant + " MAD effectué.");
            // Ajouter la transaction à l'historique
            historiqueTransactions.add(new Transaction("DEPOT", montant, LocalDateTime.now()));
        } else {
            System.out.println("Le montant du dépôt doit être positif.");
        }
    }
    

    public void afficherDetails() {
        System.out.println("Numéro de compte: " + numero);
        System.out.println("Titulaire: " + titulaire);
        System.out.println("Solde: " + solde + " MAD");
    }
    

    public void setSolde(double solde) {
        this.solde = solde;
    }
    
    public void afficherHistorique() {
        if (historiqueTransactions.isEmpty()) {
            System.out.println("Aucune transaction enregistrée pour ce compte.");
            return;
        }
        Collections.sort(historiqueTransactions, new Comparator<Transaction>() {
            @Override
            public int compare(Transaction t1, Transaction t2) {
                return t1.getDateHeure().compareTo(t2.getDateHeure());
            }
        });
        System.out.println("=== HISTORIQUE DES TRANSACTIONS ===");
        for (Transaction transaction : historiqueTransactions) {
            System.out.println(transaction);
        }
        System.out.println("==================================");
    }
    
    protected void ajouterTransaction(String type, double montant) {
        historiqueTransactions.add(new Transaction(type, montant, LocalDateTime.now()));
    }
}