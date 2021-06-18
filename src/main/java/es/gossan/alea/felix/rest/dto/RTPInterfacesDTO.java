package es.gossan.alea.felix.rest.dto;

import java.io.Serializable;

public class RTPInterfacesDTO implements Serializable {
    /**
     * 
     */
    private static final long serialVersionUID = 8199237920960098541L;
    private boolean default_value;
    private String value;
    private String label;

    public boolean isDefault_value() {
        return default_value;
    }

    public void setDefault_value(boolean default_value) {
        this.default_value = default_value;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

}
