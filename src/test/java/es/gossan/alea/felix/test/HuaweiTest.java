package es.gossan.alea.felix.test;

import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;

import es.gossan.alea.felix.rest.FacadeFelix;
import es.gossan.alea.felix.rest.IFacadeAlea;
import es.gossan.alea.felix.rest.dto.CPEDTO;
import es.gossan.alea.felix.rest.dto.GPONCPEDTO;
import es.gossan.alea.felix.rest.dto.LineDTO;
import es.gossan.alea.felix.rest.dto.ONTHuaweiDTO;
import es.gossan.alea.felix.rest.dto.ProductPackageTemplateDTO;
import es.gossan.alea.felix.rest.exception.RESTAleaException;
import es.gossan.alea.felix.rest.request.RequestHuawei;
import junit.framework.Assert;

public class HuaweiTest {

    private String TOKEN_ID;
    private String URL;
    private IFacadeAlea facadeAlea = null;
    private RequestHuawei rc = null;

    public HuaweiTest() {
    }

    @Before
    public void init() {
        facadeAlea = new FacadeFelix();
        TOKEN_ID = "4726d39d92ea4021e4cf3c42f9ceaf0e";
        URL = "https://gos-flx1.alea-soluciones.com:9199/gos";
        rc = new RequestHuawei();
        rc.setToken(TOKEN_ID);
        rc.setUrlBase(URL);
    }

    @Test
    public void t001ProvisionarONT() {

        try {
            rc.setOnt(new ONTHuaweiDTO());
            rc.getOnt().setSerial_number("48575443b86b0713");
            rc.getOnt().setTemplates(new ArrayList<String>());
            rc.getOnt().getTemplates().add("10Megas");
            rc.getOnt().getTemplates().add("3Megas");
            facadeAlea.provisionarONT(rc);
        } catch (RESTAleaException e) {
            e.printStackTrace();
            Assert.assertFalse(rc.getError().getMessage(), true);
        }
    }

    @Test
    public void t002DesprovisionarONT() {

        try {
            rc.setOnt(new ONTHuaweiDTO());
            rc.getOnt().setSerial_number("48575443b86b0713");
            facadeAlea.desprovisionarONT(rc);
        } catch (RESTAleaException e) {
            e.printStackTrace();
            Assert.assertFalse(rc.getError().getMessage(), true);
        }
    }

    @Test
    public void t003registrarCPEACS() {

        try {
            rc.setCpeDTO(new CPEDTO());
            rc.getCpeDTO().setId("7ff6eba");

            rc.getCpeDTO().setVoip(new ArrayList<LineDTO>());
            LineDTO linea = new LineDTO();
            rc.getCpeDTO().getVoip().add(linea);
            linea.setRaw_digitmap("");
            linea.setDigitmap("");
            linea.setHide_caller(false);
            linea.setCli_index(1);
            linea.setSip_username("mta72141");
            linea.setMailbox_active(false);
            linea.setPbx_extension(false);
            linea.setSip_password("cshnelylepkiglkt");
            linea.setCli("123131231");

            rc.getCpeDTO().setHuawei_gpon(new GPONCPEDTO());
            rc.getCpeDTO().getHuawei_gpon().setCpe_id("1231321321313123");

            rc.getCpeDTO().getHuawei_gpon().setTemplate(new ProductPackageTemplateDTO());
            rc.getCpeDTO().getHuawei_gpon().getTemplate().setTechnology("huawei_gpon");
            rc.getCpeDTO().getHuawei_gpon().getTemplate().setId(4);
            rc.getCpeDTO().getHuawei_gpon().getTemplate().setService("10Megas");
            rc.getCpeDTO().getHuawei_gpon().getTemplate().setLabel("10Megas");
            rc.getCpeDTO().getHuawei_gpon().setSerial_number("48575443b86b0713");
            rc.getCpeDTO().getHuawei_gpon().setId("1231321321313123");
            facadeAlea.registrarCPEenACS(rc);
        } catch (RESTAleaException e) {
            e.printStackTrace();
            Assert.assertFalse(rc.getError().getMessage(), true);
        }
    }

    @Test
    public void t004eliminarCPEACS() {

        try {
            rc.setCpeDTO(new CPEDTO());
            rc.getCpeDTO().setHuawei_gpon(new GPONCPEDTO());
            rc.getCpeDTO().getHuawei_gpon().setCpe_id("1231321321313123");
            facadeAlea.eliminarCPEenACS(rc);
        } catch (RESTAleaException e) {
            e.printStackTrace();
            Assert.assertFalse(rc.getError().getMessage(), true);
        }
    }

    @Test
    public void t005resetONT() {

        try {
            rc.setOnt(new ONTHuaweiDTO());
            rc.getOnt().setSerial_number("48575443b86b0713");
            facadeAlea.resetONT(rc);
        } catch (RESTAleaException e) {
            e.printStackTrace();
            Assert.assertFalse(rc.getError().getMessage(), true);
        }
    }

    @Test
    public void t006FactoryDefaultONT() {

        try {
            rc.setOnt(new ONTHuaweiDTO());
            rc.getOnt().setSerial_number("48575443b86b0713");
            facadeAlea.factoryDefaultONT(rc);
        } catch (RESTAleaException e) {
            e.printStackTrace();
            Assert.assertFalse(rc.getError().getMessage(), true);
        }
    }

}
