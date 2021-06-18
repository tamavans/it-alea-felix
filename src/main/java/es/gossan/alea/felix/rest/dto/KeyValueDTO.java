package es.gossan.alea.felix.rest.dto;

import java.io.Serializable;

public class KeyValueDTO implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = 4607669180397332L;

    private String id;
    private String name;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}
