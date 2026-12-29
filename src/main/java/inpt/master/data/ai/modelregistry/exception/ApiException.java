package inpt.master.data.ai.modelregistry.exception;

import org.springframework.http.HttpStatus;

/** Erreur métier : le message est une clé i18n (messages*.properties) résolue dans la langue du client. */
public class ApiException extends RuntimeException {
    private final HttpStatus status;
    private final String code;
    private final transient Object[] args;

    public ApiException(HttpStatus status, String code, String messageKey, Object... args) {
        super(messageKey);
        this.status = status;
        this.code = code;
        this.args = args;
    }

    public HttpStatus getStatus() { return status; }
    public String getCode() { return code; }
    public Object[] getArgs() { return args; }
}
