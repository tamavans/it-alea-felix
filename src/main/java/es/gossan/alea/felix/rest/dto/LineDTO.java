package es.gossan.alea.felix.rest.dto;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

import jakarta.xml.bind.annotation.XmlRootElement;

/**
 * json { "pbx_id": null, "digitmap": null, "hide_caller": false, "cli_index": 1, "dial_context": null, "no_proxy": null, "mailbox_active": false,
 * "dtmf": null, "language": null, "pbx_extension": false, "nat": null, "mailbox_password": null, "cli": null }
 * 
 * @author jmsanchezmartagon
 * 
 */
@XmlRootElement
public class LineDTO implements Serializable {
    /**
     * serail uid
     */
    private static final long serialVersionUID = 4148351955762701178L;

    private String pbx_id;
    private String digitmap;
    private Boolean hide_caller;
    private Integer cli_index;
    private String dial_context;
    private String no_proxy;
    private Boolean mailbox_active;
    private String dtmf;
    private String language;
    private Boolean pbx_extension;
    private String nat;
    private String mailbox_password;
    private String manual_sip_credentials_active;
    private String pbx_component_type;
    private String cli;

    private Map<String, Object> additional_info;

    private String extension_id;

    private String raw_digitmap;
    private String sip_username;
    private String sip_password;

    private String sip_domain;
    private String rtp_interface;

    public LineDTO() {
        additional_info = new HashMap<>();
    }

    /**
     * @return the sip_username
     */
    public String getSip_username() {
        return sip_username;
    }

    /**
     * @param sip_username
     *            the sip_username to set
     */
    public void setSip_username(String sip_username) {
        this.sip_username = sip_username;
    }

    /**
     * @return the sip_password
     */
    public String getSip_password() {
        return sip_password;
    }

    /**
     * @param sip_password
     *            the sip_password to set
     */
    public void setSip_password(String sip_password) {
        this.sip_password = sip_password;
    }

    /**
     * @return the pbx_id
     */
    public String getPbx_id() {
        return pbx_id;
    }

    /**
     * @param pbx_id
     *            the pbx_id to set
     */
    public void setPbx_id(String pbx_id) {
        this.pbx_id = pbx_id;
    }

    /**
     * @return the digitmap
     */
    public String getDigitmap() {
        return digitmap;
    }

    /**
     * @param digitmap
     *            the digitmap to set
     */
    public void setDigitmap(String digitmap) {
        this.digitmap = digitmap;
    }

    /**
     * @return the hide_caller
     */
    public Boolean getHide_caller() {
        return hide_caller;
    }

    /**
     * @param hide_caller
     *            the hide_caller to set
     */
    public void setHide_caller(Boolean hide_caller) {
        this.hide_caller = hide_caller;
    }

    /**
     * @return the cli_index
     */
    public Integer getCli_index() {
        return cli_index;
    }

    /**
     * @param cli_index
     *            the cli_index to set
     */
    public void setCli_index(Integer cli_index) {
        this.cli_index = cli_index;
    }

    /**
     * @return the dial_context
     */
    public String getDial_context() {
        return dial_context;
    }

    /**
     * @param dial_context
     *            the dial_context to set
     */
    public void setDial_context(String dial_context) {
        this.dial_context = dial_context;
    }

    /**
     * @return the no_proxy
     */
    public String getNo_proxy() {
        return no_proxy;
    }

    /**
     * @param no_proxy
     *            the no_proxy to set
     */
    public void setNo_proxy(String no_proxy) {
        this.no_proxy = no_proxy;
    }

    /**
     * @return the mailbox_active
     */
    public Boolean getMailbox_active() {
        return mailbox_active;
    }

    /**
     * @param mailbox_active
     *            the mailbox_active to set
     */
    public void setMailbox_active(Boolean mailbox_active) {
        this.mailbox_active = mailbox_active;
    }

    /**
     * @return the dtmf
     */
    public String getDtmf() {
        return dtmf;
    }

    /**
     * @param dtmf
     *            the dtmf to set
     */
    public void setDtmf(String dtmf) {
        this.dtmf = dtmf;
    }

    /**
     * @return the language
     */
    public String getLanguage() {
        return language;
    }

    /**
     * @param language
     *            the language to set
     */
    public void setLanguage(String language) {
        this.language = language;
    }

    /**
     * @return the pbx_extension
     */
    public Boolean getPbx_extension() {
        return pbx_extension;
    }

    /**
     * @param pbx_extension
     *            the pbx_extension to set
     */
    public void setPbx_extension(Boolean pbx_extension) {
        this.pbx_extension = pbx_extension;
    }

    /**
     * @return the nat
     */
    public String getNat() {
        return nat;
    }

    /**
     * @param nat
     *            the nat to set
     */
    public void setNat(String nat) {
        this.nat = nat;
    }

    /**
     * @return the mailbox_password
     */
    public String getMailbox_password() {
        return mailbox_password;
    }

    /**
     * @param mailbox_password
     *            the mailbox_password to set
     */
    public void setMailbox_password(String mailbox_password) {
        this.mailbox_password = mailbox_password;
    }

    /**
     * @return the cli
     */
    public String getCli() {
        return cli;
    }

    /**
     * @param cli
     *            the cli to set
     */
    public void setCli(String cli) {
        this.cli = cli;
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
     * @return the raw_digitmap
     */
    public String getRaw_digitmap() {
        return raw_digitmap;
    }

    /**
     * @param raw_digitmap
     *            the raw_digitmap to set
     */
    public void setRaw_digitmap(String raw_digitmap) {
        this.raw_digitmap = raw_digitmap;
    }

    public String getExtension_id() {
        return extension_id;
    }

    public void setExtension_id(String extension_id) {
        this.extension_id = extension_id;
    }

    public String getManual_sip_credentials_active() {
        return manual_sip_credentials_active;
    }

    public void setManual_sip_credentials_active(String manual_sip_credentials_active) {
        this.manual_sip_credentials_active = manual_sip_credentials_active;
    }

    public String getPbx_component_type() {
        return pbx_component_type;
    }

    public void setPbx_component_type(String pbx_component_type) {
        this.pbx_component_type = pbx_component_type;
    }

    public String getSip_domain() {
        return sip_domain;
    }

    public void setSip_domain(String sip_domain) {
        this.sip_domain = sip_domain;
    }

    public String getRtp_interface() {
        return rtp_interface;
    }

    public void setRtp_interface(String rtp_interface) {
        this.rtp_interface = rtp_interface;
    }

}
