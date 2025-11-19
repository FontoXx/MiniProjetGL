package View;

import Model.Departement;
import Patterns.Observer.Observateur;
import Patterns.Singleton.EntrepriseManager;

public class DepartementView implements Observateur {

    @Override
    public void miseaJour() {
        System.out.println("La liste des departements a ete mise a jour !");
        afficherDepartement();
    }

    public void afficherDepartement() {
        for (Departement d : EntrepriseManager.getInstance().getDepartements()) {
            System.out.println(d.getNomDepartement());
        }
    }
}
