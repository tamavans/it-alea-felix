package es.gossan.alea.felix.rest.dto;

import java.util.HashMap;
import java.util.Map;

public class ResidentialGateway {

    private Map<String, Object> additional_info;

    // string Sí Número de serie del CPE
    private String serial_number;
    // bool No Indica si se envía contraseña wifi
    private Boolean wifi_password_active;
    // string No Contraseña Wifi
    private String wifi_password;
    // bool No Indica si se envía credenciales pppoe (usuario y contraseña)
    private Boolean pppoe_active;
    // string No Usuario pppoe
    private String pppoe_username;
    // string No Contraseña pppoe
    private String pppoe_password;

    public ResidentialGateway() {
        additional_info = new HashMap<String, Object>();
    }

    public Map<String, Object> getAdditional_info() {
        return additional_info;
    }

    public void setAdditional_info(Map<String, Object> additional_info) {
        this.additional_info = additional_info;
    }

    public String getSerial_number() {
        return serial_number;
    }

    public void setSerial_number(String serial_number) {
        this.serial_number = serial_number;
    }

    public Boolean getWifi_password_active() {
        return wifi_password_active;
    }

    public void setWifi_password_active(Boolean wifi_password_active) {
        this.wifi_password_active = wifi_password_active;
    }

    public String getWifi_password() {
        return wifi_password;
    }

    public void setWifi_password(String wifi_password) {
        this.wifi_password = wifi_password;
    }

    public Boolean getPppoe_active() {
        return pppoe_active;
    }

    public void setPppoe_active(Boolean pppoe_active) {
        this.pppoe_active = pppoe_active;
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
