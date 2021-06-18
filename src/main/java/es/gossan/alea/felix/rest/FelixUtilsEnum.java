package es.gossan.alea.felix.rest;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.commons.lang3.StringUtils;

import es.gossan.alea.felix.rest.dto.GPONDTO;
import es.gossan.alea.felix.rest.dto.IPTVDataDTO;
import es.gossan.alea.felix.rest.dto.IPTVResidentialGateway;
import es.gossan.alea.felix.rest.dto.LineDTO;
import es.gossan.alea.felix.rest.dto.ProductPackageDTO;
import es.gossan.alea.felix.rest.dto.ProductPackageGroupDTO;
import es.gossan.alea.felix.rest.dto.ProductPackageGroupUPDTO;
import es.gossan.alea.felix.rest.dto.ResidentialGateway;
import es.gossan.alea.felix.rest.dto.TVDTO;
import es.gossan.alea.felix.rest.dto.TechnicalDataDTO;

public enum FelixUtilsEnum {
    instance;

    public static final String DEFAULT_MAC_LIMIT = "8";
    public static final int MIN_MAC_LIMIT = 1;
    public static final int MAX_MAC_LIMIT = 8;
    public static final String TOKEN_ID_SEPARATOR = "#";
    // tecnologies
    public static final String TAG_HUAWEI_GPON = "huawei_gpon";
    public static final String TAG_TV = "tv";
    public static final String TAG_IPTV = "iptv";
    public static final String TAG_VOIP = "voip";
    public static final String TAG_RWG = "residential_gateway";
    public static final String TAG_RWG_IPTV = "iptv_residential_gateway";

    public static final class AdditionalFields {
        public static final String ONT_EXT = "ONT_EXT";
    }

    public static enum DevicesTypes {
        ONT, RGW;
    }

    public ProductPackageGroupUPDTO toPPGUpdate(ProductPackageGroupDTO ppg) {

        if (ppg == null)
            return null;

        ProductPackageGroupUPDTO dto = new ProductPackageGroupUPDTO();
        dto.setActive(ppg.getActive());
        dto.setProduct_package_group_notes(ppg.getNotes());
        dto.setProduct_package_group_cpe_description(ppg.getCpe_description());
        dto.setProduct_package_group_external_plant(ppg.getExternal_plant());

        dto.setProduct_package_templates_ids(new ArrayList<>());
        for (ProductPackageDTO pi : ppg.getProduct_packages()) {
            dto.getProduct_package_templates_ids().add(pi.getTemplate().getId());
        }

        dto.setTechnical_data(new TechnicalDataDTO());

        if (!ppg.getProduct_packages().isEmpty()) {
            for (ProductPackageDTO p : ppg.getProduct_packages()) {
                if (StringUtils.equalsIgnoreCase(p.getTechnology(), TAG_HUAWEI_GPON)) {
                    dto.getTechnical_data().setHuawei_gpon(new GPONDTO());
                    dto.getTechnical_data().getHuawei_gpon().setSerial_number(p.getSerial_number());
                    dto.getTechnical_data().getHuawei_gpon().setWifi_password(p.getWifi_password());
                    if (!StringUtils.isBlank(p.getMac_limit())) {
                        try {
                            Long.parseLong(p.getMac_limit());
                            dto.getTechnical_data().getHuawei_gpon().setMac_limit(p.getMac_limit());
                        } catch (Exception e) {
                            dto.getTechnical_data().getHuawei_gpon().setMac_limit(DEFAULT_MAC_LIMIT);
                        }
                    } else {
                        dto.getTechnical_data().getHuawei_gpon().setMac_limit(DEFAULT_MAC_LIMIT);
                    }

                    dto.getTechnical_data().getHuawei_gpon().setWifi_password_active(false);
                    if (p.getAdditional_info() != null && !p.getAdditional_info().isEmpty()) {
                        dto.getTechnical_data().getHuawei_gpon().setAdditional_info(p.getAdditional_info());
                    } else {
                        dto.getTechnical_data().getHuawei_gpon().setAdditional_info(new HashMap<>());
                    }
                } else {
                    if (StringUtils.equalsIgnoreCase(p.getTechnology(), TAG_RWG)) {
                        dto.getTechnical_data().setResidential_gateway(new ResidentialGateway());
                        dto.getTechnical_data().getResidential_gateway().setSerial_number(p.getSerial_number());
                        dto.getTechnical_data().getResidential_gateway().setWifi_password(p.getWifi_password());
                        dto.getTechnical_data().getResidential_gateway().setPppoe_username(p.getPppoe_username());
                        dto.getTechnical_data().getResidential_gateway().setPppoe_password(p.getPppoe_password());
                        dto.getTechnical_data().getResidential_gateway().setPppoe_active(!StringUtils.isBlank(p.getPppoe_username()));
                        dto.getTechnical_data().getResidential_gateway().setWifi_password_active(!StringUtils.isBlank(p.getWifi_password()));
                        if (p.getAdditional_info() != null && !p.getAdditional_info().isEmpty()) {
                            dto.getTechnical_data().getResidential_gateway().setAdditional_info(p.getAdditional_info());
                        } else {
                            dto.getTechnical_data().getResidential_gateway().setAdditional_info(new HashMap<>());
                        }
                    } else {
                        if (StringUtils.equalsIgnoreCase(p.getTechnology(), TAG_RWG_IPTV)) {
                            dto.getTechnical_data().setIptv_residential_gateway(new IPTVResidentialGateway());

                            if (p.getAdditional_info() != null && !p.getAdditional_info().isEmpty()) {
                                dto.getTechnical_data().getIptv_residential_gateway().setAdditional_info(p.getAdditional_info());
                            } else {
                                dto.getTechnical_data().getIptv_residential_gateway().setAdditional_info(new HashMap<>());
                            }
                            dto.getTechnical_data().getIptv_residential_gateway().setTemplate(p.getTemplate().getId());
                        } else {
                            if (StringUtils.equalsIgnoreCase(p.getTechnology(), TAG_TV)) {
                                dto.getTechnical_data().setTv(new TVDTO());

                                if (p.getAdditional_info() != null && !p.getAdditional_info().isEmpty()) {
                                    dto.getTechnical_data().getTv().setAdditional_info(p.getAdditional_info());
                                } else {
                                    dto.getTechnical_data().getTv().setAdditional_info(new HashMap<>());
                                }
                            } else {
                                if (StringUtils.equalsIgnoreCase(p.getTechnology(), TAG_IPTV)) {
                                    dto.getTechnical_data().setIptv(new IPTVDataDTO());

                                    if (p.getIptv() != null && p.getIptv().getBouquets() != null && !p.getIptv().getBouquets().isEmpty()) {
                                        dto.getTechnical_data().getIptv().setBouquets(p.getIptv().getBouquets());
                                    } else {
                                        dto.getTechnical_data().getIptv().setBouquets(p.getBouquets());
                                    }

                                    if (p.getAdditional_info() != null && !p.getAdditional_info().isEmpty()) {
                                        dto.getTechnical_data().getIptv().setAdditional_info(p.getAdditional_info());
                                    } else {
                                        dto.getTechnical_data().getIptv().setAdditional_info(new HashMap<>());
                                    }
                                } else {
                                    if (StringUtils.equalsIgnoreCase(p.getTechnology(), TAG_VOIP)) {
                                        dto.getTechnical_data().setVoip(new ArrayList<>());
                                        if (p.getLines() != null && !p.getLines().isEmpty()) {
                                            for (LineDTO l : p.getLines()) {
                                                dto.getTechnical_data().getVoip().add(setUpVoIpLine(l));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        return dto;
    }

    public String getIdExterno(boolean compartido, String prefijo, String gossanID) {
        if (compartido) {
            return prefijo + FelixUtilsEnum.TOKEN_ID_SEPARATOR + gossanID;
        }
        return gossanID;
    }

    public LineDTO setUpVoIpLine(LineDTO line) {

        if (line.getAdditional_info() == null)
            line.setAdditional_info(new HashMap<>());

        if (StringUtils.isBlank(line.getDial_context()))
            line.setDial_context(null);

        if (StringUtils.isBlank(line.getDigitmap()))
            line.setDigitmap(null);

        if (StringUtils.isBlank(line.getDtmf()))
            line.setDtmf(null);

        if (StringUtils.isBlank(line.getExtension_id()))
            line.setExtension_id(null);

        if (StringUtils.isBlank(line.getLanguage()))
            line.setLanguage(null);

        if (StringUtils.isBlank(line.getMailbox_password()))
            line.setMailbox_password(null);

        if (StringUtils.isBlank(line.getNat()))
            line.setNat(null);

        if (StringUtils.isBlank(line.getNo_proxy()))
            line.setNo_proxy(null);

        if (StringUtils.isBlank(line.getPbx_id()))
            line.setPbx_id(null);

        if (StringUtils.isBlank(line.getSip_username()))
            line.setSip_username(null);

        if (StringUtils.isBlank(line.getSip_password()))
            line.setSip_password(null);

        if (StringUtils.isBlank(line.getPbx_component_type()))
            line.setPbx_component_type(null);

        if (StringUtils.isBlank(line.getManual_sip_credentials_active()))
            line.setManual_sip_credentials_active(null);

        if (StringUtils.isBlank(line.getSip_domain()))
            line.setSip_domain(null);

        if (StringUtils.isBlank(line.getRtp_interface()))
            line.setRtp_interface(null);
        return line;
    }
}
