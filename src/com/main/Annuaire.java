package com.main;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Map;

public class Annuaire {
    private HashMap<String, Contact> contacts;
    
    public Annuaire() {
        contacts = new HashMap<>();
    }
    
    public void ajouterContact(Contact contact) {
        contacts.put(contact.getNom(), contact);
    }
    
    public Contact rechercherContact(String nom) {
        return contacts.get(nom);
    }
    
    public void afficherTousLesContacts() {
        System.out.println("\n Tous les contacts ");
        for (Map.Entry<String, Contact> entry : contacts.entrySet()) {
            System.out.println(entry.getValue());
        }
    }
    
    public void afficherContactsTriés() {
        
        TreeMap<String, Contact> contactsTriés = new TreeMap<>(contacts);
        
        System.out.println("\n Contacts triés par ordre alphabétique ");
        for (Map.Entry<String, Contact> entry : contactsTriés.entrySet()) {
            System.out.println(entry.getValue());
        }
    }
    
    public boolean supprimerContact(String nom) {
        if (contacts.containsKey(nom)) {
            contacts.remove(nom);
            return true;
        }
        return false;
    }
    
    public int nombreContacts() {
        return contacts.size();
    }
    public static void main(String[] args) {
        Annuaire annuaire = new Annuaire();
        
        annuaire.ajouterContact(new Contact("Saad", "0612345678"));
        annuaire.ajouterContact(new Contact("Othmane", "0623456789"));
        annuaire.ajouterContact(new Contact("Hiba", "0634567890"));
        annuaire.ajouterContact(new Contact("Malak", "0645678901"));
        annuaire.ajouterContact(new Contact("Aya", "0656789012"));
        
        annuaire.afficherTousLesContacts();
        
        System.out.println("\n Recherche de Saad ");
        Contact c = annuaire.rechercherContact("Saad");
        if (c != null) {
            System.out.println("Contact trouvé : " + c);
        } else {
            System.out.println("Contact non trouvé");
        }
        
        annuaire.afficherContactsTriés();
        
        System.out.println("\n Suppression de Aya ");
        if (annuaire.supprimerContact("Aya")) {
            System.out.println("Contact supprimé avec succès");
        }
        System.out.println("Nombre de contacts : " + annuaire.nombreContacts());
        
        annuaire.afficherContactsTriés();
    }
}