package com.main;

import java.util.HashMap;
import java.util.Map;

public class Groupe {
    private String nom;
    private HashMap<Integer, Etudiant> etudiants;
    
    public Groupe(String nom) {
        this.nom = nom;
        this.etudiants = new HashMap<>();
    }
    
    public String getNom() {
        return nom;
    }
    
    public void ajouterEtudiant(Etudiant etudiant) {
        etudiants.put(etudiant.getMatricule(), etudiant);
    }
    
    public Etudiant rechercherEtudiant(int matricule) {
        return etudiants.get(matricule);
    }
    
    public boolean supprimerEtudiant(int matricule) {
        if (etudiants.containsKey(matricule)) {
            etudiants.remove(matricule);
            return true;
        }
        return false;
    }
    
    public void afficherEtudiants() {
        System.out.println("\nGroupe : " + nom);
        for (Map.Entry<Integer, Etudiant> entry : etudiants.entrySet()) {
            System.out.println("  " + entry.getValue());
        }
    }
    
    public int nombreEtudiants() {
        return etudiants.size();
    }
    
    public HashMap<Integer, Etudiant> getEtudiants() {
        return etudiants;
    }
}