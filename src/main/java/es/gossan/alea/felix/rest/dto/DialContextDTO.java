package es.gossan.alea.felix.rest.dto;

import java.io.Serializable;

import jakarta.xml.bind.annotation.XmlRootElement;

/**
 * json: [{ "id": "1", "name": "Normal" },
 * 
 * @author jmsanchezmartagon
 * 
 */
@XmlRootElement
public class DialContextDTO implements Serializable {

    /**
     * serial uid
     */
    private static final long serialVersionUID = 2205579496659389398L;

    private String id;
    private String name;

    public DialContextDTO() {
    }

    /**
     * @return the id
     */
    public String getId() {
        return id;
    }

    /**
     * @param id
     *            the id to set
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * @param name
     *            the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

}
