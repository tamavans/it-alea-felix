package es.gossan.alea.felix.rest;

import java.security.SecureRandom;
import java.security.cert.CertificateException;

import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import javax.ws.rs.core.MediaType;

import org.apache.commons.lang3.StringUtils;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.impl.conn.SingleClientConnManager;
import org.apache.log4j.Logger;

import com.sun.jersey.api.client.Client;
import com.sun.jersey.api.client.ClientResponse;
import com.sun.jersey.api.client.WebResource;
import com.sun.jersey.api.client.WebResource.Builder;
import com.sun.jersey.api.client.config.ClientConfig;
import com.sun.jersey.api.client.filter.HTTPBasicAuthFilter;
import com.sun.jersey.api.client.filter.LoggingFilter;
import com.sun.jersey.api.json.JSONConfiguration;
import com.sun.jersey.client.apache4.ApacheHttpClient4;
import com.sun.jersey.client.apache4.config.ApacheHttpClient4Config;
import com.sun.jersey.client.apache4.config.DefaultApacheHttpClient4Config;

import es.gossan.alea.felix.rest.exception.RESTAleaException;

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

    private static final Logger logger = Logger.getLogger(RESTClient.class);

    private RESTClient() {
    }

    public ClientResponse doRequest(String tokenID, String URL) throws RESTAleaException {
        return this.doRequest(tokenID, URL, null);
    }

    public ClientResponse doRequest(String tokenID, String URL, Object data) throws RESTAleaException {
        ClientConfig clientConfig = new DefaultApacheHttpClient4Config();
        clientConfig.getFeatures().put(JSONConfiguration.FEATURE_POJO_MAPPING, Boolean.TRUE);
        // no es necesario con apache client
        // clientConfig.getProperties().put(URLConnectionClientHandlerCC.PROPERTY_HTTP_URL_CONNECTION_SET_METHOD_WORKAROUND, true);

        if (StringUtils.startsWithIgnoreCase(URL, "https")) {
            ClientConnectionManager cnm = null;
            try {
                cnm = getConnectionManager(Integer.parseInt(StringUtils.substringsBetween(URL, ":", "/")[1]));
            } catch (Exception e) {
                cnm = null;
            }
            if (cnm != null) {
                clientConfig.getProperties().put(ApacheHttpClient4Config.PROPERTY_CONNECTION_MANAGER, cnm);
            }
        }

        Client client = ApacheHttpClient4.create(clientConfig);

        ClientResponse response = null;
        WebResource webResource = null;
        Builder build = null;

        webResource = client.resource(URL);
        // if (logger.isDebugEnabled()) {
        logger.debug(
                "REST ALEA FELIX: ######################################################## Logger activo #######################################################");
        // if (logger.isDebugEnabled())
        client.addFilter(new LoggingFilter());
        // }
        client.addFilter(new HTTPBasicAuthFilter(tokenID, ""));
        logger.debug("REST ALEA FELIX: Enviando peticion...");
        build = webResource.accept(MediaType.APPLICATION_JSON_TYPE);

        switch (this) {
            case patch:
                build.type(MediaType.APPLICATION_JSON_TYPE);
                if (data != null) {
                    response = build.method("PATCH", ClientResponse.class, data);
                } else {
                    response = build.method("PATCH", ClientResponse.class);
                }
                break;

            case put:
                build.type(MediaType.APPLICATION_JSON_TYPE);
                if (data != null) {
                    response = build.put(ClientResponse.class, data);
                } else {
                    response = build.put(ClientResponse.class);
                }
                break;

            case post:
                build.type(MediaType.APPLICATION_JSON_TYPE);
                // (Entity.entity(form,MediaType.APPLICATION_FORM_URLENCODED_TYPE),ClientResponse.class)
                response = build.post(ClientResponse.class, data);
                break;

            case delete:
                response = build.delete(ClientResponse.class);
                break;

            case get:
                response = build.get(ClientResponse.class);
                break;

            case options:
            default:
                throw new UnsupportedOperationException("REST ALEA FELIX: Operación no Válida.");
        }

        RESTResponseCode code = RESTResponseCode.inverse(response.getStatus());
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
    }

    public ClientConnectionManager getConnectionManager(int port) throws Exception {
        SSLContext sslContext;
        sslContext = SSLContext.getInstance("SSL");

        // set up a TrustManager that trusts everything
        sslContext.init(null, new TrustManager[] { new X509TrustManager() {

            @Override
            public void checkClientTrusted(java.security.cert.X509Certificate[] chain, String authType) throws CertificateException {
            }

            @Override
            public void checkServerTrusted(java.security.cert.X509Certificate[] chain, String authType) throws CertificateException {
            }

            @Override
            public java.security.cert.X509Certificate[] getAcceptedIssuers() {
                return null;
            }

        } }, new SecureRandom());

        SSLSocketFactory sf = new SSLSocketFactory(sslContext, SSLSocketFactory.ALLOW_ALL_HOSTNAME_VERIFIER);

        Scheme httpsScheme = new Scheme("https", port, sf);
        SchemeRegistry schemeRegistry = new SchemeRegistry();
        schemeRegistry.register(httpsScheme);

        return new SingleClientConnManager(schemeRegistry);

    }
}
