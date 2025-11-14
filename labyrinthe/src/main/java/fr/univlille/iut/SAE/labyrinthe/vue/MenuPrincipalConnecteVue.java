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
 * Vue du menu principal lorsqu'un joueur est connecté et qu'un profil est sélectionné.
 * <p>
 * Affiche le nom et le score du joueur, ainsi que les boutons pour accéder au jeu, au profil ou se déconnecter.
 * </p>
 */
public class MenuPrincipalConnecteVue {
    private Scene scene; // scène principale de la vue
    private AppManager appManager; // référence au gestionnaire principal

    /**
     * Constructeur.
     * @param appManager gestionnaire principal
     */
    public MenuPrincipalConnecteVue(AppManager appManager) {
        this.appManager = appManager;
        creerInterface();
    }

    /**
     * Crée l'interface graphique du menu principal connecté.
     */
    private void creerInterface() {
        VBox root = new VBox(); // container vertical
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

        // Titre principal - Style Bob l'Éponge
        Label titre = new Label("Labyrinthe");
        titre.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, 80)); // Police amusante et plus grande
        titre.setTextFill(Color.web("#FFD700")); // Jaune vif de Bob l'Éponge
        titre.setStyle("-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 10, 0, 0, 2);"); // Ombre pour plus de relief

        // Informations du joueur connecté
        Label joueurLabel = new Label("Connecté en tant que : " + appManager.getJoueurActuel().getNom());
        joueurLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        joueurLabel.setTextFill(Color.web("#8B4513")); // Marron

        Label scoreLabel = new Label("Score : " + appManager.getJoueurActuel().getScore());
        scoreLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        scoreLabel.setTextFill(Color.web("#000080")); // Bleu marine

        // Boutons du menu
        Button jouerButton = StyleHelper.creerBoutonPrincipal("Jouer", 200, 50);
        Button profilButton = StyleHelper.creerBoutonPrincipal("Profil", 200, 50);

        // Actions des boutons
        jouerButton.setOnAction(e -> appManager.afficherSelectionMode());

        profilButton.setOnAction(e -> {
            if (appManager.getJoueurActuel() != null) {
                // Affiche le profil détaillé du joueur
                appManager.afficherProfilDetaille(appManager.getJoueurActuel());
            } else {
                // Si pas de joueur sélectionné, affiche la sélection de profils
                appManager.afficherSelectionProfils();
            }
        });

        // Bouton de déconnexion
        Button deconnecterButton = StyleHelper.creerBoutonPrincipal("Se déconnecter", 200, 50);
        deconnecterButton.setOnAction(e -> appManager.afficherMenuPrincipal());

        // Ajouter tous les éléments à la VBox principale
        root.getChildren().addAll(titre, joueurLabel, scoreLabel, jouerButton, profilButton, deconnecterButton);

        // Créer la scène principale avec les dimensions de la fenêtre
        this.scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());
    }

    public Scene getScene() {
        return scene;
    }
}
