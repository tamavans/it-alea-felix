package es.gossan.alea.felix.rest.dto;

import java.util.Collection;
import java.util.Map;

import jakarta.xml.bind.annotation.XmlRootElement;

/**
 * json: "product_packages": [ { "cpe_id": null, "technology": "voip", "lines": [{ "pbx_id": null, "digitmap": null, "hide_caller": false,
 * "cli_index": 1, "dial_context": null, "no_proxy": null, "mailbox_active": false, "dtmf": null, "language": null, "pbx_extension": false, "nat":
 * null, "mailbox_password": null, "cli": null }], "template": { "number_of_lines": 1, "technology": "voip", "id": 1, "label": "voip_1" } },
 * 
 * { "cpe_id": "1231321312312313", "wifi_password": null, "template": { "technology": "huawei_gpon", "id": 5, "service": "50Megas_voice", "label":
 * "50Megas_voice" }, "serial_number": "1231321312312313", "technology": "huawei_gpon", "id": "1231321312312313" } ],
 */
@XmlRootElement
public class ProductPackageDTO {

    private String cpe_id;
    private String technology;
    private Collection<LineDTO> lines;
    private ProductPackageTemplateDTO template;
    private String wifi_password;
    private String serial_number;
    private String pppoe_username;
    private String pppoe_password;
    private String id;
    private Map<String, Object> additional_info;
    private String mac_limit;

    private Collection<String> bouquets;

    // sólo para
    private transient IPTVDataDTO iptv;

    public ProductPackageDTO() {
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
     * @return the lines
     */
    public Collection<LineDTO> getLines() {
        return lines;
    }

    /**
     * @param lines
     *            the lines to set
     */
    public void setLines(Collection<LineDTO> lines) {
        this.lines = lines;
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

    public IPTVDataDTO getIptv() {
        return iptv;
    }

    public void setIptv(IPTVDataDTO iptv) {
        this.iptv = iptv;
    }

    public Collection<String> getBouquets() {
        return bouquets;
    }

    public void setBouquets(Collection<String> bouquets) {
        this.bouquets = bouquets;
    }

    public String getPppoe_username() {
        return pppoe_username;
    }

    public void setPppoe_username(String pppoe_username) {
        this.pppoe_username = pppoe_username;
    }

    public String getPppoe_password() {
        return pppoe_password;
    }

    public void setPppoe_password(String pppoe_password) {
        this.pppoe_password = pppoe_password;
    }

}
