package com.main;

import java.util.LinkedList;
import java.util.HashSet;

public class TestCollections {
    public static void main(String[] args) {
        LinkedList<Etudiant> listeEtudiants = new LinkedList<>();
        
        Etudiant e1 = new Etudiant(101, "Saad");
        e1.addNote(15.5);
        e1.addNote(14.0);
        e1.addNote(16.5);
        listeEtudiants.add(e1);
        
        Etudiant e2 = new Etudiant(102, "Oussama");
        e2.addNote(12.0);
        e2.addNote(13.5);
        e2.addNote(11.0);
        listeEtudiants.add(e2);
        
        Etudiant e3 = new Etudiant(103, "Mohammed");
        e3.addNote(17.0);
        e3.addNote(18.5);
        e3.addNote(16.0);
        listeEtudiants.add(e3);
        
        Etudiant e4 = new Etudiant(104, "Malak");
        e4.addNote(10.5);
        e4.addNote(12.0);
        e4.addNote(11.5);
        listeEtudiants.add(e4);
        
        Etudiant e5 = new Etudiant(101, "Ahmed");
        e5.addNote(14.0);
        listeEtudiants.add(e5);
        
        System.out.println("LinkedList (avec doublon) ");
        System.out.println("Taille : " + listeEtudiants.size());
        for (Etudiant e : listeEtudiants) {
            System.out.println(e);
        }
        
        HashSet<Etudiant> setEtudiants = new HashSet<>(listeEtudiants);
        
        System.out.println("\n HashSet (sans doublon) ");
        System.out.println("Taille : " + setEtudiants.size());
        for (Etudiant e : setEtudiants) {
            System.out.println(e);
        }
        
        System.out.println("\n DIFFÉRENCES OBSERVÉES ");
        System.out.println("1. Taille : LinkedList=" + listeEtudiants.size() + 
                          " vs HashSet=" + setEtudiants.size());
        System.out.println("2. Le HashSet a éliminé le doublon (même matricule)");
        System.out.println("3. L'ordre peut être différent dans le HashSet");
        System.out.println("4. Le HashSet garantit l'unicité grâce à equals() et hashCode()");
    }
}
