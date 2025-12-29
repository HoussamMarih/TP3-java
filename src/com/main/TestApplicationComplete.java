package com.main;
import java.util.Map;

public class TestApplicationComplete {
    public static void main(String[] args) {
        GestionGroupes gestion = new GestionGroupes();
        
        Groupe groupeA = new Groupe("Groupe A");
        Etudiant e1 = new Etudiant(101, "Ahmed");
        e1.addNote(15.5);
        e1.addNote(14.0);
        e1.addNote(16.0);
        groupeA.ajouterEtudiant(e1);
        
        Etudiant e2 = new Etudiant(102, "Brahim");
        e2.addNote(12.0);
        e2.addNote(13.5);
        e2.addNote(11.0);
        groupeA.ajouterEtudiant(e2);
        
        Etudiant e3 = new Etudiant(103, "Chamss");
        e3.addNote(17.0);
        e3.addNote(18.5);
        e3.addNote(16.5);
        groupeA.ajouterEtudiant(e3);
        
        Groupe groupeB = new Groupe("Groupe B");
        Etudiant e4 = new Etudiant(201, "Doae");
        e4.addNote(10.5);
        e4.addNote(12.0);
        e4.addNote(11.5);
        groupeB.ajouterEtudiant(e4);
        
        Etudiant e5 = new Etudiant(202, "Iness");
        e5.addNote(16.0);
        e5.addNote(15.5);
        e5.addNote(17.0);
        groupeB.ajouterEtudiant(e5);
        
        Groupe groupeC = new Groupe("Groupe C");
        Etudiant e6 = new Etudiant(301, "Saad");
        e6.addNote(13.0);
        e6.addNote(14.0);
        groupeC.ajouterEtudiant(e6);
        
        Etudiant e7 = new Etudiant(302, "Malak");
        e7.addNote(18.0);
        e7.addNote(19.0);
        groupeC.ajouterEtudiant(e7);
        
        Etudiant e8 = new Etudiant(303, "Oussama");
        e8.addNote(9.0);
        e8.addNote(10.5);
        groupeC.ajouterEtudiant(e8);
        
        Etudiant e9 = new Etudiant(304, "Othmane");
        e9.addNote(14.5);
        e9.addNote(15.0);
        groupeC.ajouterEtudiant(e9);
        
        gestion.ajouterGroupe(groupeA);
        gestion.ajouterGroupe(groupeB);
        gestion.ajouterGroupe(groupeC);
        
        gestion.afficherTousLesGroupes();
        
        gestion.afficherGroupesParTaille();
        
        gestion.calculerMoyenneParGroupe();
        
        gestion.rechercherEtudiantGlobal(202);
        gestion.rechercherEtudiantGlobal(999);
        
        System.out.println("\n Démonstration de la recherche optimisée ");
        Map<Integer, String> index = gestion.creerIndexMatricules();
        gestion.rechercherEtudiantOptimisé(103, index);
        gestion.rechercherEtudiantOptimisé(304, index);
    }
}
