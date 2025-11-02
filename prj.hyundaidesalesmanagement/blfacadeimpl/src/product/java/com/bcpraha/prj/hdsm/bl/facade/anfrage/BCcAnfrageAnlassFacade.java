package com.bcpraha.prj.hdsm.bl.facade.anfrage;

import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.export.BCiExportDataCommand;
import com.bcpraha.prj.hdsm.bl.common.common.BCnAdminInternAllClassification;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnAnfrageAnlassGridViewType;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.util.BCsLocalizedEnumListComparator;
import com.bcpraha.prj.hdsm.bl.common.util.BCsLocalizedEnumUtils;
import com.bcpraha.prj.hdsm.bl.core.anfrage.BCiAnfrageAnlassCore;
import com.bcpraha.prj.hdsm.bl.core.anfrage.BCiAnfrageAnlassSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.benutzer.BCiRechtCore;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;

import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.hdsm.common.to.anfrage.*;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonString4ComboOTO;
import com.bcpraha.prj.hdsm.dal.dao.anfrage.BCiAnfrageAnlassDAO;
import com.bcpraha.prj.hdsm.dal.dao.benutzer.BCiBenutzerDAO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzAnlassEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzTypEO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.stream.Collectors;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

/**
 * <p>
 * Title: {@link BCcAnfrageAnlassFacade}
 * </p>
 * <p>
 * Description: Anfrage Anlass Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 26.04.2023 14:14
 */
@Transactional
@Service
@Validated
public class BCcAnfrageAnlassFacade extends BCcCommonFacade implements BCiAnfrageAnlassFacade {

    @Autowired
    BCiAnfrageAnlassSecurityResolver anfrageAnlassSecurityResolver;

    @Autowired
    private BCiAnfrageAnlassCore anfrageAnlassCore;

    @Autowired
    private BCiRechtCore rechtCore;


    private static final BCnBenutzerRolle[] USER_ROLES_FREIGEGEBEN = {
        BCnBenutzerRolle.DISTRICT_DIRECTOR, BCnBenutzerRolle.REGION_DIRECTOR,
            BCnBenutzerRolle.INTERNAL_DEPARTMENTS_ADMIN, BCnBenutzerRolle.INTERNAL_DEPARTMENTS_READ_ONLY,BCnBenutzerRolle.INTERNAL_DEPARTMENTS_PRAEMIEN
    };

    private static final BCnBenutzerRolle[] USER_ROLES_ERSTELLUNG = {
        BCnBenutzerRolle.DISTRICT_DIRECTOR, BCnBenutzerRolle.REGION_DIRECTOR,
            BCnBenutzerRolle.INTERNAL_DEPARTMENTS_ADMIN, BCnBenutzerRolle.INTERNAL_DEPARTMENTS_READ_ONLY,BCnBenutzerRolle.INTERNAL_DEPARTMENTS_PRAEMIEN
    };

    private static final BCnBenutzerRolle[] USER_ROLES_BEARBEITUNG = {
        BCnBenutzerRolle.DISTRICT_DIRECTOR, BCnBenutzerRolle.REGION_DIRECTOR,
            BCnBenutzerRolle.INTERNAL_DEPARTMENTS_ADMIN, BCnBenutzerRolle.INTERNAL_DEPARTMENTS_READ_ONLY,BCnBenutzerRolle.INTERNAL_DEPARTMENTS_PRAEMIEN
    };

    private static final BCnBenutzerRolle[] USER_ROLES_ZUSTANDIG = {
        BCnBenutzerRolle.DISTRICT_DIRECTOR, BCnBenutzerRolle.REGION_DIRECTOR,
        BCnBenutzerRolle.INTERNAL_DEPARTMENTS_ADMIN, BCnBenutzerRolle.INTERNAL_DEPARTMENTS_READ_ONLY,BCnBenutzerRolle.INTERNAL_DEPARTMENTS_PRAEMIEN
    };

    @Override
    @Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_ANLASS_SECURITY_ACTION.VIEW_ANFRAGE_ANLASS_LIST)
    public BCnAnfrageAnlassGridViewType modifyViewType(BCnAnfrageAnlassGridViewType aViewType) {
        if (getSessionBenutzer().getCurrentIdHaendler() != null) {
            return BCnAnfrageAnlassGridViewType.DEALER;
        }
        return aViewType;
    }

    @Override
    @Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_ANLASS_SECURITY_ACTION.VIEW_ANFRAGE_ANLASS_LIST)
    public BCigdAnfrageAnlassBrowseViewOTO getBrowseData(BCiDataFilterITO<?> aDataFilter) {
        BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();
        BCnPermissionLevel browsePermissionLevel = anfrageAnlassSecurityResolver.resolveAnfrageAnlassViewingPermissionLevel(sessionBenutzer);

        BCigdAnfrageAnlassBrowseViewOTO browseOto = anfrageAnlassCore.getBrowseData(aDataFilter, sessionBenutzer);
        browseOto.setAnfrageAnlassListExportPermissionLevel(browsePermissionLevel);
        return browseOto;
    }

    @Override
    @Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_ANLASS_SECURITY_ACTION.MODIFY_ANFRAGE_ANLASS)
    public void updateGeprueftForAnfrageAnlass(BCiAnfrageAnlassGeprueftUpdateRequestITO aRequest) {
        anfrageAnlassCore.updateGeprueftForAnfrageAnlass(aRequest, getSessionBenutzer());
    }

    @Override
    @Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_ANLASS_SECURITY_ACTION.VIEW_ANFRAGE_ANLASS_LIST)
    public List<BCiCommonString4ComboOTO> getAnfrageTypList4Combo() {
        return anfrageAnlassCore.getKulanzTypList4Combo();
    }

    @Override
    @Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_ANLASS_SECURITY_ACTION.DELETE_ANFRAGE_ANLASS)
    public void deleteAnfrageAnlass(BCiAnfrageAnlassDeleteRequestITO aRequest) {
        anfrageAnlassCore.deleteKulanzAnlass(aRequest);
    }

    @Override
    @Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_ANLASS_SECURITY_ACTION.VIEW_ANFRAGE_ANLASS_LIST)
    public BCiAnfrageAnlassInfoOTO getAnfrageAnlassBasicInfo(final Long aIdAnfrageAnlass) {

        BCiAnfrageAnlassInfoOTO info = this.anfrageAnlassCore.getAnfrageAnlassBasicInfo(aIdAnfrageAnlass);
        BCnPermissionLevel modifyPermissionLevel = anfrageAnlassSecurityResolver.resolveAnfrageAnlassModifyPermissionLevel(getSessionBenutzer());
        ((BCigdAnfrageAnlassInfoOTO) info).setAnfrageAnlassModifyPermission(modifyPermissionLevel);
        ((BCigdAnfrageAnlassInfoOTO) info).setAnfrageAnlassDefineFieldsPermission(anfrageAnlassCore.isAnfrageAnlassInUse(aIdAnfrageAnlass)?BCnPermissionLevel.DISABLED: BCnPermissionLevel.ENABLED);
        return info;
    }

    @Override
    @Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_ANLASS_SECURITY_ACTION.MODIFY_ANFRAGE_ANLASS)
    public Long insertAnfrageAnlass(final BCiAnfrageAnlassInfoITO aRequest) {


        BCcKulanzTypEO kulanzTyp = this.anfrageAnlassCore.getAnfrageTyp(aRequest.getAnfrageTypProgramCode());

        BCcKulanzAnlassEO kulanzAnlassEO = new BCcKulanzAnlassEO();
        kulanzAnlassEO.setKulanzTyp(kulanzTyp);

        defineAnfrageAnlass(kulanzAnlassEO, aRequest, kulanzTyp);
        return this.anfrageAnlassCore.insertKulanzAnlass(kulanzAnlassEO);
    }

    @Override
    @Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_ANLASS_SECURITY_ACTION.MODIFY_ANFRAGE_ANLASS)
    public BCiAnfrageAnlassInfoOTO getAnfrageAnlassTemplateForNew(BCiAnfrageAnlassTemplateRequestITO aRequestITO) {
        BCigdAnfrageAnlassInfoOTO anfrageAnlassTemplate;

        if (aRequestITO.getIdAnfrageAnlass() == null) {
            anfrageAnlassTemplate = (BCigdAnfrageAnlassInfoOTO) anfrageAnlassCore.getAnfrageAnlassTemplate4NewAnlass(aRequestITO.getAnfrageTypProgramCode());
        } else {
            anfrageAnlassTemplate = (BCigdAnfrageAnlassInfoOTO) anfrageAnlassCore.getAnfrageAnlassTemplate4CopiedAnlass(aRequestITO.getIdAnfrageAnlass());
        }
        BCnPermissionLevel modifyPermissionLevel = anfrageAnlassSecurityResolver.resolveAnfrageAnlassModifyPermissionLevel(getSessionBenutzer());
        boolean anfrageAnlassInUse = this.anfrageAnlassCore.isAnfrageAnlassInUse(aRequestITO.getIdAnfrageAnlass());
        anfrageAnlassTemplate.setAnfrageAnlassModifyPermission(modifyPermissionLevel);
        anfrageAnlassTemplate.setAnfrageAnlassDefineFieldsPermission(rechtCore.resolveEnabledDisabledPermissionLevel(!anfrageAnlassInUse));
        return anfrageAnlassTemplate;
    }

    @Override
    @Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_ANLASS_SECURITY_ACTION.VIEW_ANFRAGE_ANLASS_LIST)
    public List<BCiCommonLongAndStringOTO> getBenutzerRolleList4ZustaendigkeitCombo() {
        return anfrageAnlassCore.getBenutzerRolleList4Combo(USER_ROLES_FREIGEGEBEN);
    }

    @Override
    @Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_ANLASS_SECURITY_ACTION.VIEW_ANFRAGE_ANLASS_LIST)
    public List<BCiCommonLongAndStringOTO> getBenutzerRolleList4EinzelfreigabeCombo() {
        BCiBenutzerDAO benutzerDAO = getDaoManager().getBenutzerDAO();
        List<BCiCommonLongAndStringOTO> resultList = anfrageAnlassCore.getBenutzerRolleList4Combo(USER_ROLES_ZUSTANDIG);
        if (!CollectionUtils.isEmpty(resultList)) {
            var benHdl = benutzerDAO.getBenutzerRolle(BCnBenutzerRolle.DEALER);
            resultList = resultList.stream().filter(w -> !w.getId().equals(benHdl.getIdRolle())).collect(
                    Collectors.toList());
        }
        return resultList;
    }

    @Override
    @Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_ANLASS_SECURITY_ACTION.VIEW_ANFRAGE_ANLASS_LIST)
    public List<BCiLocalizedEnumOTO> getSichtbarkeitList() {

        List<BCiLocalizedEnumOTO> resultList = new ArrayList<>();

        resultList.add(BCsLocalizedEnumUtils.initializeLocalizedEnumOTO(BCnAdminInternAllClassification.ALL));
        resultList.add(BCsLocalizedEnumUtils.initializeLocalizedEnumOTO(BCnAdminInternAllClassification.INTERN));

        resultList.sort(BCsLocalizedEnumListComparator.LOCALIZED_ENUM_COMPARATOR);

        return resultList;
    }

    @Override
    @Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_ANLASS_SECURITY_ACTION.VIEW_ANFRAGE_ANLASS_LIST)
    public List<BCiCommonLongAndStringOTO> getBenutzerRolleList4ErstellungCombo() {
        return anfrageAnlassCore.getBenutzerRolleList4Combo(USER_ROLES_ERSTELLUNG);
    }

    @Override
    @Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_ANLASS_SECURITY_ACTION.VIEW_ANFRAGE_ANLASS_LIST)
    public List<BCiCommonLongAndStringOTO> getBenutzerRolleList4BearbeitungCombo() {
        return anfrageAnlassCore.getBenutzerRolleList4Combo(USER_ROLES_BEARBEITUNG);
    }

    @Override
    @Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_ANLASS_SECURITY_ACTION.MODIFY_ANFRAGE_ANLASS)
    public void updateAnfrageAnlass(final BCiAnfrageAnlassInfoITO aRequest) {

        BCcKulanzAnlassEO kulanzAnlassEO = anfrageAnlassCore.getAnfrageAnlassEntity(aRequest.getIdAnfrageAnlass());

        if (!aRequest.getAnfrageTypProgramCode().equals(kulanzAnlassEO.getKulanzTyp().getProgramCode())) {
            BCcKulanzTypEO kulanzTyp = anfrageAnlassCore.getAnfrageTyp(aRequest.getAnfrageTypProgramCode());
            kulanzAnlassEO.setKulanzTyp(kulanzTyp);
        }

        defineAnfrageAnlass(kulanzAnlassEO, aRequest, kulanzAnlassEO.getKulanzTyp());

        anfrageAnlassCore.updateKulanzAnlass(kulanzAnlassEO);
    }

    private void defineAnfrageAnlass(
            final BCcKulanzAnlassEO aAnfrageAnlassEntity,
            final BCiAnfrageAnlassInfoITO aAnfrageAnlassItem,
            final BCcKulanzTypEO aAnfrageTyp) {

        aAnfrageAnlassEntity.setAktiv(aAnfrageAnlassItem.getAktiv());
        aAnfrageAnlassEntity.setChangeTimestamp(aAnfrageAnlassItem.getChangeTimestamp());


        aAnfrageAnlassEntity.setIstDefaultFuerHdl(false);

        this.anfrageAnlassCore.mergeAnfrageAnlassLoesungList(aAnfrageAnlassEntity, aAnfrageAnlassItem.getLoesungList());

        boolean kulanzAnlassInUse = anfrageAnlassCore.isAnfrageAnlassInUse(aAnfrageAnlassEntity.getIdKulanzAnlass());

        // only unused Anlaesse can be defined
        if (aAnfrageAnlassEntity.getIdKulanzAnlass() == null || !kulanzAnlassInUse) {

            boolean isAnlassChanged = false;


            if (anfrageAnlassCore.existsAnfrageAnlassWithName(
                    aAnfrageAnlassEntity.getIdKulanzAnlass(),
                    aAnfrageTyp,
                    aAnfrageAnlassItem.getBezeichnung())) {

                throw localizableException(
                        BCsLocalizator.getText(
                                BCsResourceManagementUtils.createDummyResourceKey("$$Es gibt schon einen Anfrage-Anlass mit dem Namen '%s' für den Anfragetyp '%s'.##"),
                                aAnfrageAnlassItem.getBezeichnung(),
                                aAnfrageTyp.getBezeichnung()
                        ),
                        BCnMessageType.WARNING);
            }


            if (!Objects.equals(aAnfrageAnlassEntity.getBezeichnung(), aAnfrageAnlassItem.getBezeichnung())) {
                aAnfrageAnlassEntity.setBezeichnung(aAnfrageAnlassItem.getBezeichnung());
                isAnlassChanged = true;
            }

            aAnfrageAnlassEntity.setWerKannSehen(aAnfrageAnlassItem.getSichtbarkeit());

            Long idRolleEO = aAnfrageAnlassEntity.getBenutzerGrpAlsZustFreig() != null
                    ? aAnfrageAnlassEntity.getBenutzerGrpAlsZustFreig().getIdRolle()
                    : null;
            Long idRolleItem =
                    aAnfrageAnlassItem.getBenutzerGrpAlsZustFreig() != null ? aAnfrageAnlassItem.getBenutzerGrpAlsZustFreig().getId() : null;
            if (!Objects.equals(idRolleEO, idRolleItem)) {

                aAnfrageAnlassEntity.setBenutzerGrpAlsZustFreig(
                        aAnfrageAnlassItem.getBenutzerGrpAlsZustFreig() != null ? getDaoManager().getBenutzerDAO().getBenutzerRolleDefinition().stream().filter(
                                x -> x.getIdRolle().equals(aAnfrageAnlassItem.getBenutzerGrpAlsZustFreig().getId())).findFirst().get()
                                : null);
                isAnlassChanged = true;
            }

            Long idRolleEO2 = aAnfrageAnlassEntity.getBenutzerGrpAlsZustDefault() != null
                    ? aAnfrageAnlassEntity.getBenutzerGrpAlsZustDefault().getIdRolle()
                    : null;
            Long idRolleItem2 =
                    aAnfrageAnlassItem.getBenutzerGrpAlsZustDefault() != null ? aAnfrageAnlassItem.getBenutzerGrpAlsZustDefault().getId() : null;
            if (!Objects.equals(idRolleEO2, idRolleItem2)) {
                aAnfrageAnlassEntity.setBenutzerGrpAlsZustDefault(
                        aAnfrageAnlassItem.getBenutzerGrpAlsZustDefault() != null ? getDaoManager().getBenutzerDAO().getBenutzerRolleDefinition().stream().filter(x->
                                x.getIdRolle().equals(aAnfrageAnlassItem.getBenutzerGrpAlsZustDefault().getId())).findFirst().get()
                       : null);

                isAnlassChanged = true;
            }

            boolean isEinzelfreigabeListChanged = this.anfrageAnlassCore.mergeAnfrageAnlassRolleList(
                    aAnfrageAnlassEntity,
                    aAnfrageAnlassItem.getEinzelfreigabeList(),
                    () -> aAnfrageAnlassEntity.getKulanzAnlassEinzelfreigabeList());

            boolean isErstellungListChanged = this.anfrageAnlassCore.mergeAnfrageAnlassRolleList(
                    aAnfrageAnlassEntity,
                    aAnfrageAnlassItem.getErstellungList(),
                    () -> aAnfrageAnlassEntity.getKulanzAnlassErstellungList());

            boolean isBearbeitungListChanged = this.anfrageAnlassCore.mergeAnfrageAnlassRolleList(
                    aAnfrageAnlassEntity,
                    aAnfrageAnlassItem.getBearbeitungList(),
                    () -> aAnfrageAnlassEntity.getKulanzAnlassBearbeitungList());

            var isListChanged = isEinzelfreigabeListChanged || isErstellungListChanged || isBearbeitungListChanged;


            //TODO - ask if this is correct!
            if (isAnlassChanged || isListChanged) {
                //if (isAnlassChanged || isEinzelfreigabeListChanged) {
                aAnfrageAnlassEntity.setDatumVorbereitet(Calendar.getInstance().getTime());
                aAnfrageAnlassEntity.setBenutzerAlsVorbereitet(getDaoManager().getBenutzerDAO().getBenutzer(getSessionBenutzer().getIdBenutzer()));

                aAnfrageAnlassEntity.setBenutzerAlsGeprueftDurch(null);
                aAnfrageAnlassEntity.setDatumGeprueft(null);
                aAnfrageAnlassEntity.setIstGeprueft(false);
            }

        }

    }
    @Override
    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    @Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_ANLASS_SECURITY_ACTION.VIEW_ANFRAGE_ANLASS_LIST)
    public String getAnfrageAnlassBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
        return getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Long>) aProcessTask -> createAnfrageAnlassBrowseExport(
            aFilter,
            aProcessTask));}




    private Long createAnfrageAnlassBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<Long> aProcessTask) {
        final BCiAnfrageAnlassDAO anfrageAnlassDAO = getDaoManager().getAnfrageAnlassDAO();

        return getDataExportExecutor().exportData(
            aFilter,
            aProcessTask,

            new BCiExportDataCommand<BCiExportDataFilterITO<?>>() {
                @Override
                public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aExportDataFilter) {
                    return anfrageAnlassDAO.getBrowseItemList(aExportDataFilter);
                }

                @Override
                public Long getCount(BCiExportDataFilterITO<?> aExportDataFilter) {
                    return anfrageAnlassDAO.getBrowseTotalCountOfItems(aExportDataFilter);
                }
            }
        );

    }


}
