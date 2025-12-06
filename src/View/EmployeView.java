package View;

import Model.Employe;
import Patterns.Observer.Observateur;
import Patterns.Singleton.EntrepriseManager;

public class EmployeView implements Observateur {

    @Override
    public void miseaJour() {
        System.out.println("La liste des employes a ete mise a jour !");
        afficherEmploye();
    }

    public void afficherEmploye() {
        for (Employe e : EntrepriseManager.getInstance().getEmployes()) {
            System.out.println(e.getNom() + " " + e.getPrenom());
        }
    }
}


