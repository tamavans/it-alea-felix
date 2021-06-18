package es.gossan.alea.felix.rest.request;

import es.gossan.alea.felix.rest.dto.ProductPackageDTO;
import es.gossan.alea.felix.rest.dto.ProductPackageGroupDTO;
import es.gossan.alea.felix.rest.dto.ProductPackageGroupUPDTO;

public class RequestPackage extends RequestFelixDTO {
    /**
     * serial uid
     */
    private static final long serialVersionUID = 6644091490336977547L;
    private ProductPackageDTO productPacakge;
    private ProductPackageGroupDTO productPacakgeGroup;
    private ProductPackageGroupUPDTO ppGroupUpdate;
    private String customerID;

    public RequestPackage(String token, String urlBase) {
        super(token, urlBase);
    }

    public RequestPackage() {
    }

    /**
     * @return the productPacakge
     */
    public ProductPackageDTO getProductPacakge() {
        return productPacakge;
    }

    /**
     * @param productPacakge
     *            the productPacakge to set
     */
    public void setProductPacakge(ProductPackageDTO productPacakge) {
        this.productPacakge = productPacakge;
    }

    /**
     * @return the productPacakgeGroup
     */
    public ProductPackageGroupDTO getProductPacakgeGroup() {
        return productPacakgeGroup;
    }

    /**
     * @param productPacakgeGroup
     *            the productPacakgeGroup to set
     */
    public void setProductPacakgeGroup(ProductPackageGroupDTO productPacakgeGroup) {
        this.productPacakgeGroup = productPacakgeGroup;
    }

    /**
     * @return the ppGroupUpdate
     */
    public ProductPackageGroupUPDTO getPpGroupUpdate() {
        return ppGroupUpdate;
    }

    /**
     * @param ppGroupUpdate
     *            the ppGroupUpdate to set
     */
    public void setPpGroupUpdate(ProductPackageGroupUPDTO ppGroupUpdate) {
        this.ppGroupUpdate = ppGroupUpdate;
    }

    public String getCustomerID() {
        return customerID;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

}
