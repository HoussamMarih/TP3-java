package com.main;

import java.util.*;

public class GestionGroupes {
    private TreeMap<String, Groupe> groupes;
    
    public GestionGroupes() {
        this.groupes = new TreeMap<>();
    }
    
    public void ajouterGroupe(Groupe groupe) {
        groupes.put(groupe.getNom(), groupe);
    }
    
    public Groupe rechercherGroupe(String nom) {
        return groupes.get(nom);
    }
    
    public void afficherGroupesParTaille() {
        System.out.println("\n Groupes triés par nombre d'étudiants :");
        
        List<Groupe> listeGroupes = new ArrayList<>(groupes.values());
        
        Collections.sort(listeGroupes, new Comparator<Groupe>() {
            @Override
            public int compare(Groupe g1, Groupe g2) {
                return Integer.compare(g2.nombreEtudiants(), g1.nombreEtudiants());
            }
        });
        
        for (Groupe g : listeGroupes) {
            System.out.println(g.getNom() + " : " + g.nombreEtudiants() + " étudiants");
        }
    }
    
    public void calculerMoyenneParGroupe() {
        System.out.println("\nMoyenne générale par groupe :");
        
        for (Map.Entry<String, Groupe> entry : groupes.entrySet()) {
            Groupe groupe = entry.getValue();
            double sommeMoyennes = 0;
            int nbEtudiants = 0;
            
            for (Etudiant e : groupe.getEtudiants().values()) {
                sommeMoyennes += e.calculerMoyenne();
                nbEtudiants++;
            }
            
            double moyenneGroupe = nbEtudiants > 0 ? sommeMoyennes / nbEtudiants : 0;
            System.out.println(groupe.getNom() + " : " + 
                             String.format("%.2f", moyenneGroupe));
        }
    }
    
    public void rechercherEtudiantGlobal(int matricule) {
        System.out.println("\n Recherche globale du matricule " + matricule + ":");
        boolean trouve = false;
        
        for (Map.Entry<String, Groupe> entry : groupes.entrySet()) {
            Etudiant e = entry.getValue().rechercherEtudiant(matricule);
            if (e != null) {
                System.out.println("Trouvé dans " + entry.getKey() + " : " + e);
                trouve = true;
            }
        }
        
        if (!trouve) {
            System.out.println("Étudiant non trouvé dans aucun groupe");
        }
    }
    
    public Map<Integer, String> creerIndexMatricules() {
        Map<Integer, String> index = new HashMap<>();
        
        for (Map.Entry<String, Groupe> entry : groupes.entrySet()) {
            String nomGroupe = entry.getKey();
            for (Integer matricule : entry.getValue().getEtudiants().keySet()) {
                index.put(matricule, nomGroupe);
            }
        }
        
        return index;
    }
    
    public void rechercherEtudiantOptimisé(int matricule, Map<Integer, String> index) {
        System.out.println("\n Recherche optimisée du matricule " + matricule + " :");
        
        if (index.containsKey(matricule)) {
            String nomGroupe = index.get(matricule);
            Groupe groupe = groupes.get(nomGroupe);
            Etudiant e = groupe.rechercherEtudiant(matricule);
            System.out.println("Trouvé dans " + nomGroupe + " : " + e);
        } else {
            System.out.println("Étudiant non trouvé");
        }
    }
    
    public void afficherTousLesGroupes() {
        System.out.println("\n Liste de tous les groupes:");
        for (Groupe g : groupes.values()) {
            g.afficherEtudiants();
        }
    }
}