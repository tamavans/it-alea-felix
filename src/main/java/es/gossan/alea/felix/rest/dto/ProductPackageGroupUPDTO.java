package es.gossan.alea.felix.rest.dto;

import java.io.Serializable;
import java.util.Collection;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class ProductPackageGroupUPDTO implements Serializable {

    private static final long serialVersionUID = -2365417325492422655L;

    private Collection<Integer> product_package_templates_ids;
    private String product_package_group_notes;
    private String product_package_group_external_plant;
    private String product_package_group_cpe_description;
    private TechnicalDataDTO technical_data;
    private Boolean active;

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
     * @return the product_package_templates_ids
     */
    public Collection<Integer> getProduct_package_templates_ids() {
        return product_package_templates_ids;
    }

    /**
     * @param product_package_templates_ids
     *            the product_package_templates_ids to set
     */
    public void setProduct_package_templates_ids(Collection<Integer> product_package_templates_ids) {
        this.product_package_templates_ids = product_package_templates_ids;
    }

    /**
     * @return the product_package_group_notes
     */
    public String getProduct_package_group_notes() {
        return product_package_group_notes;
    }

    /**
     * @param product_package_group_notes
     *            the product_package_group_notes to set
     */
    public void setProduct_package_group_notes(String product_package_group_notes) {
        this.product_package_group_notes = product_package_group_notes;
    }

    /**
     * @return the technical_data
     */
    public TechnicalDataDTO getTechnical_data() {
        return technical_data;
    }

    /**
     * @param technical_data
     *            the technical_data to set
     */
    public void setTechnical_data(TechnicalDataDTO technical_data) {
        this.technical_data = technical_data;
    }

    public String getProduct_package_group_external_plant() {
        return product_package_group_external_plant;
    }

    public void setProduct_package_group_external_plant(String product_package_group_external_plant) {
        this.product_package_group_external_plant = product_package_group_external_plant;
    }

    public String getProduct_package_group_cpe_description() {
        return product_package_group_cpe_description;
    }

    public void setProduct_package_group_cpe_description(String product_package_group_cpe_description) {
        this.product_package_group_cpe_description = product_package_group_cpe_description;
    }

}
