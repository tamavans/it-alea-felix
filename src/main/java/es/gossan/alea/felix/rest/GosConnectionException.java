package es.gossan.alea.felix.rest;

public class GosConnectionException extends Exception {

    private static final long serialVersionUID = 4912530387448455427L;

    public GosConnectionException(String msg, Throwable th) {
        super(msg, th);
    }

    public GosConnectionException(String msg) {
        super(msg);
    }

}
