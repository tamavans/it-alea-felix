package es.gossan.alea.felix.rest.dto;

import java.io.Serializable;
import java.util.Collection;

import jakarta.xml.bind.annotation.XmlRootElement;

/**
 * json: { "product_packages": [{ "cpe_id": "48575443b110250e", "wifi_password": null, "template": { "technology": "huawei_gpon", "id": 4, "service":
 * "10Megas", "label": "10Megas" }, "serial_number": "48575443b110250e", "technology": "huawei_gpon", "id": "48575443b110250e" }], "notes": null,
 * "created_utc": "20130613 16:26:32.337429", "xema_id": 6171, "active": true, "id": "http:\/\/localhost:9005\/lab\/product_package_group\/2b34ff2" }
 * 
 * @author jmsanchezmartagon
 * 
 */
@XmlRootElement
public class ProductPackageGroupDTO implements Serializable {

    private static final long serialVersionUID = -7852585054575732425L;

    private Collection<ProductPackageDTO> product_packages;
    private String notes;
    private String created_utc;
    private String cpe_description;
    private String external_plant;
    private Integer xema_id;
    private Boolean active;
    private String id;

    /**
     * @return the product_packages
     */
    public Collection<ProductPackageDTO> getProduct_packages() {
        return product_packages;
    }

    /**
     * @param product_packages
     *            the product_packages to set
     */
    public void setProduct_packages(Collection<ProductPackageDTO> product_packages) {
        this.product_packages = product_packages;
    }

    /**
     * @return the notes
     */
    public String getNotes() {
        return notes;
    }

    /**
     * @param notes
     *            the notes to set
     */
    public void setNotes(String notes) {
        this.notes = notes;
    }

    /**
     * @return the created_utc
     */
    public String getCreated_utc() {
        return created_utc;
    }

    /**
     * @param created_utc
     *            the created_utc to set
     */
    public void setCreated_utc(String created_utc) {
        this.created_utc = created_utc;
    }

    /**
     * @return the xema_id
     */
    public Integer getXema_id() {
        return xema_id;
    }

    /**
     * @param xema_id
     *            the xema_id to set
     */
    public void setXema_id(Integer xema_id) {
        this.xema_id = xema_id;
    }

    /**
     * @return the active
     */
    public Boolean getActive() {
        return active;
    }

    /**
     * @param active
     *            the active to set
     */
    public void setActive(Boolean active) {
        this.active = active;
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

    public String getCpe_description() {
        return cpe_description;
    }

    public void setCpe_description(String cpe_description) {
        this.cpe_description = cpe_description;
    }

    public String getExternal_plant() {
        return external_plant;
    }

    public void setExternal_plant(String external_plant) {
        this.external_plant = external_plant;
    }

}
