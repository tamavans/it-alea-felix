package es.gossan.alea.felix.rest;

import java.util.List;

import es.gossan.alea.felix.rest.dto.CPEStatusDTO;
import es.gossan.alea.felix.rest.dto.ConfigurationVoIpDTO;
import es.gossan.alea.felix.rest.dto.CustomerDTO;
import es.gossan.alea.felix.rest.dto.CustomerTechnicalInfoReportDTO;
import es.gossan.alea.felix.rest.dto.DialContextDTO;
import es.gossan.alea.felix.rest.dto.FelixItem;
import es.gossan.alea.felix.rest.dto.ProductPackageGroupDTO;
import es.gossan.alea.felix.rest.dto.ProductPackageTemplateDTO;
import es.gossan.alea.felix.rest.exception.RESTAleaException;
import es.gossan.alea.felix.rest.request.RequestCPEStatus;
import es.gossan.alea.felix.rest.request.RequestCustomer;
import es.gossan.alea.felix.rest.request.RequestCustomerTechnicalInfoReport;
import es.gossan.alea.felix.rest.request.RequestFelixDTO;
import es.gossan.alea.felix.rest.request.RequestHuawei;
import es.gossan.alea.felix.rest.request.RequestPackage;

public interface IFacadeAlea {

    public static final String LANG_ES = "es";
    public static final String LANG_EN = "en";
    public static final String LANG_CA = "ca";

    /**
     * Devuelve todos los clientes
     * 
     * @param request
     *            datos de conexión
     * @return
     * @throws RESTAleaException
     */
    public List<CustomerDTO> listarTodosCliente(RequestCustomer request) throws RESTAleaException;

    /**
     * Obtiene un cliente dado su id
     * 
     * @param request
     *            datos de conexión
     * @param cliente
     *            obligatorio id
     * @return
     * @throws RESTAleaException
     */
    public CustomerDTO obtenerCliente(RequestCustomer request) throws RESTAleaException;

    /**
     * obtienen un cliente dado el id externo (id gossan)
     * 
     * @param request
     *            datos de conexión
     * @param cliente
     *            obligatorio external_id
     * @return
     * @throws RESTAleaException
     */
    public CustomerDTO obtenerClienteExternalID(RequestCustomer request) throws RESTAleaException;

    /**
     * en caso de error en la respuesta en la excpeción va el codigo.
     * 
     * @param request
     *            datos de conexión
     * @param cliente
     *            obligatorio external id
     * @throws RESTAleaException
     */
    public void eliminarExternalID(RequestCustomer request) throws RESTAleaException;

    /**
     * crea un nuevo cliente
     * 
     * @param request
     * @throws RESTAleaException
     */
    public void nuevoCliente(RequestCustomer request) throws RESTAleaException;

    public void actualizarCliente(RequestCustomer request) throws RESTAleaException;

    /**
     * 
     * @param request
     * @return
     * @throws RESTAleaException
     */
    public List<ProductPackageTemplateDTO> obtenerPackagesTemplate(RequestPackage request) throws RESTAleaException;

    /**
     * Devuelve u product package gropup sera obligatorio informar el id de package group.
     * 
     * @param request
     * @return
     * @throws RESTAleaException
     */
    public ProductPackageGroupDTO obtenerPackagesGroup(RequestPackage request) throws RESTAleaException;

    /**
     * obtener todos los producto PackageGroups
     * 
     * @param request
     * @return
     * @throws RESTAleaException
     */
    public List<ProductPackageGroupDTO> obtenerTodosPackagesGroups(RequestPackage request) throws RESTAleaException;

    /**
     * 
     * @param request
     * @throws RESTAleaException
     */
    public void actualizarProductPackageGroup(RequestPackage request) throws RESTAleaException;

    public void addProductPackageGroup(RequestPackage request) throws RESTAleaException;

    /**
     * 
     * @param request
     * @return
     * @throws RESTAleaException
     */
    public List<DialContextDTO> obtenerDialContext(RequestPackage request) throws RESTAleaException;

    void provisionarONT(RequestHuawei request) throws RESTAleaException;

    void desprovisionarONT(RequestHuawei request) throws RESTAleaException;

    void resetONT(RequestHuawei request) throws RESTAleaException;

    void factoryDefaultONT(RequestHuawei request) throws RESTAleaException;

    void registrarCPEenACS(RequestHuawei request) throws RESTAleaException;

    void eliminarCPEenACS(RequestHuawei request) throws RESTAleaException;

    void eliminarPPG(RequestPackage request) throws RESTAleaException;

    List<FelixItem<Integer, String>> obtenerDMTF();

    List<FelixItem<String, String>> obtenerLang(String lang);

    List<FelixItem<Integer, String>> obtenerNoProxy(String lang);

    List<FelixItem<Integer, String>> obtenerNAT(String lang);

    CPEStatusDTO cpeStatus(RequestCPEStatus request) throws RESTAleaException;

    CustomerTechnicalInfoReportDTO customerTechnicalInfoReport(RequestCustomerTechnicalInfoReport request) throws RESTAleaException;

    ConfigurationVoIpDTO obtenerConfiguracionVoIp(RequestFelixDTO request) throws RESTAleaException;
}
