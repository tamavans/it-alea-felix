package es.gossan.alea.felix.rest.exception;

public class RESTAleaException extends Exception {

    /**
     * 
     */
    private static final long serialVersionUID = -686471548457175614L;

    public RESTAleaException() {
        super();
    }

    public RESTAleaException(Exception ex) {
        super(ex);
    }

    public RESTAleaException(String message) {
        super(message);
    }

    public RESTAleaException(String message, Exception ex) {
        super(message, ex);
    }

}
