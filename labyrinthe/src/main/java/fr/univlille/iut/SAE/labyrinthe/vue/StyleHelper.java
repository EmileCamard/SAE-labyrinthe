package fr.univlille.iut.SAE.labyrinthe.vue;

import javafx.scene.control.Button;

/**
 * Classe utilitaire pour créer des boutons stylisés de manière cohérente.
 * Centralise les styles Bob l'Éponge utilisés dans toute l'application.
 */
public class StyleHelper {

    // Couleurs du thème Bob l'Éponge
    private static final String COULEUR_JAUNE = "#FFD700";
    private static final String COULEUR_ORANGE = "#FFA500";
    private static final String COULEUR_ORANGE_FONCE = "#FF8C00";
    private static final String COULEUR_MARRON = "#8B4513";
    private static final String COULEUR_BLEU_CLAIR = "#87CEEB";
    private static final String COULEUR_BLEU_ACIER = "#4682B4";
    private static final String COULEUR_BLEU_MARINE = "#000080";

    /**
     * Crée un bouton principal stylisé Bob l'Éponge (jaune avec bordure orange).
     *
     * @param texte le texte du bouton
     * @param largeur la largeur du bouton
     * @param hauteur la hauteur du bouton
     * @return le bouton stylisé
     */
    public static Button creerBoutonPrincipal(String texte, double largeur, double hauteur) {
        Button bouton = new Button(texte);
        bouton.setPrefSize(largeur, hauteur);
        appliquerStylePrincipal(bouton);
        ajouterEffetSurvol(bouton);
        return bouton;
    }

    /**
     * Crée un bouton de contrôle circulaire pour les déplacements.
     *
     * @param texte le texte du bouton (^, v, <, >)
     * @param largeur la largeur du bouton
     * @param hauteur la hauteur du bouton
     * @return le bouton stylisé
     */
    public static Button creerBoutonControle(String texte, double largeur, double hauteur) {
        Button bouton = new Button(texte);
        bouton.setPrefSize(largeur, hauteur);
        appliquerStyleControle(bouton);
        ajouterEffetSurvolControle(bouton);
        return bouton;
    }

    /**
     * Crée un bouton secondaire (style bleu ciel).
     *
     * @param texte le texte du bouton
     * @param largeur la largeur du bouton
     * @param hauteur la hauteur du bouton
     * @return le bouton stylisé
     */
    public static Button creerBoutonSecondaire(String texte, double largeur, double hauteur) {
        Button bouton = new Button(texte);
        bouton.setPrefSize(largeur, hauteur);
        appliquerStyleSecondaire(bouton);
        ajouterEffetSurvolSecondaire(bouton);
        return bouton;
    }

    /**
     * Applique le style principal (jaune) au bouton.
     */
    private static void appliquerStylePrincipal(Button bouton) {
        bouton.setStyle(
            "-fx-background-color: " + COULEUR_JAUNE + "; " +
            "-fx-text-fill: " + COULEUR_MARRON + "; " +
            "-fx-font-size: 16px; " +
            "-fx-font-weight: bold; " +
            "-fx-border-radius: 10px; " +
            "-fx-background-radius: 10px; " +
            "-fx-border-color: " + COULEUR_ORANGE + "; " +
            "-fx-border-width: 2px;"
        );
    }

    /**
     * Applique le style de contrôle (boutons circulaires) au bouton.
     */
    private static void appliquerStyleControle(Button bouton) {
        bouton.setStyle(
            "-fx-background-color: " + COULEUR_JAUNE + "; " +
            "-fx-text-fill: " + COULEUR_MARRON + "; " +
            "-fx-font-size: 16px; " +
            "-fx-font-weight: bold; " +
            "-fx-border-radius: 20px; " +
            "-fx-background-radius: 20px; " +
            "-fx-border-color: " + COULEUR_ORANGE + "; " +
            "-fx-border-width: 2px;"
        );
    }

    /**
     * Applique le style secondaire (bleu) au bouton.
     */
    private static void appliquerStyleSecondaire(Button bouton) {
        bouton.setStyle(
            "-fx-background-color: " + COULEUR_BLEU_CLAIR + "; " +
            "-fx-text-fill: " + COULEUR_BLEU_MARINE + "; " +
            "-fx-font-size: 16px; " +
            "-fx-font-weight: bold; " +
            "-fx-border-radius: 5px; " +
            "-fx-background-radius: 5px; " +
            "-fx-border-color: " + COULEUR_BLEU_ACIER + "; " +
            "-fx-border-width: 2px;"
        );
    }

    /**
     * Ajoute un effet de survol au bouton principal.
     */
    private static void ajouterEffetSurvol(Button bouton) {
        bouton.setOnMouseEntered(e ->
            bouton.setStyle(
                "-fx-background-color: " + COULEUR_ORANGE + "; " +
                "-fx-text-fill: " + COULEUR_MARRON + "; " +
                "-fx-font-size: 16px; " +
                "-fx-font-weight: bold; " +
                "-fx-border-radius: 10px; " +
                "-fx-background-radius: 10px; " +
                "-fx-border-color: " + COULEUR_ORANGE_FONCE + "; " +
                "-fx-border-width: 2px;"
            )
        );

        bouton.setOnMouseExited(e -> appliquerStylePrincipal(bouton));
    }

    /**
     * Ajoute un effet de survol au bouton de contrôle.
     */
    private static void ajouterEffetSurvolControle(Button bouton) {
        bouton.setOnMouseEntered(e ->
            bouton.setStyle(
                "-fx-background-color: " + COULEUR_ORANGE + "; " +
                "-fx-text-fill: " + COULEUR_MARRON + "; " +
                "-fx-font-size: 16px; " +
                "-fx-font-weight: bold; " +
                "-fx-border-radius: 20px; " +
                "-fx-background-radius: 20px; " +
                "-fx-border-color: " + COULEUR_ORANGE_FONCE + "; " +
                "-fx-border-width: 2px;"
            )
        );

        bouton.setOnMouseExited(e -> appliquerStyleControle(bouton));
    }

    /**
     * Ajoute un effet de survol au bouton secondaire.
     */
    private static void ajouterEffetSurvolSecondaire(Button bouton) {
        bouton.setOnMouseEntered(e ->
            bouton.setStyle(
                "-fx-background-color: " + COULEUR_BLEU_ACIER + "; " +
                "-fx-text-fill: white; " +
                "-fx-font-size: 16px; " +
                "-fx-font-weight: bold; " +
                "-fx-border-radius: 5px; " +
                "-fx-background-radius: 5px; " +
                "-fx-border-color: " + COULEUR_BLEU_MARINE + "; " +
                "-fx-border-width: 2px;"
            )
        );

        bouton.setOnMouseExited(e -> appliquerStyleSecondaire(bouton));
    }

    /**
     * Retourne le style CSS pour l'arrière-plan Bob l'Éponge.
     * À utiliser comme fallback si l'image ne charge pas.
     *
     * @return la chaîne de style CSS
     */
    public static String getStyleArrierePlanFallback() {
        return "-fx-background-color: #87CEEB;";
    }
}
