package es.gossan.alea.felix.rest.dto;

import java.io.Serializable;
import java.util.Collection;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class CustomerTechnicalInfoReportDTO implements Serializable {
    /**
     * serial uid
     */
    private static final long serialVersionUID = -1150924906674482359L;

    private Long xema_id;
    private Collection<CustomerTechnicalInfoReportPPGDTO> ppgs;
    private String external_id;
    private String id;
    private String full_name;

    public CustomerTechnicalInfoReportDTO() {
    }

    public static final long getSerialversionuid() {
        return serialVersionUID;
    }

    public final Long getXema_id() {
        return xema_id;
    }

    public final void setXema_id(Long xema_id) {
        this.xema_id = xema_id;
    }

    public final Collection<CustomerTechnicalInfoReportPPGDTO> getPpgs() {
        return ppgs;
    }

    public final void setPpgs(Collection<CustomerTechnicalInfoReportPPGDTO> ppgs) {
        this.ppgs = ppgs;
    }

    public final String getExternal_id() {
        return external_id;
    }

    public final void setExternal_id(String external_id) {
        this.external_id = external_id;
    }

    public final String getId() {
        return id;
    }

    public final void setId(String id) {
        this.id = id;
    }

    public final String getFull_name() {
        return full_name;
    }

    public final void setFull_name(String full_name) {
        this.full_name = full_name;
    }
}
