package com.main;

import java.util.TreeMap;
import java.util.Map;

public class TestCollectionsMap {
    public static void main(String[] args) {
        Etudiant e1 = new Etudiant(105, "Iness");
        e1.addNote(15.5);
        e1.addNote(14.0);
        
        Etudiant e2 = new Etudiant(102, "Oussama");
        e2.addNote(12.0);
        e2.addNote(13.5);
        
        Etudiant e3 = new Etudiant(108, "Saad");
        e3.addNote(17.0);
        e3.addNote(18.5);
        
        Etudiant e4 = new Etudiant(101, "Douae");
        e4.addNote(10.5);
        e4.addNote(12.0);
        
        Etudiant e5 = new Etudiant(110, "Khanssae");
        e5.addNote(16.0);
        e5.addNote(15.5);
        
        System.out.println(" Gestion avec Groupe (HashMap) ");
        Groupe groupe1 = new Groupe("Groupe A");
        groupe1.ajouterEtudiant(e1);
        groupe1.ajouterEtudiant(e2);
        groupe1.ajouterEtudiant(e3);
        groupe1.ajouterEtudiant(e4);
        groupe1.ajouterEtudiant(e5);
        
        groupe1.afficherEtudiants();
        
        System.out.println("\n Recherche étudiant matricule 102 :");
        Etudiant recherche = groupe1.rechercherEtudiant(102);
        if (recherche != null) {
            System.out.println("Trouvé : " + recherche);
        }
        
        System.out.println("\nTreeMap trié par matricule ");
        TreeMap<Integer, Etudiant> etudiantsTriés = new TreeMap<>();
        etudiantsTriés.put(e1.getMatricule(), e1);
        etudiantsTriés.put(e2.getMatricule(), e2);
        etudiantsTriés.put(e3.getMatricule(), e3);
        etudiantsTriés.put(e4.getMatricule(), e4);
        etudiantsTriés.put(e5.getMatricule(), e5);
        
        System.out.println("\n Parcours avec entrySet() :");
        for (Map.Entry<Integer, Etudiant> entry : etudiantsTriés.entrySet()) {
            System.out.println("Matricule " + entry.getKey() + " -> " + entry.getValue());
        }
        
        System.out.println("\nParcours avec keySet() :");
        for (Integer matricule : etudiantsTriés.keySet()) {
            System.out.println("Matricule : " + matricule);
        }
        
        System.out.println("\nParcours avec values() :");
        for (Etudiant e : etudiantsTriés.values()) {
            System.out.println(e);
        }
        
        System.out.println("\n Suppression étudiant matricule 108 ");
        groupe1.supprimerEtudiant(108);
        groupe1.afficherEtudiants();
        
      
    }
}