package Patterns.Singleton;

import Model.Enum.RoleType;
import Model.User;
import Patterns.Observer.Observateur;
import Patterns.Observer.Sujet;

import java.util.ArrayList;
import java.util.List;

public class AuthentificationManager implements Sujet {
    private static AuthentificationManager instance;
    private List<User> users;
    private User currentUser;
    private List<Observateur> observateurs;

    private AuthentificationManager() {
        this.users = new ArrayList<>();
        this.observateurs = new ArrayList<>();
        // On a ajouter cet utilisateur admin par defaut
        users.add(new User(1, "admin", "admin123", "admin@company.com", RoleType.ADMIN));
    }

    public static AuthentificationManager getInstance() {
        if (instance == null) {
            instance = new AuthentificationManager();
        }
        return instance;
    }

    public boolean login(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                this.currentUser = user;
                System.out.println("Login successful! Welcome " + user.getUsername());
                return true;
            }
        }
        System.out.println("Login failed. Invalid credentials.");
        return false;
    }

    public void register(String username, String password, String email, RoleType role) {
        // Simple generation d'id (création sequentielle)
        int id = users.size() + 1;
        User newUser = new User(id, username, password, email, role);
        users.add(newUser);
        System.out.println("User registered successfully!");
    }

    public void logout() {
        if (currentUser != null) {
            System.out.println("Goodbye " + currentUser.getUsername());
            this.currentUser = null;
        } else {
            System.out.println("No user currently logged in.");
        }
    }

    public User getCurrentUser() {
        return currentUser;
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
}
