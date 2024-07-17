package es.gossan.alea.felix.rest.dto;

import java.io.Serializable;
import java.util.Collection;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class CPEDTO implements Serializable {

    /**
     * serial uid
     */
    private static final long serialVersionUID = -5657374666227420023L;

    private String id;
    private Collection<LineDTO> voip;
    private GPONCPEDTO huawei_gpon;

    public CPEDTO() {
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
     * @return the huawei_gpon
     */
    public GPONCPEDTO getHuawei_gpon() {
        return huawei_gpon;
    }

    /**
     * @param huawei_gpon
     *            the huawei_gpon to set
     */
    public void setHuawei_gpon(GPONCPEDTO huawei_gpon) {
        this.huawei_gpon = huawei_gpon;
    }

}
