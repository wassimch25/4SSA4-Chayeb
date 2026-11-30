package com.esprit.Dependency.tpDependencyInjection.exception;

/**
 * Levée quand une ressource demandée n'existe pas (traduite en HTTP 404).
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String ressource, Long id) {
        super(ressource + " introuvable avec l'identifiant : " + id);
    }

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
