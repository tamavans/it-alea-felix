package es.gossan.alea.felix.rest.dto;

import java.io.Serializable;

public class ConfigurationVoIpDTO implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = 4534207972423453119L;
    private NivisingDTO nivisng;

    public NivisingDTO getNivisng() {
        return nivisng;
    }

    public void setNivisng(NivisingDTO nivisng) {
        this.nivisng = nivisng;
    }

}
