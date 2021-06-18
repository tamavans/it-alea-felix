package es.gossan.alea.felix.rest.dto;

public class CPEStatusExtendedStringDTO {
    private String value;
    private String name;
    private String unit;
    private Double time;

    public final String getValue() {
        return value;
    }

    public final void setValue(String value) {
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
