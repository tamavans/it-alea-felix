package es.gossan.alea.felix.rest.request;

import es.gossan.alea.felix.rest.dto.CustomerDTO;
import es.gossan.alea.felix.rest.dto.CustomerNewDTO;
import es.gossan.alea.felix.rest.dto.CustomerUPDTO;

public class RequestCustomer extends RequestFelixDTO {
    /**
     * serial uid
     */
    private static final long serialVersionUID = 6648567391372346164L;

    private CustomerDTO cliente;
    private CustomerNewDTO clienteNew;
    private CustomerUPDTO clienteUpdate;

    public RequestCustomer() {
    }

    public RequestCustomer(String token, String url) {
        this(token, url, null);
    }

    public RequestCustomer(String token, String url, CustomerDTO cliente) {
        super(token, url);
        this.cliente = cliente;
    }

    /**
     * @return the cliente
     */
    public CustomerDTO getCliente() {
        return cliente;
    }

    /**
     * @param cliente
     *            the cliente to set
     */
    public void setCliente(CustomerDTO cliente) {
        this.cliente = cliente;
    }

    /**
     * @return the clienteNew
     */
    public CustomerNewDTO getClienteNew() {
        return clienteNew;
    }

    /**
     * @param clienteNew
     *            the clienteNew to set
     */
    public void setClienteNew(CustomerNewDTO clienteNew) {
        this.clienteNew = clienteNew;
    }

    /**
     * @return the clienteUpdate
     */
    public CustomerUPDTO getClienteUpdate() {
        return clienteUpdate;
    }

    /**
     * @param clienteUpdate
     *            the clienteUpdate to set
     */
    public void setClienteUpdate(CustomerUPDTO clienteUpdate) {
        this.clienteUpdate = clienteUpdate;
    }

}
