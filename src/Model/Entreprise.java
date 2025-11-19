package Model;

import Patterns.Composition.Structure;

import java.util.ArrayList;
import java.util.List;

public class Entreprise implements Structure {
    private String nomEntreprise;
    private List<Structure> departements =  new ArrayList<>();

    public Entreprise(String nomEntreprise){
        this.nomEntreprise = nomEntreprise;
    }
    public String getNomEntreprise() {
        return nomEntreprise;
    }
    public void setNomEntreprise(String nomEntreprise) {
        this.nomEntreprise = nomEntreprise;
    }


    public void ajouter(Structure s) {
        departements.add(s);
    }

    public void supprimer(Structure s) {
        departements.remove(s);
    }


    @Override
    public void afficher() {
        System.out.println("Entreprise : " + nomEntreprise);
        System.out.println("Voici la listes des departements de l'entreprise :\n");
        for (Structure s : departements) {
            s.afficher();
        }
    }
}
