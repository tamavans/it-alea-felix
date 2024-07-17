package es.gossan.alea.felix.rest.dto;

import java.io.Serializable;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class IPTVTemplateDTO implements Serializable {
    /**
     * serial uid
     */
    private static final long serialVersionUID = 6033128269382565357L;
    private String name;
    private String label;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

}
