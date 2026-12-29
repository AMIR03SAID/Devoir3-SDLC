package inpt.master.data.ai.modelregistry.dto;

/** Schéma documenté des erreurs (Swagger). */
public record ApiError(String timestamp, int status, String error, String message, Object details) {}
