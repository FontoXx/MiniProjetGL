package Model;

import Patterns.Composition.Structure;

import java.util.ArrayList;
import java.util.List;

public class Departement implements Structure {
    private String NomDepartement;
    private List<Structure> sousDepartements = new ArrayList<>();

    public Departement(String nomDepartement) {
        this.NomDepartement = nomDepartement;
    }

    public String getNomDepartement() {
        return NomDepartement;
    }

    public void setNomDepartement(String nomDepartement) {
        NomDepartement = nomDepartement;
    }

    public void ajouter(Structure s) {
        sousDepartements.add(s);
    }

    public List<Structure> getSousDepartements() {
        return sousDepartements;
    }

    public void supprimer(Structure s) {
        sousDepartements.remove(s);
    }

    @Override
    public void afficher(int level) {
        StringBuilder tab = new StringBuilder();
        for (int i = 0; i < level; i++)
            tab.append("\t");
        System.out.println(tab.toString() + "Département : " + getNomDepartement());
        for (Structure s : sousDepartements) {
            s.afficher(level + 1);
        }
    }
}
