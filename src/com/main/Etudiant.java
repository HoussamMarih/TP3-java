package com.main;

import java.util.ArrayList;
import java.util.Objects;

public class Etudiant {
    private int matricule;
    private String nom;
    private ArrayList<Double> notes;
    
    public Etudiant(int matricule, String nom) {
        this.matricule = matricule;
        this.nom = nom;
        this.notes = new ArrayList<>();
    }
    
    public int getMatricule() {
        return matricule;
    }
    
    public String getNom() {
        return nom;
    }
    
    public ArrayList<Double> getNotes() {
        return notes;
    }
    
    public void addNote(double note) {
        if (note >= 0 && note <= 20) {
            notes.add(note);
        } else {
            System.out.println("Note invalide ! Doit être entre 0 et 20");
        }
    }
    
    public double calculerMoyenne() {
        if (notes.isEmpty()) {
            return 0;
        }
        double somme = 0;
        for (double note : notes) {
            somme += note;
        }
        return somme / notes.size();
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Etudiant etudiant = (Etudiant) o;
        return matricule == etudiant.matricule;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(matricule);
    }
    
    @Override
    public String toString() {
        return "Etudiant{matricule=" + matricule + ", nom='" + nom + 
               "', moyenne=" + String.format("%.2f", calculerMoyenne()) + "}";
    }
}