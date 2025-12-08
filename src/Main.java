import Model.Enum.RoleType;
import Patterns.Singleton.AuthentificationManager;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AuthentificationManager authManager = AuthentificationManager.getInstance();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== SYSTEME DE GESTION ===");

            if (authManager.getCurrentUser() == null) {
                System.out.println("1. Se connecter (Login)");
                System.out.println("2. S'inscrire (Sign Up)");
                System.out.println("3. Quitter");
                System.out.print("Choisissez une option: ");

                String choice = scanner.nextLine();

                switch (choice) {
                    case "1":
                        System.out.println("\n--- LOGIN ---");
                        System.out.print("Nom d'utilisateur: ");
                        String loginUser = scanner.nextLine();
                        System.out.print("Mot de passe: ");
                        String loginPass = scanner.nextLine();
                        if (authManager.login(loginUser, loginPass)) {
                            // User logged in
                        }
                        break;
                    case "2":
                        System.out.println("\n--- SIGN UP ---");
                        System.out.print("Nom d'utilisateur: ");
                        String regUser = scanner.nextLine();
                        System.out.print("Mot de passe: ");
                        String regPass = scanner.nextLine();
                        System.out.print("Email: ");
                        String regEmail = scanner.nextLine();

                        System.out.println("Role (1: EMPLOYE, 2: MANAGER, 3: ADMIN): ");
                        String roleChoice = scanner.nextLine();
                        RoleType role = RoleType.EMPLOYE; // Default
                        if (roleChoice.equals("2"))
                            role = RoleType.MANAGER;
                        if (roleChoice.equals("3"))
                            role = RoleType.ADMIN;

                        authManager.register(regUser, regPass, regEmail, role);
                        break;
                    case "3":
                        running = false;
                        System.out.println("Au revoir!");
                        break;
                    default:
                        System.out.println("Option invalide.");
                }
            } else {
                System.out.println("Bonjour, " + authManager.getCurrentUser().getUsername() + " ("
                        + authManager.getCurrentUser().getRole() + ")");

                // Menu items
                boolean isAdmin = authManager.getCurrentUser().getRole() == RoleType.ADMIN;

                System.out.println("1. Se déconnecter");
                if (isAdmin) {
                    System.out.println("2. Afficher les départements");
                    System.out.println("3. Ajouter un département");
                    System.out.println("4. Ajouter un sous-département");
                    System.out.println("5. Supprimer un département");
                    System.out.println("6. Quitter");
                } else {
                    System.out.println("2. Quitter");
                }

                System.out.print("Choisissez une option: ");
                String choice = scanner.nextLine();

                // Common Actions
                if (choice.equals("1")) {
                    authManager.logout();
                    continue;
                }

                if (isAdmin) {
                    Patterns.Singleton.EntrepriseManager entrepriseManager = Patterns.Singleton.EntrepriseManager
                            .getInstance();
                    switch (choice) {
                        case "2":
                            System.out.println("\n--- DEPARTEMENTS ---");
                            if (entrepriseManager.getDepartements().isEmpty()) {
                                System.out.println("Aucun département.");
                            } else {
                                for (Model.Departement d : entrepriseManager.getDepartements()) {
                                    d.afficher();
                                }
                            }
                            break;
                        case "3":
                            System.out.print("Nom du nouveau département: ");
                            String newDeptName = scanner.nextLine();
                            entrepriseManager.ajouterDepartement(new Model.Departement(newDeptName));
                            System.out.println("Département ajouté.");
                            break;
                        case "4":
                            System.out.print("Nom du département parent: ");
                            String parentName = scanner.nextLine();
                            Model.Departement parent = entrepriseManager.rechercherDepartement(parentName);
                            if (parent != null) {
                                System.out.print("Nom du sous-département: ");
                                String subDeptName = scanner.nextLine();
                                parent.ajouter(new Model.Departement(subDeptName));
                                System.out.println("Sous-département ajouté.");
                            } else {
                                System.out.println("Département parent introuvable.");
                            }
                            break;
                        case "5":
                            System.out.print("Nom du département à supprimer: ");
                            String delDeptName = scanner.nextLine();
                            Model.Departement toRemove = entrepriseManager.rechercherDepartement(delDeptName);

                            if (toRemove != null) {
                                // Since we only have top-level remove in EntrepriseManager, we might verify if
                                // it is top level or sub dept.
                                // For now, let's use the simple delete we had or improve.
                                // The previous code only searched top level. Let's try to remove it from
                                // wherever it is.
                                // But EntrepriseManager only has "departements" list (top level).
                                // Removing a sub-dept requires finding its parent.
                                // This complexity was not explicitly asked for but implicit in "manage
                                // departments".
                                // User asked "ajouter un sous departemtns et afficher".
                                // So simple remove might be acceptable for now or only top level.
                                // Let's keep existing logic for top level remove or use the new search to
                                // finding it, but removing requires parent access.
                                // Given constraints, I'll stick to top level remove support or simple search
                                // found check.
                                // Actually, if I use the new search, I can find it, but can't remove it from
                                // parent easily without parent reference.
                                // So let's fallback to the previous loop for deletion if we want to be safe, OR
                                // just try to remove from top level.
                                // Let's stick to valid top-level remove for now as per previous working state,
                                // checking if it's in the top list.
                                boolean removed = false;
                                for (Model.Departement d : entrepriseManager.getDepartements()) {
                                    if (d.getNomDepartement().equals(delDeptName)) {
                                        entrepriseManager.supprimerDepartement(d);
                                        removed = true;
                                        break;
                                    }
                                }
                                if (removed) {
                                    System.out.println("Département supprimé.");
                                } else {
                                    System.out.println("Département introuvable (ou c'est un sous-département).");
                                }
                            } else {
                                System.out.println("Département introuvable.");
                            }
                            break;
                        case "6":
                            running = false;
                            System.out.println("Au revoir!");
                            break;
                        default:
                            System.out.println("Option invalide.");
                    }
                } else {
                    // Non-Admin Menu
                    if (choice.equals("2")) {
                        running = false;
                        System.out.println("Au revoir!");
                    } else {
                        System.out.println("Option invalide.");
                    }
                }
            }
        }
        scanner.close();
    }
}
