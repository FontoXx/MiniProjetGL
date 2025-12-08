package Patterns.Singleton;

import Model.Departement;
import Model.Employe;
import Patterns.Observer.Observateur;
import Patterns.Observer.Sujet;

import java.util.ArrayList;
import java.util.List;

public class EntrepriseManager implements Sujet {
    private static EntrepriseManager instance;
    private List<Observateur> observateurs = new ArrayList<>();
    private List<Employe> employes = new ArrayList<>();
    private List<Departement> departements = new ArrayList<>();

    private EntrepriseManager() {
    }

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

    public void supprimerDepartement(Departement d) {
        departements.remove(d);
        notifierVue();
    }

    public List<Employe> getEmployes() {
        return employes;
    }

    public List<Departement> getDepartements() {
        return departements;
    }

    public Departement rechercherDepartement(String nom) {
        for (Departement d : departements) {
            if (d.getNomDepartement().equals(nom)) {
                return d;
            }
            Departement found = rechercherDansSousDepartements(d, nom);
            if (found != null) {
                return found;
            }
        }
        return null;
    }

    private Departement rechercherDansSousDepartements(Departement dept, String nom) {
        for (Patterns.Composition.Structure s : dept.getSousDepartements()) {
            if (s instanceof Departement) {
                Departement d = (Departement) s;
                if (d.getNomDepartement().equals(nom)) {
                    return d;
                }
                Departement found = rechercherDansSousDepartements(d, nom);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }
}