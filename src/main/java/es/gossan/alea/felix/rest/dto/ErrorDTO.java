package es.gossan.alea.felix.rest.dto;

import java.io.Serializable;

import jakarta.xml.bind.annotation.XmlRootElement;

/**
 * 
 * @author jmsanchezmartagon
 * 
 */
@XmlRootElement
public class ErrorDTO implements Serializable {
    /**
     * serila uid
     */
    private static final long serialVersionUID = 1229337443847646055L;
    private String message;

    public ErrorDTO() {
    }

    /**
     * @return the message
     */
    public String getMessage() {
        return message;
    }

    /**
     * @param message
     *            the message to set
     */
    public void setMessage(String message) {
        this.message = message;
    }

}
