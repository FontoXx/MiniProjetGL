import Model.Employe;
import Patterns.Singleton.EntrepriseManager;
import View.EmployeView;

public class Main {
    public static void main(String[] args) {
        // On utilise le patron singleton
        EntrepriseManager manager = EntrepriseManager.getInstance();
        // on cree une vue pour la liste des employes
        EmployeView vue = new EmployeView();

        // on cree un observateur speciale pour la vue
        manager.ajouterObservateur(vue);


        manager.ajouterEmploye(new Employe("Mahdi", "Medjkoun", "150000", "09/08/2005", "President"));
        manager.ajouterEmploye(new Employe("Reda", "Boudouad", "100000", "09/08/2006", "Co-President"));
        vue.afficherEmploye();
    }
}
