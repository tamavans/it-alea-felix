package es.gossan.alea.felix.rest.dto;

import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class IPTVDataDTO implements Serializable {

    /**
     * serial uid
     */
    private static final long serialVersionUID = -2046818548663966760L;

    private Collection<String> bouquets;
    private Map<String, Object> additional_info;

    public IPTVDataDTO() {
        additional_info = new HashMap<String, Object>();
    }

    public Collection<String> getBouquets() {
        return bouquets;
    }

    public void setBouquets(Collection<String> bouquets) {
        this.bouquets = bouquets;
    }

    public Map<String, Object> getAdditional_info() {
        return additional_info;
    }

    public void setAdditional_info(Map<String, Object> additional_info) {
        this.additional_info = additional_info;
    }

}
