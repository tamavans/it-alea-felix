package es.gossan.alea.felix.rest.request;


public class RequestCustomerTechnicalInfoReport extends RequestFelixDTO {
    /**
     * serial uid
     */
    private static final long serialVersionUID = 275936119314093533L;

    private String serialNumber;

    public RequestCustomerTechnicalInfoReport() {
    }

    public RequestCustomerTechnicalInfoReport(String token, String url) {
        this(token, url, null);
    }

    public RequestCustomerTechnicalInfoReport(String token, String url, String serialNumber) {
        super(token, url);
        this.serialNumber = serialNumber;
    }

    public final String getSerialNumber() {
        return serialNumber;
    }

    public final void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }
}
