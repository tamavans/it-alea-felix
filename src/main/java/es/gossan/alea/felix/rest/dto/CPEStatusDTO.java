package es.gossan.alea.felix.rest.dto;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class CPEStatusDTO implements Serializable {
    /**
     * serial uid
     */
    private static final long serialVersionUID = -1150924901674482359L;

    private Long slot;
    private Map<String, List<String>> ipv6s_from_dhcp;
    private CPEExtendedStatusDTO _extended_status;
    private Long ont_id;
    private Map<String, String> ips_from_dhcp;
    private String line_profile;
    private Long frame;
    private Boolean online;
    private String equipment_id;
    private Integer port;
    private Map<String, String> ips;
    private Collection<Integer> serviceflow_ids;
    private String olt_id;
    private String serial_number;
    private String id;
    private Map<String, List<Boolean>> _voip_status;

    public CPEStatusDTO() {
    }

    public final Map<String, String> getIps_from_dhcp() {
        return ips_from_dhcp;
    }

    public final void setIps_from_dhcp(Map<String, String> ips_from_dhcp) {
        this.ips_from_dhcp = ips_from_dhcp;
    }

    public final Map<String, String> getIps() {
        return ips;
    }

    public final void setIps(Map<String, String> ips) {
        this.ips = ips;
    }

    public final Map<String, List<Boolean>> get_voip_status() {
        return _voip_status;
    }

    public final void set_voip_status(Map<String, List<Boolean>> _voip_status) {
        this._voip_status = _voip_status;
    }

    public static final long getSerialversionuid() {
        return serialVersionUID;
    }

    public final Long getSlot() {
        return slot;
    }

    public final void setSlot(Long slot) {
        this.slot = slot;
    }

    public final CPEExtendedStatusDTO get_extended_status() {
        return _extended_status;
    }

    public final void set_extended_status(CPEExtendedStatusDTO _extended_status) {
        this._extended_status = _extended_status;
    }

    public final Long getOnt_id() {
        return ont_id;
    }

    public final void setOnt_id(Long ont_id) {
        this.ont_id = ont_id;
    }

    public final String getLine_profile() {
        return line_profile;
    }

    public final void setLine_profile(String line_profile) {
        this.line_profile = line_profile;
    }

    public final Long getFrame() {
        return frame;
    }

    public final void setFrame(Long frame) {
        this.frame = frame;
    }

    public final Boolean getOnline() {
        return online;
    }

    public final void setOnline(Boolean online) {
        this.online = online;
    }

    public final String getEquipment_id() {
        return equipment_id;
    }

    public final void setEquipment_id(String equipment_id) {
        this.equipment_id = equipment_id;
    }

    public final Integer getPort() {
        return port;
    }

    public final void setPort(Integer port) {
        this.port = port;
    }

    public final Collection<Integer> getServiceflow_ids() {
        return serviceflow_ids;
    }

    public final void setServiceflow_ids(Collection<Integer> serviceflow_ids) {
        this.serviceflow_ids = serviceflow_ids;
    }

    public final String getOlt_id() {
        return olt_id;
    }

    public final void setOlt_id(String olt_id) {
        this.olt_id = olt_id;
    }

    public final String getSerial_number() {
        return serial_number;
    }

    public final void setSerial_number(String serial_number) {
        this.serial_number = serial_number;
    }

    public final String getId() {
        return id;
    }

    public final void setId(String id) {
        this.id = id;
    }

    public Map<String, List<String>> getIpv6s_from_dhcp() {
        return ipv6s_from_dhcp;
    }

    public void setIpv6s_from_dhcp(Map<String, List<String>> ipv6s_from_dhcp) {
        this.ipv6s_from_dhcp = ipv6s_from_dhcp;
    }
}
