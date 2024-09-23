package es.gossan.alea.felix.rest;

import java.util.Map;
import java.util.TreeMap;

import org.apache.hc.core5.http.ClassicHttpResponse;
import org.apache.hc.core5.http.ContentType;
import org.apache.hc.core5.http.HttpHeaders;
import org.apache.hc.core5.http.Method;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import es.gossan.alea.felix.rest.exception.RESTAleaException;
import es.gossan.helpers.http.GosConnectionException;
import es.gossan.helpers.http.HTTPUtils;

public enum RESTClient {

    // Usado para eliminar un recurso
    delete,
    // Usado para obtener recurso
    get,
    // Usado para actualiza un recurso
    patch,
    // Usado para reemplazar un recurso.
    put,
    // Usado para crear nuevos recursos o para acciones especiales.
    post,
    // Devuelve los verbos HTTP que el servidor soporta para un recurso
    options;

    private static final Logger logger = LoggerFactory.getLogger(RESTClient.class);

    private RESTClient() {
    }

    public ClassicHttpResponse doRequest(String tokenID, String URL) throws RESTAleaException {
        return this.doRequest(tokenID, URL, null);
    }

    public ClassicHttpResponse doRequest(String tokenID, String URL, Object data) throws RESTAleaException {
        try {
            ClassicHttpResponse response = null;

            Map<String, String> header = new TreeMap<>();
            header.putAll(HTTPUtils.client.headerHttpBasicAuth(tokenID, ""));
            header.put(HttpHeaders.ACCEPT, ContentType.APPLICATION_JSON.getMimeType());

            ObjectMapper mapper = new ObjectMapper();
            mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            String dataStr = mapper.writeValueAsString(data);

            switch (this) {
                case patch:
                    if (data != null) {
                        response = HTTPUtils.client.send(Method.PATCH, header, URL, dataStr, ContentType.APPLICATION_JSON);
                    } else {
                        response = HTTPUtils.client.send(Method.PATCH, header, URL, null, null);
                    }
                    break;

                case put:
                    if (data != null) {
                        response = HTTPUtils.client.send(Method.PUT, header, URL, dataStr, ContentType.APPLICATION_JSON);
                    } else {
                        response = HTTPUtils.client.send(Method.PUT, header, URL, null, null);
                    }
                    break;

                case post:
                    response = HTTPUtils.client.send(Method.POST, header, URL, dataStr, ContentType.APPLICATION_JSON);
                    break;

                case delete:
                    response = HTTPUtils.client.send(Method.DELETE, header, URL, null, null);
                    break;

                case get:
                    response = HTTPUtils.client.send(Method.GET, header, URL, null, null);
                    break;

                case options:
                default:
                    throw new UnsupportedOperationException("REST ALEA FELIX: Operación no Válida.");
            }

            RESTResponseCode code = RESTResponseCode.inverse(response.getCode());
            switch (code) {
                // Errores
                case R500:
                case R502:
                case R503:
                case R504:
                case R_DESCONOCIDO:
                    logger.error("REST ALEA FELIX: Error en el cliente ");
                    throw new RESTAleaException(code.getMessage());

                default:
                    logger.debug("REST ALEA FELIX: Respuesta Correcta!");
                    return response;
            }
        } catch (JsonProcessingException | GosConnectionException e) {
            throw new RESTAleaException(e);
        }
    }
}
