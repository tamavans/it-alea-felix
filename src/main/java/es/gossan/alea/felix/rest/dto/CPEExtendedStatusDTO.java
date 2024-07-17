package es.gossan.alea.felix.rest.dto;

import java.io.Serializable;

import jakarta.xml.bind.annotation.XmlRootElement;

import com.fasterxml.jackson.annotation.JsonProperty;

@XmlRootElement
public class CPEExtendedStatusDTO implements Serializable {
    /**
     * serial uid
     */
    private static final long serialVersionUID = -6704381904823720220L;

    private CPEStatusExtendedDoubleDTO bandwidth_up;
    private CPEStatusExtendedDoubleDTO hwGponOltOpticsDdmInfoTxPower;
    private CPEStatusExtendedStringDTO hwGponDeviceOntMainSoftVer;
    private CPEStatusExtendedDoubleDTO hwXponOntDdmInfoExTxPower;
    private CPEStatusExtendedDoubleDTO downlinkAttenuation;
    private CPEStatusExtendedDoubleDTO bandwidth_down;
    private CPEStatusExtendedDoubleDTO hwXponOntDdmInfoExRxPower;
    private CPEStatusExtendedDoubleDTO hwGponOntOpticalDdmOltRxOntPower;
    private CPEStatusExtendedCollectionDTO hwIpDslamIpv6DynamicBinding;
    private CPEStatusExtendedDoubleDTO uplinkAttenuation;
    private CPEStatusExtendedStringDTO _interface;
    private CPEStatusExtendedCollectionDTO hwIpDslamIpAddrDynamicBindingIpAddr;

    public CPEExtendedStatusDTO() {

    }

    public final CPEStatusExtendedDoubleDTO getBandwidth_up() {
        return bandwidth_up;
    }

    public final void setBandwidth_up(CPEStatusExtendedDoubleDTO bandwidth_up) {
        this.bandwidth_up = bandwidth_up;
    }

    public final CPEStatusExtendedDoubleDTO getHwGponOltOpticsDdmInfoTxPower() {
        return hwGponOltOpticsDdmInfoTxPower;
    }

    public final void setHwGponOltOpticsDdmInfoTxPower(CPEStatusExtendedDoubleDTO hwGponOltOpticsDdmInfoTxPower) {
        this.hwGponOltOpticsDdmInfoTxPower = hwGponOltOpticsDdmInfoTxPower;
    }

    public final CPEStatusExtendedStringDTO getHwGponDeviceOntMainSoftVer() {
        return hwGponDeviceOntMainSoftVer;
    }

    public final void setHwGponDeviceOntMainSoftVer(CPEStatusExtendedStringDTO hwGponDeviceOntMainSoftVer) {
        this.hwGponDeviceOntMainSoftVer = hwGponDeviceOntMainSoftVer;
    }

    public final CPEStatusExtendedDoubleDTO getHwXponOntDdmInfoExTxPower() {
        return hwXponOntDdmInfoExTxPower;
    }

    public final void setHwXponOntDdmInfoExTxPower(CPEStatusExtendedDoubleDTO hwXponOntDdmInfoExTxPower) {
        this.hwXponOntDdmInfoExTxPower = hwXponOntDdmInfoExTxPower;
    }

    public final CPEStatusExtendedDoubleDTO getDownlinkAttenuation() {
        return downlinkAttenuation;
    }

    public final void setDownlinkAttenuation(CPEStatusExtendedDoubleDTO downlinkAttenuation) {
        this.downlinkAttenuation = downlinkAttenuation;
    }

    public final CPEStatusExtendedDoubleDTO getBandwidth_down() {
        return bandwidth_down;
    }

    public final void setBandwidth_down(CPEStatusExtendedDoubleDTO bandwidth_down) {
        this.bandwidth_down = bandwidth_down;
    }

    public final CPEStatusExtendedDoubleDTO getHwXponOntDdmInfoExRxPower() {
        return hwXponOntDdmInfoExRxPower;
    }

    public final void setHwXponOntDdmInfoExRxPower(CPEStatusExtendedDoubleDTO hwXponOntDdmInfoExRxPower) {
        this.hwXponOntDdmInfoExRxPower = hwXponOntDdmInfoExRxPower;
    }

    public final CPEStatusExtendedDoubleDTO getHwGponOntOpticalDdmOltRxOntPower() {
        return hwGponOntOpticalDdmOltRxOntPower;
    }

    public final void setHwGponOntOpticalDdmOltRxOntPower(CPEStatusExtendedDoubleDTO hwGponOntOpticalDdmOltRxOntPower) {
        this.hwGponOntOpticalDdmOltRxOntPower = hwGponOntOpticalDdmOltRxOntPower;
    }

    public final CPEStatusExtendedCollectionDTO getHwIpDslamIpv6DynamicBinding() {
        return hwIpDslamIpv6DynamicBinding;
    }

    public final void setHwIpDslamIpv6DynamicBinding(CPEStatusExtendedCollectionDTO hwIpDslamIpv6DynamicBinding) {
        this.hwIpDslamIpv6DynamicBinding = hwIpDslamIpv6DynamicBinding;
    }

    public final CPEStatusExtendedDoubleDTO getUplinkAttenuation() {
        return uplinkAttenuation;
    }

    public final void setUplinkAttenuation(CPEStatusExtendedDoubleDTO uplinkAttenuation) {
        this.uplinkAttenuation = uplinkAttenuation;
    }

    public final CPEStatusExtendedCollectionDTO getHwIpDslamIpAddrDynamicBindingIpAddr() {
        return hwIpDslamIpAddrDynamicBindingIpAddr;
    }

    public final void setHwIpDslamIpAddrDynamicBindingIpAddr(CPEStatusExtendedCollectionDTO hwIpDslamIpAddrDynamicBindingIpAddr) {
        this.hwIpDslamIpAddrDynamicBindingIpAddr = hwIpDslamIpAddrDynamicBindingIpAddr;
    }

    @JsonProperty("interface")
    public CPEStatusExtendedStringDTO get_interface() {
        return _interface;
    }

    @JsonProperty("interface")
    public void set_interface(CPEStatusExtendedStringDTO _interface) {
        this._interface = _interface;
    }
}
