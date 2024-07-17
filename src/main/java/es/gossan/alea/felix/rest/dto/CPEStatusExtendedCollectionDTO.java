package es.gossan.alea.felix.rest.dto;

import java.io.Serializable;
import java.util.Collection;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class CPEStatusExtendedCollectionDTO implements Serializable {
    /**
     * serial uid
     */
    private static final long serialVersionUID = 5329063045764804689L;

    private Collection<String> value;
    private String name;
    private String unit;
    private Double time;

    public CPEStatusExtendedCollectionDTO() {

    }

    public final Collection<String> getValue() {
        return value;
    }

    public final void setValue(Collection<String> value) {
        this.value = value;
    }

    public final String getName() {
        return name;
    }

    public final void setName(String name) {
        this.name = name;
    }

    public final String getUnit() {
        return unit;
    }

    public final void setUnit(String unit) {
        this.unit = unit;
    }

    public final Double getTime() {
        return time;
    }

    public final void setTime(Double time) {
        this.time = time;
    }
}
