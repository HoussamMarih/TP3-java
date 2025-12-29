package com.main;

import java.util.Objects;

public class Personne implements Comparable<Personne> {
 private String nom; 
 private int age;    

 public Personne(String nom, int age) {
     this.nom = nom;
     this.age = age;
 }

 @Override
 public boolean equals(Object o) {
     if (this == o) return true;
     if (o == null || getClass() != o.getClass()) return false;
     Personne p = (Personne) o;
     return age == p.age && Objects.equals(nom, p.nom);
 }

 @Override
 public int hashCode() {
     return Objects.hash(nom, age);
 }
 public String getNom() {
     return nom;
 }
 
 public int getAge() {
     return age;
 }
 @Override
 public int compareTo(Personne autre) {

     return this.age - autre.age;
 }

 @Override
 public String toString() {
     return nom + " (" + age + " ans)";
 }
}