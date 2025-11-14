package fr.univlille.iut.SAE.labyrinthe.vue;

/**
 * Classe utilitaire centralisant tous les chemins des ressources (images) de l'application.
 * Permet de maintenir et modifier facilement les chemins sans parcourir tout le code.
 */
public class ResourcePaths {

    // Chemins des images de fond
    public static final String ARRIERE_PLAN = "/images/arriere-plan1.jpg";
    public static final String ARRIERE_PLAN_ORIGINAL = "/images/arriere-plan.jpg";

    // Chemins des images du jeu
    public static final String BOB = "/images/bob.png";
    public static final String DEPART = "/images/depart.png";
    public static final String ARRIVEE = "/images/Arrive.jpg";

    /**
     * Constructeur privé pour empêcher l'instanciation de cette classe utilitaire.
     */
    private ResourcePaths() {
        throw new AssertionError("Cette classe ne doit pas être instanciée");
    }
}
