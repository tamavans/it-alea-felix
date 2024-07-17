package es.gossan.alea.felix.rest.dto;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class CustomerUPDTO {

    private String external_id;
    private String name;
    private String surname;
    private String address;
    private String contact_phone;
    private String customer_notes;

    public CustomerUPDTO() {
        // TODO Auto-generated constructor stub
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
