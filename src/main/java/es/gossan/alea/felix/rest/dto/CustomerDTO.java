package es.gossan.alea.felix.rest.dto;

import java.io.Serializable;
import java.util.Collection;

import jakarta.xml.bind.annotation.XmlRootElement;

/**
 * json: { "product_package_groups": ["http:\/\/localhost:9005\/lab\/product_package_group\/6d8506f"], "surname": “Gomez”, "name": "José",
 * "contact_phone": null, "notes": null, "xema_id": 8131, "address": null, "external_id": null, "id":
 * "http:\/\/localhost:9005\/lab\/customer\/74146a5" }
 * 
 * @author jmsanchezmartagon
 * 
 */
@XmlRootElement
public class CustomerDTO implements Serializable {

    /**
     * serial uid
     */
    private static final long serialVersionUID = 8820844787378954728L;

    private Collection<String> product_package_groups;
    private String surname;
    private String name;
    private String contact_phone;
    private String notes;
    private Integer xema_id;
    private String address;
    private String external_id;
    private String id;

    // add user
    private Collection<Integer> product_package_templates_ids;
    private String product_package_group_notes;
    private TechnicalDataDTO technical_data;
    private String customer_notes;

    public CustomerDTO() {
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

    /**
     * @return the product_package_groups
     */
    public Collection<String> getProduct_package_groups() {
        return product_package_groups;
    }

    /**
     * @param product_package_groups
     *            the product_package_groups to set
     */
    public void setProduct_package_groups(Collection<String> product_package_groups) {
        this.product_package_groups = product_package_groups;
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
