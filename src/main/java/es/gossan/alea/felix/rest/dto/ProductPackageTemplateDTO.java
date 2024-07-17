package es.gossan.alea.felix.rest.dto;

import java.io.Serializable;
import java.util.Collection;

import jakarta.xml.bind.annotation.XmlRootElement;

/**
 * json: { "number_of_lines": 1, "technology": "voip", "id": 1, "label": "voip_1" }
 * 
 * @author jmsanchezmartagon
 * 
 */
@XmlRootElement
public class ProductPackageTemplateDTO implements Serializable {

    /**
     * serial uid
     */
    private static final long serialVersionUID = -7579546658222008180L;
    private Integer number_of_lines;
    private String technology;
    private Integer id;
    private String label;
    private String service;
    private String type;
    private Collection<IPTVTemplateDTO> bouquets;

    public ProductPackageTemplateDTO() {
    }

    /**
     * @return the number_of_lines
     */
    public Integer getNumber_of_lines() {
        return number_of_lines;
    }

    /**
     * @param number_of_lines
     *            the number_of_lines to set
     */
    public void setNumber_of_lines(Integer number_of_lines) {
        this.number_of_lines = number_of_lines;
    }

    /**
     * @return the technology
     */
    public String getTechnology() {
        return technology;
    }

    /**
     * @param technology
     *            the technology to set
     */
    public void setTechnology(String technology) {
        this.technology = technology;
    }

    /**
     * @return the id
     */
    public Integer getId() {
        return id;
    }

    /**
     * @param id
     *            the id to set
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * @return the label
     */
    public String getLabel() {
        return label;
    }

    /**
     * @param label
     *            the label to set
     */
    public void setLabel(String label) {
        this.label = label;
    }

    /**
     * @return the service
     */
    public String getService() {
        return service;
    }

    /**
     * @param service
     *            the service to set
     */
    public void setService(String service) {
        this.service = service;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Collection<IPTVTemplateDTO> getBouquets() {
        return bouquets;
    }

    public void setBouquets(Collection<IPTVTemplateDTO> bouquets) {
        this.bouquets = bouquets;
    }

}
