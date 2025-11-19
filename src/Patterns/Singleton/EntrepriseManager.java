package Patterns.Singleton;

import Model.Departement;
import Model.Employe;
import Patterns.Observer.Observateur;
import Patterns.Observer.Sujet;

import java.util.ArrayList;
import java.util.List;

public class EntrepriseManager implements Sujet {
    private static EntrepriseManager instance;
    private List<Observateur> observateurs =  new ArrayList<>();
    private List<Employe> employes = new ArrayList<>();
    private List<Departement> departements = new ArrayList<>();

    private EntrepriseManager() {}

    public static EntrepriseManager getInstance() {
        if (instance == null) {
            instance = new EntrepriseManager();
        }
        return instance;
    }


    @Override
    public void ajouterObservateur(Observateur o) {
        observateurs.add(o);
    }

    @Override
    public void supprimerObservateur(Observateur o) {
        observateurs.remove(o);
    }

    @Override
    public void notifierVue() {
        for (Observateur o : observateurs) {
            o.miseaJour();
        }
    }

    public void ajouterEmploye(Employe e) {
        employes.add(e);
        notifierVue();
    }

    public void ajouterDepartement(Departement d) {
        departements.add(d);
        notifierVue();
    }

    public List<Employe> getEmployes()  {
        return employes;
    }

    public List<Departement> getDepartements() {
        return departements;
    }
}