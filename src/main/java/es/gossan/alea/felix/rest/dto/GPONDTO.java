package es.gossan.alea.felix.rest.dto;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

import jakarta.xml.bind.annotation.XmlRootElement;

/**
 * json: { "serial_number":"1231313213123132", "wifi_password_active":false, "wifi_password":null },
 * 
 * @author jmsanchezmartagon
 * 
 */
@XmlRootElement
public class GPONDTO implements Serializable {

    /**
     * serial uid
     */
    private static final long serialVersionUID = -200998702879052686L;

    private String serial_number;
    private Boolean wifi_password_active;
    private String wifi_password;
    private String mac_limit;
    private Boolean mark_as_probe;

    private Map<String, Object> additional_info;

    public GPONDTO() {
        additional_info = new HashMap<String, Object>();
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
     * @return the wifi_password_active
     */
    public Boolean getWifi_password_active() {
        return wifi_password_active;
    }

    /**
     * @param wifi_password_active
     *            the wifi_password_active to set
     */
    public void setWifi_password_active(Boolean wifi_password_active) {
        this.wifi_password_active = wifi_password_active;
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
     * @return the mac_limit
     */
    public final String getMac_limit() {
        return mac_limit;
    }

    /**
     * @param mac_limit
     *            the mac_limit to set
     */
    public final void setMac_limit(String mac_limit) {
        this.mac_limit = mac_limit;
    }

    public Map<String, Object> getAdditional_info() {
        return additional_info;
    }

    public void setAdditional_info(Map<String, Object> additional_info) {
        this.additional_info = additional_info;
    }

    public Boolean getMark_as_probe() {
        return mark_as_probe;
    }

    public void setMark_as_probe(Boolean mark_as_probe) {
        this.mark_as_probe = mark_as_probe;
    }

}
