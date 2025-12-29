package com.main;

import java.util.*;

public class TestList {
    public static void main(String[] args) {
        List<Personne> liste = new ArrayList<>();
        liste.add(new Personne("Zineb", 25));
        liste.add(new Personne("Omar", 18));
        liste.add(new Personne("Sami", 30));
        liste.add(new Personne("Yassine", 22));
        liste.add(new Personne("Anas", 20));

        System.out.println("Liste initiale : " + liste);

        Collections.sort(liste);
        System.out.println("Liste triée par âge : " + liste);

        Personne cherche = new Personne("Omar", 18);
        if (liste.contains(cherche)) {
            System.out.println("Omar est bien dans la liste ");
        }

        liste.remove(0); 
        System.out.println("Liste après suppression du plus jeune : " + liste);
    }
}
