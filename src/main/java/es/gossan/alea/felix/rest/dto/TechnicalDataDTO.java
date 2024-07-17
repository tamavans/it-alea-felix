package es.gossan.alea.felix.rest.dto;

import java.io.Serializable;
import java.util.Collection;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class TechnicalDataDTO implements Serializable {

    /**
     * serial uid
     */
    private static final long serialVersionUID = -298778535294429714L;

    private GPONDTO huawei_gpon;
    private Collection<LineDTO> voip;
    private TVDTO tv;
    private IPTVDataDTO iptv;
    private ResidentialGateway residential_gateway;
    private IPTVResidentialGateway iptv_residential_gateway;

    public TechnicalDataDTO() {
    }

    /**
     * @return the huawei_gpon
     */
    public GPONDTO getHuawei_gpon() {
        return huawei_gpon;
    }

    /**
     * @param huawei_gpon
     *            the huawei_gpon to set
     */
    public void setHuawei_gpon(GPONDTO huawei_gpon) {
        this.huawei_gpon = huawei_gpon;
    }

    /**
     * @return the voip
     */
    public Collection<LineDTO> getVoip() {
        return voip;
    }

    /**
     * @param voip
     *            the voip to set
     */
    public void setVoip(Collection<LineDTO> voip) {
        this.voip = voip;
    }

    /**
     * @return the tv
     */
    public TVDTO getTv() {
        return tv;
    }

    /**
     * @param tv
     *            the tv to set
     */
    public void setTv(TVDTO tv) {
        this.tv = tv;
    }

    public IPTVDataDTO getIptv() {
        return iptv;
    }

    public void setIptv(IPTVDataDTO iptv) {
        this.iptv = iptv;
    }

    public ResidentialGateway getResidential_gateway() {
        return residential_gateway;
    }

    public void setResidential_gateway(ResidentialGateway residential_gateway) {
        this.residential_gateway = residential_gateway;
    }

    public IPTVResidentialGateway getIptv_residential_gateway() {
        return iptv_residential_gateway;
    }

    public void setIptv_residential_gateway(IPTVResidentialGateway iptv_residential_gateway) {
        this.iptv_residential_gateway = iptv_residential_gateway;
    }

}
