package es.gossan.alea.felix.test;

import java.util.ArrayList;
import java.util.List;

import junit.framework.Assert;

import org.junit.Before;
import org.junit.Test;

import es.gossan.alea.felix.rest.FacadeFelix;
import es.gossan.alea.felix.rest.IFacadeAlea;
import es.gossan.alea.felix.rest.dto.DialContextDTO;
import es.gossan.alea.felix.rest.dto.GPONDTO;
import es.gossan.alea.felix.rest.dto.LineDTO;
import es.gossan.alea.felix.rest.dto.ProductPackageGroupDTO;
import es.gossan.alea.felix.rest.dto.ProductPackageGroupUPDTO;
import es.gossan.alea.felix.rest.dto.ProductPackageTemplateDTO;
import es.gossan.alea.felix.rest.dto.TechnicalDataDTO;
import es.gossan.alea.felix.rest.exception.RESTAleaException;
import es.gossan.alea.felix.rest.request.RequestPackage;

public class PackageTest {

    private String TOKEN_ID;
    private String URL;
    private IFacadeAlea facadeAlea = null;
    private RequestPackage rc = null;

    public PackageTest() {
    }

    @Before
    public void init() {
        facadeAlea = new FacadeFelix();
        TOKEN_ID = "4726d39d92ea4021e4cf3c42f9ceaf0e";
        URL = "https://gos-flx1.alea-soluciones.com:9199/gos";
        rc = new RequestPackage();
        rc.setToken(TOKEN_ID);
        rc.setUrlBase(URL);
    }

    @Test
    public void t001ObtenerTodos() {

        List<ProductPackageTemplateDTO> list = null;
        try {
            list = facadeAlea.obtenerPackagesTemplate(rc);
            Assert.assertNotNull(list);
            Assert.assertTrue(!list.isEmpty());
        } catch (RESTAleaException e) {
            e.printStackTrace();
            Assert.assertFalse(rc.getError().getMessage(), true);
        }
    }

    @Test
    public void t002ObtenerProductPackageGroup() {

        ProductPackageGroupDTO dto = null;
        try {
            rc.setProductPacakgeGroup(new ProductPackageGroupDTO());
            rc.getProductPacakgeGroup().setId("https://gos-flx1.alea-soluciones.com:9199/gos/product_package_group/1d563dc");
            dto = facadeAlea.obtenerPackagesGroup(rc);
            Assert.assertNotNull(dto);

            rc.setProductPacakgeGroup(new ProductPackageGroupDTO());
            rc.getProductPacakgeGroup().setId("1d563dc");
            dto = facadeAlea.obtenerPackagesGroup(rc);
            Assert.assertNotNull(dto);
        } catch (RESTAleaException e) {
            e.printStackTrace();
            Assert.assertFalse(rc.getError().getMessage(), true);
        }
    }

    @Test
    public void t003ObtenerTProductPackageGroup() {

        List<ProductPackageGroupDTO> list = null;
        try {
            list = facadeAlea.obtenerTodosPackagesGroups(rc);
            Assert.assertNotNull(list);
            Assert.assertTrue(!list.isEmpty());
        } catch (RESTAleaException e) {
            e.printStackTrace();
            Assert.assertFalse(rc.getError().getMessage(), true);
        }
    }

    @Test
    public void t004ObtenerTDialContext() {
        List<DialContextDTO> list = null;
        try {
            list = facadeAlea.obtenerDialContext(rc);
            Assert.assertNotNull(list);
            Assert.assertTrue(!list.isEmpty());
        } catch (RESTAleaException e) {
            e.printStackTrace();
            Assert.assertFalse(rc.getError().getMessage(), true);
        }
    }

    @Test
    public void t004actualizarProductPackageGroup() {
        try {
            rc.setPpGroupUpdate(new ProductPackageGroupUPDTO());
            rc.setProductPacakgeGroup(new ProductPackageGroupDTO());
            rc.getProductPacakgeGroup().setId("https://gos-flx1.alea-soluciones.com:9199/gos/product_package_group/1d563dc");
            rc.getPpGroupUpdate().setActive(true);
            rc.getPpGroupUpdate().setProduct_package_templates_ids(new ArrayList<Integer>());
            rc.getPpGroupUpdate().getProduct_package_templates_ids().add(1);
            rc.getPpGroupUpdate().getProduct_package_templates_ids().add(2);
            rc.getPpGroupUpdate().getProduct_package_templates_ids().add(5);

            rc.getPpGroupUpdate().setTechnical_data(new TechnicalDataDTO());
            rc.getPpGroupUpdate().getTechnical_data().setHuawei_gpon(new GPONDTO());
            rc.getPpGroupUpdate().getTechnical_data().getHuawei_gpon().setSerial_number("1231321312312313");
            rc.getPpGroupUpdate().getTechnical_data().getHuawei_gpon().setWifi_password_active(false);
            rc.getPpGroupUpdate().getTechnical_data().setVoip(new ArrayList<LineDTO>());

            LineDTO voip = new LineDTO();
            voip.setCli("12311098767655");
            voip.setDial_context("6");
            voip.setMailbox_active(false);
            voip.setPbx_extension(false);
            voip.setHide_caller(false);

            rc.getPpGroupUpdate().getTechnical_data().getVoip().add(voip);
            facadeAlea.actualizarProductPackageGroup(rc);
        } catch (RESTAleaException e) {
            e.printStackTrace();
            Assert.assertFalse(rc.getError().getMessage(), true);
        }
    }

}
