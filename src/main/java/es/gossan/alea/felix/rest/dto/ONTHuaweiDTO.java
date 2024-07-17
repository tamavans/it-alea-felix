package es.gossan.alea.felix.rest.dto;

import java.io.Serializable;
import java.util.Collection;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class ONTHuaweiDTO implements Serializable {
    /**
     * serial uid
     */
    private static final long serialVersionUID = -1320850666684466337L;
    private String serial_number;
    private Collection<String> templates;

    public ONTHuaweiDTO() {
    }

    /**
     * @return the serial_number
     */
    public String getSerial_number() {
        return serial_number;
    }

    /**
     * @param serial_number
     *            the serial_number to set
     */
    public void setSerial_number(String serial_number) {
        this.serial_number = serial_number;
    }

    /**
     * @return the templates
     */
    public Collection<String> getTemplates() {
        return templates;
    }

    /**
     * @param templates
     *            the templates to set
     */
    public void setTemplates(Collection<String> templates) {
        this.templates = templates;
    }

}
