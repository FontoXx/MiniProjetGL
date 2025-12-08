package Patterns.Composition;

public interface Structure {
    void afficher(int level);

    default void afficher() {
        afficher(0);
    }
}
