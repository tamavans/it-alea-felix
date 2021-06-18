package es.gossan.alea.felix.test;

import java.util.ArrayList;
import java.util.List;

import junit.framework.Assert;

import org.junit.Before;
import org.junit.Test;

import es.gossan.alea.felix.rest.FacadeFelix;
import es.gossan.alea.felix.rest.IFacadeAlea;
import es.gossan.alea.felix.rest.dto.CustomerDTO;
import es.gossan.alea.felix.rest.dto.CustomerNewDTO;
import es.gossan.alea.felix.rest.dto.CustomerUPDTO;
import es.gossan.alea.felix.rest.dto.GPONDTO;
import es.gossan.alea.felix.rest.dto.LineDTO;
import es.gossan.alea.felix.rest.dto.TechnicalDataDTO;
import es.gossan.alea.felix.rest.exception.RESTAleaException;
import es.gossan.alea.felix.rest.request.RequestCustomer;

public class CustomerTest {

    private String TOKEN_ID;
    private String URL;
    private IFacadeAlea facadeAlea = null;
    private RequestCustomer rc = new RequestCustomer();

    public CustomerTest() {
    }

    @Before
    public void init() {
        facadeAlea = new FacadeFelix();
        TOKEN_ID = "4726d39d92ea4021e4cf3c42f9ceaf0e";
        URL = "https://gos-flx1.alea-soluciones.com:9199/gos";
        rc.setToken(TOKEN_ID);
        rc.setUrlBase(URL);
    }

    @Test
    public void t001ObtenerTodos() {

        List<CustomerDTO> list = null;
        try {
            list = facadeAlea.listarTodosCliente(rc);
            Assert.assertNotNull(list);
            Assert.assertTrue(!list.isEmpty());
        } catch (RESTAleaException e) {
            e.printStackTrace();
            Assert.assertFalse(rc.getError().getMessage(), true);
        }
    }

    @Test
    public void t002ObtenerPorExternalID() {
        CustomerDTO item = null;
        try {
            rc.setCliente(new CustomerDTO());
            rc.getCliente().setExternal_id("test");
            item = facadeAlea.obtenerClienteExternalID(rc);
            rc.setCliente(null);
            Assert.assertNotNull(item);
            Assert.assertNotNull(item.getExternal_id());
        } catch (RESTAleaException e) {
            e.printStackTrace();
            Assert.assertFalse(rc.getError().getMessage(), true);
        }
    }

    @Test
    public void t003CrearCliente() {
        try {
            rc.setClienteNew(new CustomerNewDTO());
            rc.getClienteNew().setExternal_id("gossanNew");
            rc.getClienteNew().setName("Gossan nombre");
            rc.getClienteNew().setSurname("Gossan surname");
            rc.getClienteNew().setAddress("Gossan address");
            rc.getClienteNew().setContact_phone(null);

            rc.getClienteNew().setProduct_package_templates_ids(new ArrayList<Integer>());
            rc.getClienteNew().getProduct_package_templates_ids().add(1);
            rc.getClienteNew().getProduct_package_templates_ids().add(5);
            rc.getClienteNew().setProduct_package_group_notes("notas...");

            rc.getClienteNew().setTechnical_data(new TechnicalDataDTO());
            rc.getClienteNew().getTechnical_data().setHuawei_gpon(new GPONDTO());
            rc.getClienteNew().getTechnical_data().getHuawei_gpon().setSerial_number("133324442342342332");
            rc.getClienteNew().getTechnical_data().getHuawei_gpon().setWifi_password_active(false);
            rc.getClienteNew().getTechnical_data().setVoip(new ArrayList<LineDTO>());

            LineDTO voip = new LineDTO();
            voip.setCli("1231109876");
            voip.setDial_context("6");
            voip.setMailbox_active(false);
            voip.setPbx_extension(false);
            voip.setHide_caller(false);

            rc.getClienteNew().getTechnical_data().getVoip().add(voip);

            facadeAlea.nuevoCliente(rc);
        } catch (RESTAleaException e) {
            e.printStackTrace();
            Assert.assertFalse(rc.getError().getMessage(), true);
        }
    }

    @Test
    public void t004EliminarCliente() {
        try {
            rc.setClienteNew(new CustomerNewDTO());
            rc.getClienteNew().setExternal_id("bongobongo");
            rc.getClienteNew().setName("bongo nombre");
            rc.getClienteNew().setSurname("bongo surname");
            rc.getClienteNew().setAddress("bongo address");
            rc.getClienteNew().setContact_phone(null);

            rc.getClienteNew().setProduct_package_templates_ids(new ArrayList<Integer>());
            rc.getClienteNew().getProduct_package_templates_ids().add(1);
            rc.getClienteNew().getProduct_package_templates_ids().add(5);
            rc.getClienteNew().setProduct_package_group_notes("notas...");

            rc.getClienteNew().setTechnical_data(new TechnicalDataDTO());
            rc.getClienteNew().getTechnical_data().setHuawei_gpon(new GPONDTO());
            rc.getClienteNew().getTechnical_data().getHuawei_gpon().setSerial_number("48575443b86b0713");
            rc.getClienteNew().getTechnical_data().getHuawei_gpon().setWifi_password_active(false);
            rc.getClienteNew().getTechnical_data().setVoip(new ArrayList<LineDTO>());

            LineDTO voip = new LineDTO();
            voip.setCli("48575443b86b0713");
            voip.setDial_context("6");
            voip.setMailbox_active(false);
            voip.setPbx_extension(false);
            voip.setHide_caller(false);

            rc.getClienteNew().getTechnical_data().getVoip().add(voip);

            facadeAlea.nuevoCliente(rc);

            rc.setCliente(new CustomerDTO());
            rc.getCliente().setExternal_id("bongobongo");
            facadeAlea.eliminarExternalID(rc);
        } catch (RESTAleaException e) {
            e.printStackTrace();
            Assert.assertFalse(rc.getError().getMessage(), true);
        }
    }

    @Test
    public void t005ActualizarCliente() {
        try {
            rc.setClienteUpdate(new CustomerUPDTO());
            rc.getClienteUpdate().setExternal_id("gossan");
            rc.getClienteUpdate().setName("Gossan UPDATE");
            rc.getClienteUpdate().setSurname("Gossan UPDATE");
            rc.getClienteUpdate().setAddress("Gossan UPDATE");
            rc.getClienteUpdate().setContact_phone(null);

            rc.setCliente(new CustomerDTO());
            rc.getCliente().setExternal_id("gossan");

            rc.setCliente(facadeAlea.obtenerClienteExternalID(rc));

            facadeAlea.actualizarCliente(rc);
        } catch (RESTAleaException e) {
            e.printStackTrace();
            Assert.assertFalse(rc.getError().getMessage(), true);
        }
    }

}
