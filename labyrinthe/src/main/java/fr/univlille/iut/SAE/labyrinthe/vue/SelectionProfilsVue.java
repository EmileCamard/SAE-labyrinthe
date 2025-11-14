package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.Joueur;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.util.List;

/**
 * Vue permettant à l'utilisateur de sélectionner un profil parmi les joueurs existants.
 * <p>
 * Cette classe affiche la liste des profils disponibles sous forme de boutons,
 * ainsi que des boutons pour créer un nouveau profil ou quitter la sélection.
 * </p>
 */
public class SelectionProfilsVue {
    private Scene scene;
    private AppManager appManager;

    /**
     * Constructeur qui initialise et crée l'interface de sélection des profils.
     *
     * @param appManager le gestionnaire principal de l'application
     */
    public SelectionProfilsVue(AppManager appManager) {
        this.appManager = appManager;
        creerInterface();
    }

    /**
     * Crée l'interface graphique de la vue.
     * Affiche le titre, la liste des profils, et les boutons d'action.
     */
    private void creerInterface() {
        VBox root = new VBox();
        root.setSpacing(15);
        root.setAlignment(Pos.CENTER);
        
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

        // titre
        Label titre = new Label("Vos profils");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        titre.setTextFill(Color.web("#FF1493")); // Rose Patrick

        // liste des profils
        VBox profilsContainer = new VBox();
        profilsContainer.setSpacing(10);
        profilsContainer.setAlignment(Pos.CENTER);

        List<Joueur> joueurs = appManager.getJoueurs();
        for (Joueur joueur : joueurs) {
            Button profilButton = StyleHelper.creerBoutonPrincipal(joueur.getNom(), 200, 40);
            profilButton.setOnAction(e -> {
                appManager.connecterJoueur(joueur);
            });
            profilsContainer.getChildren().add(profilButton);
        }

        // boutons d'action
        Button nouveauProfilButton = StyleHelper.creerBoutonPrincipal("Nouveau Profil", 200, 40);
        Button quitterButton = StyleHelper.creerBoutonPrincipal("Quitter", 200, 40);

        // Actions des boutons
        nouveauProfilButton.setOnAction(e -> appManager.afficherNouveauProfil());
        quitterButton.setOnAction(e -> appManager.afficherMenuPrincipal());

        root.getChildren().addAll(titre, profilsContainer, nouveauProfilButton, quitterButton);

        this.scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());
    }

    /**
     * Retourne la scène principale de cette vue.
     *
     * @return la scène contenant l'interface de sélection des profils
     */
    public Scene getScene() {
        return scene;
    }
}
