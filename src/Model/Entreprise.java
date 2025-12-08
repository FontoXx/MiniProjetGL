package Model;

import Patterns.Composition.Structure;

import java.util.ArrayList;
import java.util.List;

public class Entreprise implements Structure {
    private String nomEntreprise;
    private List<Structure> departements = new ArrayList<>();

    public Entreprise(String nomEntreprise) {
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
    public void afficher(int level) {
        StringBuilder tab = new StringBuilder();
        for (int i = 0; i < level; i++)
            tab.append("\t");
        System.out.println(tab.toString() + "Entreprise : " + nomEntreprise);
        System.out.println(tab.toString() + "Voici la listes des departements de l'entreprise :\n");
        for (Structure s : departements) {
            s.afficher(level + 1);
        }
    }
}
