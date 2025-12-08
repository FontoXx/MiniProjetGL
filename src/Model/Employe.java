package Model;

import Patterns.Composition.Structure;

public class Employe implements Structure {
    private String nom;
    private String prenom;
    private String salaire;
    private String date_naiss;
    private String poste;

    public Employe(String nom, String prenom, String salaire, String date_naiss, String poste) {
        this.nom = nom;
        this.prenom = prenom;
        this.salaire = salaire;
        this.date_naiss = date_naiss;
        this.poste = poste;
    }

    public String getDate_naiss() {
        return date_naiss;
    }

    public String getSalaire() {
        return salaire;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setSalaire(String salaire) {
        this.salaire = salaire;
    }

    public void setDate_naiss(String date_naiss) {
        this.date_naiss = date_naiss;
    }

    public void setPoste(String poste) {
        this.poste = poste;
    }

    public String getPoste() {
        return poste;
    }

    @Override
    public void afficher(int level) {
        StringBuilder tab = new StringBuilder();
        for (int i = 0; i < level; i++)
            tab.append("\t");
        System.out.println(tab.toString() + "Employé: " + nom);
    }
}
