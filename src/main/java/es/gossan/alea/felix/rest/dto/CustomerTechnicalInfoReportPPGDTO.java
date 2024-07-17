package es.gossan.alea.felix.rest.dto;

import java.io.Serializable;
import java.util.Collection;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class CustomerTechnicalInfoReportPPGDTO implements Serializable {
    /**
     * serial uid
     */
    private static final long serialVersionUID = -1150924901874482359L;

    private String cpe_id;
    private Double bandwidth_down;
    private String ipv4;
    private Boolean online;
    private Collection<String> services;
    private String id;
    private Long xema_id;
    private Double bandwidth_up;

    public CustomerTechnicalInfoReportPPGDTO() {
    }

    public static final long getSerialversionuid() {
        return serialVersionUID;
    }

    public final String getCpe_id() {
        return cpe_id;
    }

    public final void setCpe_id(String cpe_id) {
        this.cpe_id = cpe_id;
    }

    public final Double getBandwidth_down() {
        return bandwidth_down;
    }

    public final void setBandwidth_down(Double bandwidth_down) {
        this.bandwidth_down = bandwidth_down;
    }

    public final String getIpv4() {
        return ipv4;
    }

    public final void setIpv4(String ipv4) {
        this.ipv4 = ipv4;
    }

    public final Boolean getOnline() {
        return online;
    }

    public final void setOnline(Boolean online) {
        this.online = online;
    }

    public final Collection<String> getServices() {
        return services;
    }

    public final void setServices(Collection<String> services) {
        this.services = services;
    }

    public final String getId() {
        return id;
    }

    public final void setId(String id) {
        this.id = id;
    }

    public final Long getXema_id() {
        return xema_id;
    }

    public final void setXema_id(Long xema_id) {
        this.xema_id = xema_id;
    }

    public final Double getBandwidth_up() {
        return bandwidth_up;
    }

    public final void setBandwidth_up(Double bandwidth_up) {
        this.bandwidth_up = bandwidth_up;
    }
}
