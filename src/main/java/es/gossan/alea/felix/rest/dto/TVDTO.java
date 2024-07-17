package es.gossan.alea.felix.rest.dto;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class TVDTO implements Serializable {

    /**
     * serial uid
     */
    private static final long serialVersionUID = -4427072872778666306L;

    private Map<String, Object> additional_info;

    public TVDTO() {
        additional_info = new HashMap<>();
    }

    /**
     * @return the additional_info
     */
    public Map<String, Object> getAdditional_info() {
        return additional_info;
    }

    /**
     * @param additional_info
     *            the additional_info to set
     */
    public void setAdditional_info(Map<String, Object> additional_info) {
        this.additional_info = additional_info;
    }

}
