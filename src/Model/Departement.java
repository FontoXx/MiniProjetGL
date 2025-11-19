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

    public void supprimer(Structure s) {
        sousDepartements.remove(s);
    }


    @Override
    public void afficher() {
        System.out.println("Département : " + getNomDepartement());
        for (Structure s : sousDepartements) {
            s.afficher();
        }
    }
}



