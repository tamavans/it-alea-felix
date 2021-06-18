package es.gossan.alea.felix.rest.dto;

import java.util.HashMap;
import java.util.Map;

public class IPTVResidentialGateway {

    // object Información adicional
    private Map<String, Object> additional_info;
    // Id de plantilla iptv_residential_gateway
    private int template;

    public IPTVResidentialGateway() {
        additional_info = new HashMap<>();
    }

    public Map<String, Object> getAdditional_info() {
        return additional_info;
    }

    public void setAdditional_info(Map<String, Object> additional_info) {
        this.additional_info = additional_info;
    }

    public int getTemplate() {
        return template;
    }

    public void setTemplate(int template) {
        this.template = template;
    }

}
