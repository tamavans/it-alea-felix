package es.gossan.alea.felix.rest.request;

import es.gossan.alea.felix.rest.dto.CPEDTO;
import es.gossan.alea.felix.rest.dto.ONTHuaweiDTO;

public class RequestHuawei extends RequestFelixDTO {

    /**
     * serial uid
     */
    private static final long serialVersionUID = -7207464459864535624L;

    private ONTHuaweiDTO ont;
    private CPEDTO cpeDTO;

    public RequestHuawei() {
    }

    /**
     * @return the ont
     */
    public ONTHuaweiDTO getOnt() {
        return ont;
    }

    /**
     * @param ont
     *            the ont to set
     */
    public void setOnt(ONTHuaweiDTO ont) {
        this.ont = ont;
    }

    /**
     * @return the cpeDTO
     */
    public CPEDTO getCpeDTO() {
        return cpeDTO;
    }

    /**
     * @param cpeDTO
     *            the cpeDTO to set
     */
    public void setCpeDTO(CPEDTO cpeDTO) {
        this.cpeDTO = cpeDTO;
    }

}
