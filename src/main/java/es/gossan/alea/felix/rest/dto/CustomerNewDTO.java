package es.gossan.alea.felix.rest.dto;

import java.io.Serializable;
import java.util.Collection;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class CustomerNewDTO implements Serializable {

    /**
     * serial uid
     */
    private static final long serialVersionUID = 2058351201607598976L;

    private String external_id;
    private String name;
    private String surname;
    private String address;
    private String contact_phone;
    private Collection<Integer> product_package_templates_ids;
    private String product_package_group_notes;
    private TechnicalDataDTO technical_data;
    private String customer_notes;
    private String language;

    /**
     * @return the language
     */
    public String getLanguage() {
        return language;
    }

    /**
     * @param language
     *            the language to set
     */
    public void setLanguage(String language) {
        this.language = language;
    }

    public CustomerNewDTO() {
    }

    /**
     * @return the external_id
     */
    public String getExternal_id() {
        return external_id;
    }

    /**
     * @param external_id
     *            the external_id to set
     */
    public void setExternal_id(String external_id) {
        this.external_id = external_id;
    }

    /**
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * @param name
     *            the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return the surname
     */
    public String getSurname() {
        return surname;
    }

    /**
     * @param surname
     *            the surname to set
     */
    public void setSurname(String surname) {
        this.surname = surname;
    }

    /**
     * @return the address
     */
    public String getAddress() {
        return address;
    }

    /**
     * @param address
     *            the address to set
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * @return the contact_phone
     */
    public String getContact_phone() {
        return contact_phone;
    }

    /**
     * @param contact_phone
     *            the contact_phone to set
     */
    public void setContact_phone(String contact_phone) {
        this.contact_phone = contact_phone;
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

    /**
     * @return the customer_notes
     */
    public String getCustomer_notes() {
        return customer_notes;
    }

    /**
     * @param customer_notes
     *            the customer_notes to set
     */
    public void setCustomer_notes(String customer_notes) {
        this.customer_notes = customer_notes;
    }

}
