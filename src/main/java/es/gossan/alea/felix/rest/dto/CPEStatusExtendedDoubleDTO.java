package es.gossan.alea.felix.rest.dto;

import java.io.Serializable;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class CPEStatusExtendedDoubleDTO implements Serializable {
    /**
     * serial uid
     */
    private static final long serialVersionUID = 54719712153159898L;

    private Double value;
    private String name;
    private String unit;
    private Double time;

    public CPEStatusExtendedDoubleDTO() {

    }

    public final Double getValue() {
        return value;
    }

    public final void setValue(Double value) {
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
