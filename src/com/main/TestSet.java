package com.main;
import java.util.HashSet;
import java.util.TreeSet;
import java.util.Comparator;

public class TestSet {
 public static void main(String[] args) {
     HashSet<Personne> hashSet = new HashSet<>();
     TreeSet<Personne> treeSet = new TreeSet<>();
     
     Personne p1 = new Personne("Saad", 25);
     Personne p2 = new Personne("Omar", 30);
     Personne p3 = new Personne("Malak", 20);
     Personne p4 = new Personne("Iness", 28);
     Personne p5 = new Personne("Ahmed", 25); 
     
     hashSet.add(p1);
     hashSet.add(p2);
     hashSet.add(p3);
     hashSet.add(p4);
     hashSet.add(p5);
     
     treeSet.add(p1);
     treeSet.add(p2);
     treeSet.add(p3);
     treeSet.add(p4);
     treeSet.add(p5);
     

     System.out.println("Affichage avec HashSet ");
     for (Personne p : hashSet) {
         System.out.println(p);
     }
     System.out.println("Taille du HashSet : " + hashSet.size());
     
     System.out.println("\n Affichage avec TreeSet");
     for (Personne p : treeSet) {
         System.out.println(p);
     }
     System.out.println("Taille du TreeSet : " + treeSet.size());
     
     TreeSet<Personne> treeSetNom = new TreeSet<>(new Comparator<Personne>() {
         @Override
         public int compare(Personne p1, Personne p2) {
             return p2.getNom().compareTo(p1.getNom()); 
         }
     });
     
     treeSetNom.add(p1);
     treeSetNom.add(p2);
     treeSetNom.add(p3);
     treeSetNom.add(p4);
     
     System.out.println("\n=== TreeSet trié par nom décroissant ===");
     for (Personne p : treeSetNom) {
         System.out.println(p);
     }
     
     TreeSet<Personne> treeSetNomLambda = new TreeSet<>(
         (p1Arg, p2Arg) -> p2Arg.getNom().compareTo(p1Arg.getNom())
     );
     treeSetNomLambda.addAll(hashSet);
     
     System.out.println("\n TreeSet avec lambda ");
     treeSetNomLambda.forEach(System.out::println);
 }
}

