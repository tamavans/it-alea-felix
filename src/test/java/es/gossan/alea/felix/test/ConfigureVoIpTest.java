package es.gossan.alea.felix.test;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.io.IOException;

import org.junit.Test;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import es.gossan.alea.felix.rest.FacadeFelix;
import es.gossan.alea.felix.rest.dto.ConfigurationVoIpDTO;
import es.gossan.alea.felix.rest.exception.RESTAleaException;
import es.gossan.alea.felix.rest.request.RequestFelixDTO;

public class ConfigureVoIpTest {

    @Test
    public void shouldgetNivisngObjectFromString() throws IOException {
        String responseServer = " {\"nivisng\": {\"dial_contexts\": [{\"id\": \"11\", \"name\": \"Normal\"}, {\"id\": \"12\", \"name\": \"con-80x-mayor-1Euro\"}, \n"
                + "                                       {\"id\": \"13\", \"name\": \"Impagado\"}, {\"id\": \"14\", \"name\": \"Sin-80X-90X\"},\n"
                + "                                       {\"id\": \"15\", \"name\": \"Sin-premium-con-901-902\"}, \n"
                + "                                       {\"id\": \"16\", \"name\": \"Sin-Internacional\"}, \n"
                + "                                       {\"id\": \"17\", \"name\": \"Sin-Movil-ni-Internacional\"}, \n"
                + "                                       {\"id\": \"18\", \"name\": \"Sin-Moviles\"}, \n"
                + "                                       {\"id\": \"19\", \"name\": \"Solo Tarifa Plana\"}, \n"
                + "                                       {\"id\": \"20\", \"name\": \"Tarifa Plana + 901 y 902\"}], \n"
                + "            \"sip_domains\": [\"ikconecta.voz.avatel.es\", \"inger.voz.avatel.es\", \"voz.avatel.es\"], \n"
                + "            \"rtp_interfaces\": [{\"default_value\": true, \"value\": null, \"label\": \"default\"}, \n"
                + "                               {\"default_value\": false, \"value\": \"ext\", \"label\": \"ext\"}, \n"
                + "                               {\"default_value\": false, \"value\": \"int\", \"label\": \"int\"}]}}\n" + "\n" + "";

        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        ConfigurationVoIpDTO configure = mapper.readValue(responseServer, new TypeReference<ConfigurationVoIpDTO>() {
        });

        assertNotNull(configure);
        assertNotNull(configure.getNivisng());

        assertNotNull(configure.getNivisng().getDial_contexts());
        assertNotNull(configure.getNivisng().getRtp_interfaces());
        assertNotNull(configure.getNivisng().getSip_domains());

        assertTrue(!configure.getNivisng().getDial_contexts().isEmpty());
        assertTrue(!configure.getNivisng().getRtp_interfaces().isEmpty());
        assertTrue(!configure.getNivisng().getSip_domains().isEmpty());
    }

    public void remoteTest() throws RESTAleaException {

        FacadeFelix facadeFelix = new FacadeFelix();
        ConfigurationVoIpDTO configVoip = facadeFelix.obtenerConfiguracionVoIp(new RequestFelixDTO("token", "url") {
        });
        assertNotNull(configVoip);
        assertNotNull(configVoip.getNivisng());
        assertNotNull(configVoip.getNivisng().getSip_domains());
    }
}
