package es.gossan.alea.felix.rest.request;

import java.io.Serializable;

import es.gossan.alea.felix.rest.dto.ErrorDTO;

public abstract class RequestFelixDTO implements Serializable {

    /**
     * serial uid
     */
    private static final long serialVersionUID = -6740112255478710421L;
    private String token;
    private String urlBase;
    private ErrorDTO error = null;

    public RequestFelixDTO() {
    }

    public RequestFelixDTO(String token, String urlBase) {
        this.token = token;
        this.urlBase = urlBase;
    }

    /**
     * @return the token
     */
    public String getToken() {
        return token;
    }

    /**
     * @param token
     *            the token to set
     */
    public void setToken(String token) {
        this.token = token;
    }

    /**
     * @return the urlBase
     */
    public String getUrlBase() {
        return urlBase;
    }

    /**
     * @param urlBase
     *            the urlBase to set
     */
    public void setUrlBase(String urlBase) {
        this.urlBase = urlBase;
    }

    /**
     * @return the error
     */
    public ErrorDTO getError() {
        return error;
    }

    /**
     * @param error
     *            the error to set
     */
    public void setError(ErrorDTO error) {
        this.error = error;
    }

}
