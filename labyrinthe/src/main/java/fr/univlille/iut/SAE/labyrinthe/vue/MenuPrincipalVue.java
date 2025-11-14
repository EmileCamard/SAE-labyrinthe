package fr.univlille.iut.SAE.labyrinthe.vue;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * Vue du menu principal lorsqu'aucun joueur n'est connecté.
 * <p>
 * Affiche le titre du jeu et propose les options : jouer, se connecter / créer un profil, quitter.
 * </p>
 */
public class MenuPrincipalVue {
    private Scene scene; // Scène principale
    private AppManager appManager; // Gestionnaire principal

    /**
     * Constructeur.
     * @param appManager gestionnaire principal
     */
    public MenuPrincipalVue(AppManager appManager) {
        this.appManager = appManager;
        creerInterface();
    }

    /**
     * Crée l'interface graphique.
     */
    private void creerInterface() {
        VBox root = new VBox(); // Container vertical
        root.setSpacing(20); // espacement entre les éléments
        root.setAlignment(Pos.CENTER); // centrer les éléments
        
        // Charger l'image d'arrière-plan
        try {
            Image bgImage = new Image(getClass().getResourceAsStream(ResourcePaths.ARRIERE_PLAN));
            BackgroundSize bgSize = new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, false, true);
            BackgroundImage backgroundImage = new BackgroundImage(bgImage, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, bgSize);
            root.setBackground(new Background(backgroundImage));
        } catch (Exception e) {
            root.setStyle(StyleHelper.getStyleArrierePlanFallback());
            VueLogger.error("Erreur lors du chargement de l'image d'arrière-plan", e);
        }

        // Label affichant le joueur actuel (même si c'est un invité)
        Label connectedAsLabel = new Label("Connecté en tant que : " + appManager.getJoueurActuel().getNom());
        connectedAsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        connectedAsLabel.setTextFill(Color.web("#8B4513")); // Marron

        // Titre principal - Style Bob l'Éponge
        Label titre = new Label("Labyrinthe");
        titre.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, 80)); // Police amusante et plus grande
        titre.setTextFill(Color.web("#FFD700")); // Jaune vif de Bob l'Éponge
        titre.setStyle("-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 10, 0, 0, 2);"); // Ombre pour plus de relief

        // Boutons du menu
        Button jouerButton = StyleHelper.creerBoutonPrincipal("Jouer", 400, 50);
        Button seConnecterButton = StyleHelper.creerBoutonPrincipal("Se connecter / Créer nouveau profil", 400, 50);
        Button quitterButton = StyleHelper.creerBoutonPrincipal("Quitter", 400, 50);

        // Actions des boutons
        jouerButton.setOnAction(e -> appManager.afficherSelectionMode());
        seConnecterButton.setOnAction(e -> appManager.afficherSelectionProfils());
        quitterButton.setOnAction(e -> appManager.quitterApplication());

        // Ajouter tous les éléments au VBox
        root.getChildren().addAll(titre, jouerButton, seConnecterButton, quitterButton, connectedAsLabel);

        // Créer la scène principale avec les dimensions de la fenêtre
        this.scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());
    }

    public Scene getScene() {
        return scene;
    }
}
