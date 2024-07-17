package es.gossan.alea.felix.rest.dto;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class GPONCPEDTO implements Serializable {

    /**
     * serial uid
     */
    private static final long serialVersionUID = 1660181104437793674L;

    private String cpe_id;
    private String wifi_password;
    private Map<String, Object> additional_info;
    private ProductPackageTemplateDTO template;
    private String serial_number;
    private String technology;
    private String id;

    public GPONCPEDTO() {
        additional_info = new HashMap<String, Object>();
    }

    /**
     * @return the cpe_id
     */
    public String getCpe_id() {
        return cpe_id;
    }

    /**
     * @param cpe_id
     *            the cpe_id to set
     */
    public void setCpe_id(String cpe_id) {
        this.cpe_id = cpe_id;
    }

    /**
     * @return the wifi_password
     */
    public String getWifi_password() {
        return wifi_password;
    }

    /**
     * @param wifi_password
     *            the wifi_password to set
     */
    public void setWifi_password(String wifi_password) {
        this.wifi_password = wifi_password;
    }

    /**
     * @return the template
     */
    public ProductPackageTemplateDTO getTemplate() {
        return template;
    }

    /**
     * @param template
     *            the template to set
     */
    public void setTemplate(ProductPackageTemplateDTO template) {
        this.template = template;
    }

    /**
     * @return the serial_number
     */
    public String getSerial_number() {
        return serial_number;
    }

    /**
     * @param serial_number
     *            the serial_number to set
     */
    public void setSerial_number(String serial_number) {
        this.serial_number = serial_number;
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

    public Map<String, Object> getAdditional_info() {
        return additional_info;
    }

    public void setAdditional_info(Map<String, Object> additional_info) {
        this.additional_info = additional_info;
    }

}
