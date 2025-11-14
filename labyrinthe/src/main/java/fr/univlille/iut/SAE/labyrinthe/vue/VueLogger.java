package fr.univlille.iut.SAE.labyrinthe.vue;

import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

/**
 * Classe utilitaire pour gérer le logging dans les vues.
 * Remplace les System.out.println par un système de logging approprié.
 */
public class VueLogger {

    private static final Logger LOGGER = Logger.getLogger("VueLogger");

    static {
        // Configuration du logger
        LOGGER.setLevel(Level.ALL);
        ConsoleHandler handler = new ConsoleHandler();
        handler.setFormatter(new SimpleFormatter());
        handler.setLevel(Level.ALL);
        LOGGER.addHandler(handler);
        LOGGER.setUseParentHandlers(false);
    }

    /**
     * Log un message d'information.
     *
     * @param message le message à logger
     */
    public static void info(String message) {
        LOGGER.info(message);
    }

    /**
     * Log un message d'avertissement.
     *
     * @param message le message à logger
     */
    public static void warning(String message) {
        LOGGER.warning(message);
    }

    /**
     * Log un message d'erreur.
     *
     * @param message le message à logger
     */
    public static void error(String message) {
        LOGGER.severe(message);
    }

    /**
     * Log une exception.
     *
     * @param message le message descriptif
     * @param e l'exception à logger
     */
    public static void error(String message, Exception e) {
        LOGGER.log(Level.SEVERE, message, e);
    }

    /**
     * Log un message de debug.
     *
     * @param message le message à logger
     */
    public static void debug(String message) {
        LOGGER.fine(message);
    }

    /**
     * Constructeur privé pour empêcher l'instanciation.
     */
    private VueLogger() {
        throw new AssertionError("Cette classe ne doit pas être instanciée");
    }
}
