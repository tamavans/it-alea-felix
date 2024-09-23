package es.gossan.alea.felix.rest;

import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.hc.core5.http.ClassicHttpResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import es.gossan.alea.felix.rest.dto.CPEStatusDTO;
import es.gossan.alea.felix.rest.dto.ConfigurationVoIpDTO;
import es.gossan.alea.felix.rest.dto.CustomerDTO;
import es.gossan.alea.felix.rest.dto.CustomerTechnicalInfoReportDTO;
import es.gossan.alea.felix.rest.dto.DialContextDTO;
import es.gossan.alea.felix.rest.dto.ErrorDTO;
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

public class FacadeFelix implements IFacadeAlea {

    private static final Logger logger = LoggerFactory.getLogger(FacadeFelix.class);

    public FacadeFelix() {
    }

    /**
     * Validar que llegan los parametros minimos
     * 
     * @param req
     * @throws RESTAleaException
     */
    private void validar(RequestFelixDTO req) throws RESTAleaException {
        if (req == null || req.getToken() == null || req.getUrlBase() == null || req.getToken().trim().length() <= 0
                || req.getUrlBase().trim().length() <= 0) {
            throw new RESTAleaException("Faltan parametros");
        }
    }

    public List<CustomerDTO> listarTodosCliente(RequestCustomer request) throws RESTAleaException {
        List<CustomerDTO> list = null;
        ClassicHttpResponse response = null;

        validar(request);

        response = RESTClient.get.doRequest(request.getToken(), request.getUrlBase() + "/customer");

        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        RESTResponseCode code = RESTResponseCode.inverse(response.getCode());
        switch (code) {
            case R200:
            case R201:
            case R204:
                try {
                    list = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), new TypeReference<List<CustomerDTO>>() {
                    });
                } catch (Exception e) {
                    throw new RESTAleaException(e);
                }
                break;
            default:
                ErrorDTO error = null;
                try {
                    error = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), ErrorDTO.class);
                    request.setError(error);
                } catch (Exception e) {
                    logger.error(e.getMessage(), e);
                }
                throw new RESTAleaException(String.valueOf(code.getCode()));
        }

        return list;
    }

    public CustomerDTO obtenerCliente(RequestCustomer request) throws RESTAleaException {
        CustomerDTO item = null;
        ClassicHttpResponse response = null;

        if (request == null || request.getToken() == null || request.getToken().trim().length() <= 0 || request.getCliente() == null
                || request.getCliente().getId() == null || request.getCliente().getId().trim().length() <= 0) {
            throw new RESTAleaException("Faltan parametros");
        }

        try {
            new URL(request.getCliente().getId());
            try {
                response = RESTClient.get.doRequest(request.getToken(), request.getCliente().getId());
            } catch (Exception e) {
                throw new RESTAleaException(e);
            }
        } catch (Exception e1) {
            try {
                response = RESTClient.get.doRequest(request.getToken(), request.getUrlBase() + "/customer/" + request.getCliente().getId());
            } catch (Exception e) {
                throw new RESTAleaException(e);
            }
        }

        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        RESTResponseCode code = RESTResponseCode.inverse(response.getCode());
        switch (code) {
            case R200:
            case R201:
            case R204:
                try {
                    item = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), CustomerDTO.class);
                } catch (Exception e) {
                    throw new RESTAleaException(e);
                }
                break;

            case R404:
                item = null;
                break;
            default:
                ErrorDTO error = null;
                try {
                    error = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), ErrorDTO.class);
                    request.setError(error);
                } catch (Exception e) {
                    logger.error(e.getMessage(), e);
                }
                throw new RESTAleaException(String.valueOf(code.getCode()));
        }

        return item;
    }

    public CustomerDTO obtenerClienteExternalID(RequestCustomer request) throws RESTAleaException {
        CustomerDTO item = null;
        ClassicHttpResponse response = null;

        // validaciones genericas
        validar(request);
        // validamos que llege el parametro.
        if (request.getCliente() == null || request.getCliente().getExternal_id() == null
                || request.getCliente().getExternal_id().trim().length() <= 0) {
            throw new RESTAleaException("Faltan parametros");
        }

        try {
            response = RESTClient.get.doRequest(request.getToken(), request.getUrlBase() + "/customer?external_id="
                    + URLEncoder.encode(request.getCliente().getExternal_id(), StandardCharsets.UTF_8.toString()));
        } catch (Exception e) {
            throw new RESTAleaException(e);
        }

        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        RESTResponseCode code = RESTResponseCode.inverse(response.getCode());
        switch (code) {
            case R200:
            case R201:
            case R204:
                try {
                    item = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), CustomerDTO.class);
                } catch (Exception e) {
                    throw new RESTAleaException(e);
                }
                break;
            case R404:
                item = null;
                break;
            default:
                ErrorDTO error = null;
                try {
                    error = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), ErrorDTO.class);
                    request.setError(error);
                } catch (Exception e) {
                    logger.error(e.getMessage(), e);
                }
                throw new RESTAleaException(String.valueOf(code.getCode()));
        }

        return item;
    }

    /**
     * en caso de error en la respuesta en la excpeción va el codigo.
     * 
     * @param request
     * 
     * @param cliente
     * 
     * @throws RESTAleaException
     */
    public void eliminarExternalID(RequestCustomer request) throws RESTAleaException {
        CustomerDTO item = null;
        ClassicHttpResponse response = null;

        try {
            item = obtenerClienteExternalID(request);
            if (item == null || StringUtils.isBlank(item.getId())) {
                throw new RESTAleaException("Registro no encontrado en FELIX");
            }
            response = RESTClient.delete.doRequest(request.getToken(), item.getId());
        } catch (Exception e) {
            throw new RESTAleaException(e);
        }

        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        RESTResponseCode code = RESTResponseCode.inverse(response.getCode());
        switch (code) {
            case R200:
            case R201:
            case R204:
                break;
            default:
                ErrorDTO error = null;
                try {
                    error = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), ErrorDTO.class);
                    request.setError(error);
                } catch (Exception e) {
                    logger.error(e.getMessage(), e);
                }
                throw new RESTAleaException(String.valueOf(code.getCode()));
        }
    }

    public void nuevoCliente(RequestCustomer request) throws RESTAleaException {
        ClassicHttpResponse response = null;

        try {
            if (!StringUtils.isBlank(request.getClienteNew().getAddress()))
                request.getClienteNew().setAddress(StringUtils.replace(request.getClienteNew().getAddress(), "\n", ""));
            response = RESTClient.post.doRequest(request.getToken(), request.getUrlBase() + "/customer", request.getClienteNew());
        } catch (Exception e) {
            throw new RESTAleaException(e);
        }

        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        RESTResponseCode code = RESTResponseCode.inverse(response.getCode());
        switch (code) {
            case R200:
            case R201:
            case R204:
                break;
            default:
                ErrorDTO error = null;
                try {
                    error = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), ErrorDTO.class);
                    request.setError(error);
                } catch (Exception e) {
                    logger.error(e.getMessage(), e);
                }
                throw new RESTAleaException(String.valueOf(code.getCode()));
        }
    }

    public void actualizarCliente(RequestCustomer request) throws RESTAleaException {
        ClassicHttpResponse response = null;
        CustomerDTO cliente = null;
        validar(request);

        try {
            if (request.getCliente() == null
                    || (StringUtils.isBlank(request.getCliente().getId()) && StringUtils.isBlank(request.getCliente().getExternal_id()))) {
                throw new RESTAleaException("Faltan parametros");
            }
            if (StringUtils.isBlank(request.getCliente().getId())) {
                cliente = obtenerClienteExternalID(request);
            } else {
                cliente = request.getCliente();
            }
            if (!StringUtils.isBlank(request.getClienteUpdate().getAddress()))
                request.getClienteUpdate().setAddress(StringUtils.replace(request.getClienteUpdate().getAddress(), "\n", ""));

            response = RESTClient.patch.doRequest(request.getToken(), cliente.getId(), request.getClienteUpdate());
        } catch (Exception e) {
            throw new RESTAleaException(e);
        }

        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        RESTResponseCode code = RESTResponseCode.inverse(response.getCode());
        switch (code) {
            case R200:
            case R201:
            case R204:
                break;
            default:
                ErrorDTO error = null;
                try {
                    error = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), ErrorDTO.class);
                    request.setError(error);
                } catch (Exception e) {
                    logger.error(e.getMessage(), e);
                }
                throw new RESTAleaException(String.valueOf(code.getCode()));
        }
    }

    public List<ProductPackageTemplateDTO> obtenerPackagesTemplate(RequestPackage request) throws RESTAleaException {
        List<ProductPackageTemplateDTO> list = null;
        ClassicHttpResponse response = null;

        validar(request);

        response = RESTClient.get.doRequest(request.getToken(), request.getUrlBase() + "/product_package_template");

        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        RESTResponseCode code = RESTResponseCode.inverse(response.getCode());
        switch (code) {
            case R200:
            case R201:
            case R204:
                try {
                    // mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
                    list = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()),
                            new TypeReference<List<ProductPackageTemplateDTO>>() {
                            });
                } catch (Exception e) {
                    throw new RESTAleaException(e);
                }
                break;
            default:
                ErrorDTO error = null;
                try {
                    error = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), ErrorDTO.class);
                    request.setError(error);
                } catch (Exception e) {
                    logger.error(e.getMessage(), e);
                }
                throw new RESTAleaException(String.valueOf(code.getCode()));
        }
        return list;
    }

    public ConfigurationVoIpDTO obtenerConfiguracionVoIp(RequestFelixDTO request) throws RESTAleaException {
        ClassicHttpResponse response = null;

        validar(request);

        response = RESTClient.get.doRequest(request.getToken(), request.getUrlBase() + "/configuration/voip");

        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        RESTResponseCode code = RESTResponseCode.inverse(response.getCode());
        switch (code) {
            case R200:
            case R201:
            case R204:
                try {
                    return mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), new TypeReference<ConfigurationVoIpDTO>() {
                    });
                } catch (Exception e) {
                    throw new RESTAleaException(e);
                }
            default:
                ErrorDTO error = null;
                try {
                    error = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), ErrorDTO.class);
                    request.setError(error);
                } catch (Exception e) {
                    logger.error(e.getMessage(), e);
                }
                throw new RESTAleaException(String.valueOf(code.getCode()));
        }
    }

    public List<ProductPackageGroupDTO> obtenerTodosPackagesGroups(RequestPackage request) throws RESTAleaException {
        List<ProductPackageGroupDTO> list = null;
        ClassicHttpResponse response = null;

        validar(request);

        response = RESTClient.get.doRequest(request.getToken(), request.getUrlBase() + "/product_package_group");

        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        RESTResponseCode code = RESTResponseCode.inverse(response.getCode());
        switch (code) {
            case R200:
            case R201:
            case R204:
                try {
                    // mapper.setVisibility(JsonMethod.FIELD, Visibility.ANY);
                    // mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
                    list = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()),
                            new TypeReference<List<ProductPackageGroupDTO>>() {
                            });
                } catch (Exception e) {
                    throw new RESTAleaException(e);
                }

                break;
            default:
                ErrorDTO error = null;
                try {
                    error = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), ErrorDTO.class);
                    request.setError(error);
                } catch (Exception e) {
                    logger.error(e.getMessage(), e);
                }
                throw new RESTAleaException(String.valueOf(code.getCode()));
        }

        return list;
    }

    /**
     * Busca un packageGroup
     * 
     * @param request
     * @return
     * @throws RESTAleaException
     */
    public ProductPackageGroupDTO obtenerPackagesGroup(RequestPackage request) throws RESTAleaException {
        ProductPackageGroupDTO item = null;
        ClassicHttpResponse response = null;
        boolean idCompleto = false;

        validar(request);

        if (request.getProductPacakgeGroup() == null || StringUtils.isBlank(request.getProductPacakgeGroup().getId())) {
            throw new RESTAleaException("Faltan parametros");
        }

        try {
            new URL(request.getProductPacakgeGroup().getId());
            idCompleto = true;
        } catch (Exception e1) {
            idCompleto = false;
        }

        if (!idCompleto) {
            response = RESTClient.get.doRequest(request.getToken(),
                    request.getUrlBase() + "/product_package_group/" + String.valueOf(request.getProductPacakgeGroup().getId()));
        } else {
            response = RESTClient.get.doRequest(request.getToken(), request.getProductPacakgeGroup().getId());
        }

        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        RESTResponseCode code = RESTResponseCode.inverse(response.getCode());
        switch (code) {
            case R200:
            case R201:
            case R204:
                // mapper.setVisibility(JsonMethod.FIELD, Visibility.ANY);
                try {
                    item = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), ProductPackageGroupDTO.class);
                } catch (Exception e) {
                    throw new RESTAleaException(e);
                }
                break;
            default:
                ErrorDTO error = null;
                try {
                    error = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), ErrorDTO.class);
                    request.setError(error);
                } catch (Exception e) {
                    logger.error(e.getMessage(), e);
                }
                throw new RESTAleaException(String.valueOf(code.getCode()));
        }

        return item;
    }

    @Override
    public void addProductPackageGroup(RequestPackage request) throws RESTAleaException {
        ClassicHttpResponse response = null;
        validar(request);

        if (StringUtils.isBlank(request.getCustomerID()) || request.getPpGroupUpdate() == null) {
            throw new RESTAleaException("Faltan parametros");
        }
        try {

            // todo: esto debe ser temporal
            validarMacLimitPPG(request);
            response = RESTClient.post.doRequest(request.getToken(),
                    request.getUrlBase() + "/customer/" + request.getCustomerID() + "/product_package_group", request.getPpGroupUpdate());
        } catch (Exception e) {
            throw new RESTAleaException(e);
        }

        RESTResponseCode code = RESTResponseCode.inverse(response.getCode());
        switch (code) {
            case R200:
            case R201:
            case R204:
                break;
            default:
                ObjectMapper mapper = new ObjectMapper();
                mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

                ErrorDTO error = null;
                try {
                    error = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), ErrorDTO.class);
                    request.setError(error);
                } catch (Exception e) {
                    logger.error(e.getMessage(), e);
                }
                throw new RESTAleaException(String.valueOf(code.getCode()));
        }
    }

    public void actualizarProductPackageGroup(RequestPackage request) throws RESTAleaException {
        ClassicHttpResponse response = null;
        validar(request);

        if (request.getProductPacakgeGroup() == null || StringUtils.isBlank(request.getProductPacakgeGroup().getId())
                || request.getPpGroupUpdate() == null) {
            throw new RESTAleaException("Faltan parametros");
        }
        try {
            // todo: esto debe ser temporal
            validarMacLimitPPG(request);
            response = RESTClient.put.doRequest(request.getToken(), request.getProductPacakgeGroup().getId(), request.getPpGroupUpdate());
        } catch (Exception e) {
            throw new RESTAleaException(e);
        }

        RESTResponseCode code = RESTResponseCode.inverse(response.getCode());
        switch (code) {
            case R200:
            case R201:
            case R204:
                break;
            default:
                ObjectMapper mapper = new ObjectMapper();
                mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

                ErrorDTO error = null;
                try {
                    error = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), ErrorDTO.class);
                    request.setError(error);
                } catch (Exception e) {
                    logger.error(e.getMessage(), e);
                }
                throw new RESTAleaException(String.valueOf(code.getCode()));
        }
    }

    private void validarMacLimitPPG(RequestPackage request) {
        try {
            if (request.getPpGroupUpdate() != null && request.getPpGroupUpdate().getTechnical_data() != null
                    && request.getPpGroupUpdate().getTechnical_data().getHuawei_gpon() != null
                    && (StringUtils.isBlank(request.getPpGroupUpdate().getTechnical_data().getHuawei_gpon().getMac_limit())
                            || Integer.parseInt(
                                    request.getPpGroupUpdate().getTechnical_data().getHuawei_gpon().getMac_limit()) > FelixUtilsEnum.MAX_MAC_LIMIT
                            || Integer.parseInt(
                                    request.getPpGroupUpdate().getTechnical_data().getHuawei_gpon().getMac_limit()) < FelixUtilsEnum.MIN_MAC_LIMIT)) {
                request.getPpGroupUpdate().getTechnical_data().getHuawei_gpon().setMac_limit(FelixUtilsEnum.DEFAULT_MAC_LIMIT);
            }
        } catch (Exception ex) {
            request.getPpGroupUpdate().getTechnical_data().getHuawei_gpon().setMac_limit(FelixUtilsEnum.DEFAULT_MAC_LIMIT);
        }
    }

    public List<DialContextDTO> obtenerDialContext(RequestPackage request) throws RESTAleaException {
        List<DialContextDTO> list = null;
        ClassicHttpResponse response = null;

        validar(request);

        response = RESTClient.get.doRequest(request.getToken(), request.getUrlBase() + "/dial_context");

        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        RESTResponseCode code = RESTResponseCode.inverse(response.getCode());
        switch (code) {
            case R200:
            case R201:
            case R204:
                try {
                    list = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), new TypeReference<List<DialContextDTO>>() {
                    });
                } catch (Exception e) {
                    throw new RESTAleaException(e);
                }
                break;
            default:
                ErrorDTO error = null;
                try {
                    error = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), ErrorDTO.class);
                    request.setError(error);
                } catch (Exception e) {
                    logger.error(e.getMessage(), e);
                }
                throw new RESTAleaException(String.valueOf(code.getCode()));
        }

        return list;
    }

    public void provisionarONT(RequestHuawei request) throws RESTAleaException {
        ClassicHttpResponse response = null;
        validar(request);

        if (request.getOnt() == null || StringUtils.isBlank(request.getOnt().getSerial_number())) {
            throw new RESTAleaException("Faltan parametros");
        }
        try {
            response = RESTClient.put.doRequest(request.getToken(),
                    request.getUrlBase() + "/ont/" + String.valueOf(request.getOnt().getSerial_number()), request.getOnt());
        } catch (Exception e) {
            throw new RESTAleaException(e);
        }

        RESTResponseCode code = RESTResponseCode.inverse(response.getCode());
        switch (code) {
            case R200:
            case R201:
            case R204:
                break;
            default:
                ObjectMapper mapper = new ObjectMapper();
                mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

                ErrorDTO error = null;
                try {
                    error = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), ErrorDTO.class);
                    request.setError(error);
                } catch (Exception e) {
                    logger.error(e.getMessage(), e);
                }
                throw new RESTAleaException(String.valueOf(code.getCode()));
        }
    }

    /**
     * en caso de error en la respuesta en la excpeción va el codigo.
     * 
     * @param request
     * 
     * @param cliente
     * 
     * @throws RESTAleaException
     */
    public void desprovisionarONT(RequestHuawei request) throws RESTAleaException {
        ClassicHttpResponse response = null;

        try {
            response = RESTClient.delete.doRequest(request.getToken(),
                    request.getUrlBase() + "/ont/" + String.valueOf(request.getOnt().getSerial_number()));
        } catch (Exception e) {
            throw new RESTAleaException(e);
        }

        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        RESTResponseCode code = RESTResponseCode.inverse(response.getCode());
        switch (code) {
            case R200:
            case R201:
            case R204:
                break;
            default:
                ErrorDTO error = null;
                try {
                    error = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), ErrorDTO.class);
                    request.setError(error);
                } catch (Exception e) {
                    logger.error(e.getMessage(), e);
                }
                throw new RESTAleaException(String.valueOf(code.getCode()));
        }
    }

    public void resetONT(RequestHuawei request) throws RESTAleaException {
        ClassicHttpResponse response = null;
        validar(request);

        if (request.getOnt() == null || StringUtils.isBlank(request.getOnt().getSerial_number())) {
            throw new RESTAleaException("Faltan parametros");
        }
        try {
            response = RESTClient.post.doRequest(request.getToken(),
                    request.getUrlBase() + "/reset_ont/" + String.valueOf(request.getOnt().getSerial_number()));
        } catch (Exception e) {
            throw new RESTAleaException(e);
        }

        RESTResponseCode code = RESTResponseCode.inverse(response.getCode());
        switch (code) {
            case R200:
            case R201:
            case R204:
                break;
            default:
                ObjectMapper mapper = new ObjectMapper();
                mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

                ErrorDTO error = null;
                try {
                    error = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), ErrorDTO.class);
                    request.setError(error);
                } catch (Exception e) {
                    logger.error(e.getMessage(), e);
                }
                throw new RESTAleaException(String.valueOf(code.getCode()));
        }
    }

    public void factoryDefaultONT(RequestHuawei request) throws RESTAleaException {
        ClassicHttpResponse response = null;
        validar(request);

        if (request.getOnt() == null || StringUtils.isBlank(request.getOnt().getSerial_number())) {
            throw new RESTAleaException("Faltan parametros");
        }
        try {
            response = RESTClient.post.doRequest(request.getToken(),
                    request.getUrlBase() + "/factory_default_ont/" + String.valueOf(request.getOnt().getSerial_number()));
        } catch (Exception e) {
            throw new RESTAleaException(e);
        }

        RESTResponseCode code = RESTResponseCode.inverse(response.getCode());
        switch (code) {
            case R200:
            case R201:
            case R204:
                break;
            default:
                ObjectMapper mapper = new ObjectMapper();
                mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

                ErrorDTO error = null;
                try {
                    error = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), ErrorDTO.class);
                    request.setError(error);
                } catch (Exception e) {
                    logger.error(e.getMessage(), e);
                }
                throw new RESTAleaException(String.valueOf(code.getCode()));
        }
    }

    public void registrarCPEenACS(RequestHuawei request) throws RESTAleaException {
        ClassicHttpResponse response = null;

        if (request.getCpeDTO() == null || request.getCpeDTO().getHuawei_gpon() == null
                || StringUtils.isBlank(request.getCpeDTO().getHuawei_gpon().getCpe_id())) {
            throw new RESTAleaException("Faltan parametros");
        }
        try {
            response = RESTClient.put.doRequest(request.getToken(), request.getUrlBase() + "/cpe/" + request.getCpeDTO().getHuawei_gpon().getCpe_id(),
                    request.getCpeDTO());
        } catch (Exception e) {
            throw new RESTAleaException(e);
        }

        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        RESTResponseCode code = RESTResponseCode.inverse(response.getCode());
        switch (code) {
            case R200:
            case R201:
            case R204:
                break;
            default:
                ErrorDTO error = null;
                try {
                    error = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), ErrorDTO.class);
                    request.setError(error);
                } catch (Exception e) {
                    logger.error(e.getMessage(), e);
                }
                throw new RESTAleaException(String.valueOf(code.getCode()));
        }
    }

    public void eliminarCPEenACS(RequestHuawei request) throws RESTAleaException {
        ClassicHttpResponse response = null;

        if (request.getCpeDTO() == null || request.getCpeDTO().getHuawei_gpon() == null
                || StringUtils.isBlank(request.getCpeDTO().getHuawei_gpon().getCpe_id())) {
            throw new RESTAleaException("Faltan parametros");
        }
        try {
            response = RESTClient.delete.doRequest(request.getToken(),
                    request.getUrlBase() + "/cpe/" + request.getCpeDTO().getHuawei_gpon().getCpe_id());
        } catch (Exception e) {
            throw new RESTAleaException(e);
        }

        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        RESTResponseCode code = RESTResponseCode.inverse(response.getCode());
        switch (code) {
            case R200:
            case R201:
            case R204:
                break;
            default:
                ErrorDTO error = null;
                try {
                    error = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), ErrorDTO.class);
                    request.setError(error);
                } catch (Exception e) {
                    logger.error(e.getMessage(), e);
                }
                throw new RESTAleaException(String.valueOf(code.getCode()));
        }
    }

    public void eliminarPPG(RequestPackage request) throws RESTAleaException {
        ClassicHttpResponse response = null;

        if (request.getProductPacakge() == null || StringUtils.isBlank(request.getProductPacakge().getId())) {
            throw new RESTAleaException("Faltan parametros");
        }

        try {
            response = RESTClient.delete.doRequest(request.getToken(),
                    request.getUrlBase() + "/product_package_group/" + request.getProductPacakge().getId());
        } catch (Exception e) {
            throw new RESTAleaException(e);
        }

        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        RESTResponseCode code = RESTResponseCode.inverse(response.getCode());
        switch (code) {
            case R200:
            case R201:
            case R204:
                break;
            default:
                ErrorDTO error = null;
                try {
                    error = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), ErrorDTO.class);
                    request.setError(error);
                } catch (Exception e) {
                    logger.error(e.getMessage(), e);
                }
                throw new RESTAleaException(String.valueOf(code.getCode()));
        }
    }

    public List<FelixItem<Integer, String>> obtenerDMTF() {
        List<FelixItem<Integer, String>> list = new ArrayList<>();
        list.add(new FelixItem<Integer, String>(1, "INBAND"));
        list.add(new FelixItem<Integer, String>(2, "RFC2833"));
        return list;
    }

    public List<FelixItem<String, String>> obtenerLang(String lang) {
        List<FelixItem<String, String>> list = new ArrayList<>();
        list.add(new FelixItem<String, String>("es", "Español"));
        list.add(new FelixItem<String, String>("ca", "Catalán"));
        list.add(new FelixItem<String, String>("en", "Inglés"));
        list.add(new FelixItem<String, String>("fr", "Francés"));
        list.add(new FelixItem<String, String>("de", "Alemán (sólo voicemail)"));
        return list;
    }

    public List<FelixItem<Integer, String>> obtenerNoProxy(String lang) {
        List<FelixItem<Integer, String>> list = new ArrayList<>();
        list.add(new FelixItem<Integer, String>(1, "Sí"));
        list.add(new FelixItem<Integer, String>(2, "No"));
        return list;
    }

    public List<FelixItem<Integer, String>> obtenerNAT(String lang) {
        List<FelixItem<Integer, String>> list = new ArrayList<>();
        list.add(new FelixItem<Integer, String>(1, "Sí"));
        list.add(new FelixItem<Integer, String>(2, "No"));
        return list;
    }

    public CPEStatusDTO cpeStatus(RequestCPEStatus request) throws RESTAleaException {
        CPEStatusDTO status = null;
        ClassicHttpResponse response = null;

        // validaciones genericas
        validar(request);

        // validamos que llege el parametro.
        if (request.getSerialNumber() == null) {
            throw new RESTAleaException("Faltan parametros");
        }

        try {
            response = RESTClient.get.doRequest(request.getToken(), request.getUrlBase() + "/cpe_status/" + request.getSerialNumber());
        } catch (Exception e) {
            throw new RESTAleaException(e);
        }

        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        RESTResponseCode code = RESTResponseCode.inverse(response.getCode());
        switch (code) {
            case R200:
            case R201:
            case R204:
                try {
                    status = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), CPEStatusDTO.class);
                } catch (Exception e) {
                    throw new RESTAleaException(e);
                }
                break;
            case R404:
                status = null;
                break;
            default:
                ErrorDTO error = null;
                try {
                    error = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), ErrorDTO.class);
                    request.setError(error);
                } catch (Exception e) {
                    logger.error(e.getMessage(), e);
                }
                throw new RESTAleaException(String.valueOf(code.getCode()));
        }

        return status;
    }

    public CustomerTechnicalInfoReportDTO customerTechnicalInfoReport(RequestCustomerTechnicalInfoReport request) throws RESTAleaException {
        CustomerTechnicalInfoReportDTO report = null;
        ClassicHttpResponse response = null;

        // validaciones genericas
        validar(request);

        // validamos que llege el parametro.
        if (request.getSerialNumber() == null) {
            throw new RESTAleaException("Faltan parametros");
        }

        try {
            response = RESTClient.get.doRequest(request.getToken(),
                    request.getUrlBase() + "/customer_technical_info_report?cpe_id=" + request.getSerialNumber());
        } catch (Exception e) {
            throw new RESTAleaException(e);
        }

        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        RESTResponseCode code = RESTResponseCode.inverse(response.getCode());
        switch (code) {
            case R200:
            case R201:
            case R204:
                try {
                    report = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), CustomerTechnicalInfoReportDTO.class);
                } catch (Exception e) {
                    throw new RESTAleaException(e);
                }
                break;
            case R404:
                report = null;
                break;
            default:
                ErrorDTO error = null;
                try {
                    error = mapper.readValue(IOUtils.toByteArray(response.getEntity().getContent()), ErrorDTO.class);
                    request.setError(error);
                } catch (Exception e) {
                    logger.error(e.getMessage(), e);
                }
                throw new RESTAleaException(String.valueOf(code.getCode()));
        }

        return report;
    }
}
