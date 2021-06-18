package es.gossan.alea.felix.rest.dto;

import java.io.Serializable;
import java.util.List;

public class NivisingDTO implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = -5165330694804116334L;
    private List<KeyValueDTO> dial_contexts;
    private List<String> sip_domains;
    private List<RTPInterfacesDTO> rtp_interfaces;

    public List<KeyValueDTO> getDial_contexts() {
        return dial_contexts;
    }

    public void setDial_contexts(List<KeyValueDTO> dial_contexts) {
        this.dial_contexts = dial_contexts;
    }

    public List<String> getSip_domains() {
        return sip_domains;
    }

    public void setSip_domains(List<String> sip_domains) {
        this.sip_domains = sip_domains;
    }

    public List<RTPInterfacesDTO> getRtp_interfaces() {
        return rtp_interfaces;
    }

    public void setRtp_interfaces(List<RTPInterfacesDTO> rtp_interfaces) {
        this.rtp_interfaces = rtp_interfaces;
    }

}
