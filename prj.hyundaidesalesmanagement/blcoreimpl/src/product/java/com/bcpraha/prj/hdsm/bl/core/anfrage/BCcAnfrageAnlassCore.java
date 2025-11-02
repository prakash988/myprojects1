package com.bcpraha.prj.hdsm.bl.core.anfrage;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.hibernate.eo.BCsEntityUtils;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageTypProgramCode;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageAnlassLoesungTyp;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.common.to.anfrage.*;
import com.bcpraha.prj.hdsm.common.to.common.BCcgdCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringITO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonString4ComboOTO;
import com.bcpraha.prj.hdsm.dal.dao.anfrage.BCiAnfrageAnlassDAO;
import com.bcpraha.prj.hdsm.dal.dao.benutzer.BCiBenutzerDAO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzAnlassEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzAnlassLoesungEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzTypEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRolleEO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import static com.bcpraha.common.util.common.BCsExceptionFactory.illegalStateException;
import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

/**
 * <p>
 * Title: {@link BCcAnfrageAnlassCore}
 * </p>
 * <p>
 * Description: Anfrage Anlass Core
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 27.04.2023 15:07
 */
@Service
public class BCcAnfrageAnlassCore implements BCiAnfrageAnlassCore {

    @Autowired
    private BCiAnfrageAnlassDAO anfrageAnlassDAO;

    @Autowired
    BCiAnfrageAnlassSecurityResolver anfrageAnlassSecurityResolver;

    @Autowired
    private BCiBenutzerDAO benutzerDAO;

    @Autowired
    private BCiAnfrageAnlassTOHelper anfrageAnlassTOHelper;

    @Override
    public BCigdAnfrageAnlassBrowseViewOTO getBrowseData(BCiDataFilterITO<?> aDataFilter, BCiSessionBenutzer aSessionBenutzer) {
        List<BCiAnfrageAnlassBrowseViewItemOTO> browseItemList = anfrageAnlassDAO.getBrowseItemList(aDataFilter);
        browseItemList.forEach(x-> ((BCcgdAnfrageAnlassBrowseViewItemOTO)x).setChangeTimestamp(x.getChangeDate().getTime()));
        BCnPermissionLevel modifyPermissionLevel = anfrageAnlassSecurityResolver.resolveAnfrageAnlassModifyPermissionLevel(aSessionBenutzer);
        for (BCiAnfrageAnlassBrowseViewItemOTO browseItem : browseItemList) {
            BCigdAnfrageAnlassBrowseViewItemOTO anfrageAnlassItem = (BCigdAnfrageAnlassBrowseViewItemOTO) browseItem;

            boolean isCurrentUserPermittedForGeprueft = modifyPermissionLevel.getName().equals(BCnPermissionLevel.ENABLED.getName())
                    && !Objects.equals(aSessionBenutzer.getIdBenutzer(), anfrageAnlassItem.getIdBenutzerAlsVorbereitet());

            anfrageAnlassItem.setModifyGeprueftPermissionLevel(isCurrentUserPermittedForGeprueft ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED);

            anfrageAnlassItem.setDeleteAnlassPermissionLevel(anfrageAnlassItem.getIsAnlassUsedByKulanz()
                    ? BCnPermissionLevel.DISABLED
                    : BCnPermissionLevel.ENABLED);
        }

        Long totalCount = this.getBrowseItemListCount(aDataFilter);
        return anfrageAnlassTOHelper.fillBrowseOTO(new BCcgdAnfrageAnlassBrowseViewOTO(), browseItemList, totalCount);
    }

    @Override
    public Long getBrowseItemListCount(BCiDataFilterITO<?> aDataFilter) {
        return anfrageAnlassDAO.getBrowseTotalCountOfItems(aDataFilter);
    }

    @Override
    public void updateGeprueftForAnfrageAnlass(BCiAnfrageAnlassGeprueftUpdateRequestITO aRequest, BCiSessionBenutzer aSessionBenutzer) {
        BCcKulanzAnlassEO anfrageAnlassEntity = anfrageAnlassDAO.getAnfrageAnlassEntity(aRequest.getIdAnfrageAnlass());
        Long idBenutzerAlsVorbereitet =
                anfrageAnlassEntity.getBenutzerAlsVorbereitet() != null ? anfrageAnlassEntity.getBenutzerAlsVorbereitet().getIdBenutzer()
                        : null;

        if (Objects.equals(aSessionBenutzer.getIdBenutzer(), idBenutzerAlsVorbereitet)) {
            throw BCsExceptionFactory.illegalStateException(
                    "The current user is the change user of Anfrage-Anlass - he is not allowed to change Geprueft. The application should not allow that.",
                    null);
        }

        if (aRequest.getIdAnfrageAnlass()== null) {
            throw BCsExceptionFactory.illegalStateException("It is not allowed to directly change new Anfrage-Anlass records.", null);
        }

        anfrageAnlassEntity.setChangeTimestamp(aRequest.getChangeTimestamp());
        anfrageAnlassEntity.setIstGeprueft(aRequest.getIstGeprueft());

        // Geprueft values are relevant only when istGeprueft=true
        if (aRequest.getIstGeprueft()) {
            anfrageAnlassEntity.setBenutzerAlsGeprueftDurch(benutzerDAO.getBenutzer(aSessionBenutzer.getIdBenutzer()));
            //anfrageAnlassEntity.setBenutzerAlsGeprueftDurch(BCsEntityUtils.createInstance(BCcBenutzerEO.class, aSessionBenutzer.getIdBenutzer()));
            anfrageAnlassEntity.setDatumGeprueft(Calendar.getInstance().getTime());
        } else {
            anfrageAnlassEntity.setBenutzerAlsGeprueftDurch(null);
            anfrageAnlassEntity.setDatumGeprueft(null);
        }

        this.anfrageAnlassDAO.updateAnfrageAnlass(anfrageAnlassEntity);
    }

    @Override
    public List<BCiCommonString4ComboOTO> getKulanzTypList4Combo() {
        return this.anfrageAnlassDAO.getKulanzTypList4Combo();
    }

    @Override
    public void deleteKulanzAnlass(BCiAnfrageAnlassDeleteRequestITO aRequest) {

        if (this.anfrageAnlassDAO.isAnfrageAnlassInUse(aRequest.getIdAnfrageAnlass())) {
            throw localizableException(BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey("$$Der ausgewählte Anlass kann nicht gelöscht werden, weil er bei einigen Kulanzen benutzt ist.##")), BCnMessageType.WARNING);
        }
        BCcKulanzAnlassEO anfrageAnlassEntity = anfrageAnlassDAO.getAnfrageAnlassEntity(aRequest.getIdAnfrageAnlass());
        anfrageAnlassDAO.deleteAnfrageAnlassEntity(anfrageAnlassEntity);
    }

    @Override
    public BCiAnfrageAnlassInfoOTO getAnfrageAnlassBasicInfo(final Long aIdAnfrageAnlass) {
        BCcKulanzAnlassEO kulanzAnlassEntity = this.anfrageAnlassDAO.getAnfrageAnlassEntity(aIdAnfrageAnlass);

        BCigdAnfrageAnlassInfoOTO result = new BCcgdAnfrageAnlassInfoOTO();

        BCcBenutzerEO benutzerAlsVorbereitet = kulanzAnlassEntity.getBenutzerAlsVorbereitet();
        BCcRolleEO benutzerGrpAlsZustFreig = kulanzAnlassEntity.getBenutzerGrpAlsZustFreig();
        BCcRolleEO benutzerGrpAlsZustDefault = kulanzAnlassEntity.getBenutzerGrpAlsZustDefault();

        result.setAnfrageTypProgramCode(kulanzAnlassEntity.getKulanzTyp().getProgramCode());
        result.setBenutzerAlsVorbereitet(benutzerAlsVorbereitet != null ? benutzerAlsVorbereitet.getVorName() : null);
        result.setCreateDate(kulanzAnlassEntity.getCreateDate());
        var cu = kulanzAnlassEntity.getCreateUser();
        result.setCreateUserFullName(cu.getVorName() + ", " + cu.getNachName());

        result.setDatumVorbereitet(kulanzAnlassEntity.getDatumVorbereitet());
        result.setAktiv(kulanzAnlassEntity.getAktiv());
        result.setIstDefaultFuerHdl(kulanzAnlassEntity.getIstDefaultFuerHdl());
        result.setBenutzerGrpAlsZustFreig(benutzerGrpAlsZustFreig != null
                ? new BCcgdCommonLongAndStringOTO(benutzerGrpAlsZustFreig.getIdRolle(), benutzerGrpAlsZustFreig.getBezeichnung()) : null);
        result.setBezeichnung(kulanzAnlassEntity.getBezeichnung());
        result.setChangeTimestamp(kulanzAnlassEntity.getChangeTimestamp());

        result.setEinzelfreigabeList(this.resolveBenutzerGrpList(kulanzAnlassEntity.getKulanzAnlassEinzelfreigabeList()));
        //result.setErklaerungFuerStichwort(kulanzAnlassEntity.getErklaerungFuerStichwort());
        result.setIdAnfrageAnlass(kulanzAnlassEntity.getIdKulanzAnlass());
        result.setAnfrageTypProgramCode(kulanzAnlassEntity.getKulanzTyp().getProgramCode());
        result.setLoesungList(this.resolveLoesungList(kulanzAnlassEntity.getKulanzAnlassLoesungList()));

        result.setErstellungList(this.resolveBenutzerGrpList(kulanzAnlassEntity.getKulanzAnlassErstellungList()));
        result.setBearbeitungList(this.resolveBenutzerGrpList(kulanzAnlassEntity.getKulanzAnlassBearbeitungList()));
        result.setSichtbarkeit(kulanzAnlassEntity.getWerKannSehen());


        result.setBenutzerGrpAlsZustDefault(benutzerGrpAlsZustDefault != null
                ? new BCcgdCommonLongAndStringOTO(benutzerGrpAlsZustDefault.getIdRolle(), benutzerGrpAlsZustDefault.getBezeichnung())
                : null);

        return result;
    }

    @Override
    public BCiAnfrageAnlassInfoOTO getAnfrageAnlassTemplate4NewAnlass(BCnAnfrageTypProgramCode aAnfrageTypProgramCode) {
        BCigdAnfrageAnlassInfoOTO result = new BCcgdAnfrageAnlassInfoOTO();

        result.setBenutzerAlsVorbereitet(null);
        result.setCreateDate(null);
        result.setCreateUserFullName(null);
        result.setDatumVorbereitet(null);
        result.setAktiv(true);
        result.setIstDefaultFuerHdl(false);
        result.setBenutzerGrpAlsZustFreig(null);
        result.setBezeichnung(null);
        result.setChangeTimestamp(new Date().getTime());
        result.setEinzelfreigabeList(null);
        result.setIdAnfrageAnlass(null);
        result.setAnfrageTypProgramCode(aAnfrageTypProgramCode);
        result.setLoesungList(getSonstigeItems());
        result.setBearbeitungList(null);
        result.setBearbeitungList(null);
        result.setSichtbarkeit(null);
        result.setErstellungList(null);
        result.setBenutzerGrpAlsZustDefault(null);


        return result;
    }

    @Override
    public BCiAnfrageAnlassInfoOTO getAnfrageAnlassTemplate4CopiedAnlass(Long aIdAnfrageAnlass) {
        BCigdAnfrageAnlassInfoOTO anfrageAnlassBasicInfo = (BCigdAnfrageAnlassInfoOTO) this.getAnfrageAnlassBasicInfo(aIdAnfrageAnlass);

        anfrageAnlassBasicInfo.setIdAnfrageAnlass(null);
        anfrageAnlassBasicInfo.setChangeTimestamp(new Date().getTime());
        anfrageAnlassBasicInfo.setDatumVorbereitet(null);
        anfrageAnlassBasicInfo.setCreateUserFullName(null);
        anfrageAnlassBasicInfo.setCreateDate(null);
        anfrageAnlassBasicInfo.setBenutzerAlsVorbereitet(null);

        if (!CollectionUtils.isEmpty(anfrageAnlassBasicInfo.getLoesungList())) {
            anfrageAnlassBasicInfo.getLoesungList().forEach(item -> ((BCigdAnfrageAnlassLoesungItemOTO) item).setIdAnfrageAnlassLoesung(null));
        }

        return anfrageAnlassBasicInfo;
    }

    @Override
    public List<BCiCommonLongAndStringOTO> getBenutzerRolleList4Combo(BCnBenutzerRolle... aBenutzerRoles) {

        List<BCiCommonLongAndStringOTO> result = benutzerDAO.getBenutzerRolleList4Combo(aBenutzerRoles);

        return result;
    }

    @Override
    public BCcKulanzAnlassEO getAnfrageAnlassEntity(Long aIdAnfrageAnlass){
        return anfrageAnlassDAO.getAnfrageAnlassEntity(aIdAnfrageAnlass);
    }

    @Override
    public BCcKulanzTypEO getAnfrageTyp(BCnAnfrageTypProgramCode aAnfrageTypProgramCode){
        return anfrageAnlassDAO.getAnfrageTyp(aAnfrageTypProgramCode);
    }

    @Override
    public Long insertKulanzAnlass(final BCcKulanzAnlassEO aKulanzAnlassEO) {
        return anfrageAnlassDAO.insertKulanzAnlass(aKulanzAnlassEO);
    }

    @Override
    public void updateKulanzAnlass(final BCcKulanzAnlassEO aKulanzAnlassEO) {
        anfrageAnlassDAO.updateKulanzAnlass(aKulanzAnlassEO);
    }

    @Override
    public boolean isAnfrageAnlassInUse(Long aIdAnfrageAnlass){
        return aIdAnfrageAnlass != null && anfrageAnlassDAO.isAnfrageAnlassInUse(aIdAnfrageAnlass);
    }


    @Override
    public void mergeAnfrageAnlassLoesungList(
            final BCcKulanzAnlassEO aAnfrageAnlassEntity,
            final List<BCiAnfrageAnlassLoesungItemITO> aLoesungList) {

        if (CollectionUtils.isEmpty(aLoesungList)) {
            return;
        }

        List<BCcKulanzAnlassLoesungEO> kulanzAnlassLoesungList = aAnfrageAnlassEntity.getKulanzAnlassLoesungList();
        List<BCcKulanzAnlassLoesungEO> kulanzAnlassLoesungListCopy = new ArrayList<>(kulanzAnlassLoesungList);

        BCiAnfrageAnlassLoesungItemOTO sonstigeLoesungItem = this.getSonstigeLoesungItem();
        BCiAnfrageAnlassLoesungItemOTO sonstigeBemerkungItem = this.getSonstigeBemerkungItem();

        for (BCiAnfrageAnlassLoesungItemITO loesungItem : aLoesungList) {

            if (loesungItem.getTyp() == null)
                throw new IllegalStateException("loesungItem Typ can't be empty");

            BCcKulanzAnlassLoesungEO loesungTarget = kulanzAnlassLoesungListCopy.stream().filter(loesung ->
                    loesungItem.getIdAnfrageAnlassLoesung() != null &&
                            loesung.getIdKulanzAnlassLoesung().compareTo(loesungItem.getIdAnfrageAnlassLoesung()) == 0).findFirst().orElse(null);

            // find target Loesung
            if (loesungTarget == null) {
                loesungTarget = new BCcKulanzAnlassLoesungEO();
                loesungTarget.setKulanzAnlass(aAnfrageAnlassEntity);

                if (StringUtils.equals(loesungItem.getBezeichnung(), sonstigeLoesungItem.getBezeichnung())) {
                    loesungTarget.setIstSonstigeLoesung(true);
                    loesungTarget.setBezeichnung(sonstigeLoesungItem.getBezeichnung());
                    loesungTarget.setAktiv(true);
                    loesungTarget.setBeschreibung(null);
                }
                else if (StringUtils.equals(loesungItem.getBezeichnung(), sonstigeBemerkungItem.getBezeichnung())) {
                    loesungTarget.setIstSonstigeLoesung(true);
                    loesungTarget.setBezeichnung(sonstigeBemerkungItem.getBezeichnung());
                    loesungTarget.setAktiv(true);
                    loesungTarget.setBeschreibung(null);
                }
                else {
                    loesungTarget.setIstSonstigeLoesung(false);
                }

                kulanzAnlassLoesungList.add(loesungTarget);
            }
            else {
                kulanzAnlassLoesungListCopy.remove(loesungTarget);
            }

            loesungTarget.setIstDefault(loesungItem.getIstDefault());
            loesungTarget.setTyp(loesungItem.getTyp());

            // other than "Sonstige Loesung" can be updated completely
            if (!loesungTarget.getIstSonstigeLoesung()) {
                loesungTarget.setAktiv(loesungItem.getAktiv());

                if (loesungTarget.getIdKulanzAnlassLoesung()== null
                        || !this.anfrageAnlassDAO.isAnfrageAnlassLoesungInUse(loesungTarget.getIdKulanzAnlassLoesung())) {

                    loesungTarget.setBeschreibung(loesungItem.getBeschreibung());
                    loesungTarget.setBezeichnung(loesungItem.getBezeichnung());
                }
            }
        }

        for (BCcKulanzAnlassLoesungEO kulanzAnlassLoesungEntity : kulanzAnlassLoesungListCopy) {
            if (this.anfrageAnlassDAO.isAnfrageAnlassLoesungInUse(kulanzAnlassLoesungEntity.getIdKulanzAnlassLoesung())) {
                throw illegalStateException(
                        "Given Kulanz-Loesung cannot be removed because it is already in use: "
                                + kulanzAnlassLoesungEntity.getIdKulanzAnlassLoesung(),
                        null);
            }

            kulanzAnlassLoesungList.remove(kulanzAnlassLoesungEntity);
        }

        // verify that max 1 default Loesung is selected

        Map<BCnAnfrageAnlassLoesungTyp, List<BCcKulanzAnlassLoesungEO>> groupedList = kulanzAnlassLoesungList.stream()
                .collect(Collectors.groupingBy(BCcKulanzAnlassLoesungEO::getTyp));

        for (var v : groupedList.values()) {
            // if (kulanzAnlassLoesungList.stream().filter(BCcKulanzAnlassLoesungEO::getIstDefault).count() > 1) {
            if (v.stream().filter(BCcKulanzAnlassLoesungEO::getIstDefault).count() > 1) {
                throw BCsExceptionFactory.localizableException(
                        BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey("$$Maximal eine Lösung darf für den ausgewählten Anlass '%s' als 'Default' markiert werden.##"), aAnfrageAnlassEntity.getBezeichnung()),
                        BCnMessageType.WARNING);
            }
        }

        checkAnfrageAnlassLoesung(
                kulanzAnlassLoesungList,
                BCnAnfrageAnlassLoesungTyp.LOESUNG,
                aAnfrageAnlassEntity,
                sonstigeLoesungItem,
                BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey("$$Die Lösung darf nicht 'Sonstige Lösung' heißen, weil eine Lösung 'Sonstige Lösung' bei jedem Anfrage-Anlass immer automatisch angezeigt wird.##")));

        checkAnfrageAnlassLoesung(
                kulanzAnlassLoesungList,
                BCnAnfrageAnlassLoesungTyp.BEMERKUNG,
                aAnfrageAnlassEntity,
                sonstigeBemerkungItem,
                BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey("$$Die Bemerkung darf nicht 'Sonstige Bemerkung' heißen, weil eine Bemerkung 'Sonstige Bemerkung' bei jedem Anfrage-Anlass immer automatisch angezeigt wird.##")));

    }

    @Override
    public boolean existsAnfrageAnlassWithName(
            final Long aIdKulanzAnlass,
            final BCcKulanzTypEO aKulanzTyp,
            final String aBezeichnung) {

        return this.anfrageAnlassDAO.existsAnfrageAnlassWithName(aIdKulanzAnlass, aKulanzTyp, aBezeichnung);
    }


    @Override
    public boolean mergeAnfrageAnlassRolleList(
            final BCcKulanzAnlassEO aKulanzAnlassEntity,
            final List<BCiCommonLongAndStringITO> aList,
            Supplier<List<BCcRolleEO>> aRolleList) {

        if (CollectionUtils.isEmpty(aList)) {
            return false;
        }

        boolean isListChanged = false;

        List<BCcRolleEO> rolleList = aRolleList.get();
        List<BCcRolleEO> rolleListCopy = new ArrayList<>(rolleList);

        for (BCiCommonLongAndStringITO item : aList) {
            BCcRolleEO target = rolleListCopy.stream().filter(benutzerGrp ->
                    benutzerGrp.getIdRolle().compareTo(item.getId())
                            == 0).findFirst().orElse(null);

            if (target == null) {
                rolleList.add(benutzerDAO.getBenutzerRolleDefinition().stream().filter(x->
                        x.getIdRolle().equals(item.getId())).findFirst().get());

                isListChanged = true;
            }
            else {
                rolleListCopy.remove(target);
            }
        }

        if (!CollectionUtils.isEmpty(rolleListCopy)) {
            isListChanged = true;
        }

        // remove records that were deleted on PL
        rolleList.removeAll(rolleListCopy);

        // find if there is at least some rolle with count > 1 as Einzelfreigabe
        Map.Entry<Long, Long> nonUnique = rolleList.stream().collect(Collectors.groupingBy(
                BCcRolleEO::getIdRolle,
                Collectors.counting())).entrySet().stream().filter(item -> item.getValue().compareTo(1L) > 0).findFirst().orElse(null);

        if (nonUnique != null) {
            throw BCsExceptionFactory.localizableException(
                    BCsLocalizator.getText(
                            BCsResourceManagementUtils.createDummyResourceKey("$$Some Einzelfreigaben in the Anfrage-Anlass %s are not unique.##"),
                            aKulanzAnlassEntity.getBezeichnung()),
                    BCnMessageType.WARNING);
        }

        return isListChanged;
    }


    private void checkAnfrageAnlassLoesung(
            List<BCcKulanzAnlassLoesungEO> aKulanzAnlassLoesungList,
            BCnAnfrageAnlassLoesungTyp aTyp,
            BCcKulanzAnlassEO aKulanzAnlassEntity,
            BCiAnfrageAnlassLoesungItemOTO aSonstigeLoesungItem,
            String aWarningMessage) {
        // verify that 1 Sonstige Loesung is present
        long countOfSonstige = aKulanzAnlassLoesungList.stream().filter(w -> w.getIstSonstigeLoesung() && w.getTyp().equals(aTyp)).count();
        if (countOfSonstige == 0) {
            BCcKulanzAnlassLoesungEO loesungEntity = new BCcKulanzAnlassLoesungEO();
            loesungEntity.setKulanzAnlass(aKulanzAnlassEntity);
            loesungEntity.setIstSonstigeLoesung(true);
            loesungEntity.setIstDefault(aSonstigeLoesungItem.getIstDefault());
            loesungEntity.setBezeichnung(aSonstigeLoesungItem.getBezeichnung());
            loesungEntity.setTyp(aSonstigeLoesungItem.getTyp());
            loesungEntity.setBeschreibung(aSonstigeLoesungItem.getBeschreibung());
            loesungEntity.setAktiv(aSonstigeLoesungItem.getAktiv());
            loesungEntity.setTyp(aSonstigeLoesungItem.getTyp());

            aKulanzAnlassLoesungList.add(loesungEntity);
        }
        else if (countOfSonstige > 1) {
            throw BCsExceptionFactory.localizableException(
                    aWarningMessage,
                    BCnMessageType.WARNING);
        }

        aKulanzAnlassLoesungList.stream()
                .filter(loesung -> !loesung.getAktiv() && loesung.getIstDefault() && loesung.getTyp().equals(aTyp))
                .findFirst()
                .ifPresent(inactiveDefaultLoesung -> inactiveDefaultLoesung.setIstDefault(false));
    }

    /**
     * @param aAnfrageAnlassBenutzerGrpList BenutzerGrp list
     * @return list of BenutzerGrp for PL
     */
    private List<BCiCommonLongAndStringOTO> resolveBenutzerGrpList(final List<BCcRolleEO> aAnfrageAnlassBenutzerGrpList) {
        if (CollectionUtils.isEmpty(aAnfrageAnlassBenutzerGrpList)) {
            return null;
        }

        return aAnfrageAnlassBenutzerGrpList.stream().map(item -> new BCcgdCommonLongAndStringOTO(
                item.getIdRolle(),
                item.getBezeichnung())).collect(Collectors.toList());
    }

    /**
     * @param aAnfrageAnlassLoesungList Loesung list
     * @return list of Loesungen for PL
     */
    private List<BCiAnfrageAnlassLoesungItemOTO> resolveLoesungList(final List<BCcKulanzAnlassLoesungEO> aAnfrageAnlassLoesungList) {
        if (CollectionUtils.isEmpty(aAnfrageAnlassLoesungList)) {
            // only the default item should be returned (new Anlass)
            return getSonstigeItems();
        }

        List<BCiAnfrageAnlassLoesungItemOTO> result = new ArrayList<>(aAnfrageAnlassLoesungList.size());

        for (BCcKulanzAnlassLoesungEO loesungEntity : aAnfrageAnlassLoesungList) {
            BCigdAnfrageAnlassLoesungItemOTO item = new BCcgdAnfrageAnlassLoesungItemOTO();

            Boolean isKulanzAnlassLoesungUsedByKulanz = anfrageAnlassDAO.isAnfrageAnlassLoesungInUse(loesungEntity.getIdKulanzAnlassLoesung());

            item.setDeletePermissionLevel(isKulanzAnlassLoesungUsedByKulanz || loesungEntity.getIstSonstigeLoesung()
                    ? BCnPermissionLevel.DISABLED
                    : BCnPermissionLevel.ENABLED);
            item.setModifyAktivPermissionLevel(loesungEntity.getIstSonstigeLoesung() ? BCnPermissionLevel.DISABLED : BCnPermissionLevel.ENABLED);
            item.setModifyTextsPermissionLevel(isKulanzAnlassLoesungUsedByKulanz || loesungEntity.getIstSonstigeLoesung()
                    ? BCnPermissionLevel.DISABLED
                    : BCnPermissionLevel.ENABLED);
            item.setBezeichnung(loesungEntity.getBezeichnung());
            item.setIdAnfrageAnlassLoesung(loesungEntity.getIdKulanzAnlassLoesung());
            item.setIstDefault(loesungEntity.getIstDefault());
            item.setAktiv(loesungEntity.getAktiv());
            item.setBeschreibung(loesungEntity.getBeschreibung());
            item.setTyp(loesungEntity.getTyp());

            result.add(item);
        }

        return result;
    }

    private List<BCiAnfrageAnlassLoesungItemOTO> getSonstigeItems() {
        List<BCiAnfrageAnlassLoesungItemOTO> list = new ArrayList<>();
        list.add(getSonstigeLoesungItem());
        list.add(getSonstigeBemerkungItem());
        return list;
    }

    /**
     * @return grid item "Sonstige Loesung"
     */
    private BCiAnfrageAnlassLoesungItemOTO getSonstigeLoesungItem() {
        BCigdAnfrageAnlassLoesungItemOTO item = new BCcgdAnfrageAnlassLoesungItemOTO();

        item.setDeletePermissionLevel(BCnPermissionLevel.DISABLED);
        item.setModifyAktivPermissionLevel(BCnPermissionLevel.DISABLED);
        item.setModifyTextsPermissionLevel(BCnPermissionLevel.DISABLED);
        item.setBezeichnung(BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey("$$Sonstige Lösung##")));
        item.setIdAnfrageAnlassLoesung(null);
        item.setIstDefault(false);
        item.setAktiv(true);
        item.setBeschreibung(null);
        item.setTyp(BCnAnfrageAnlassLoesungTyp.LOESUNG);

        return item;
    }

    /**
     * @return grid item "Sonstige Loesung"
     */
    private BCiAnfrageAnlassLoesungItemOTO getSonstigeBemerkungItem() {
        BCigdAnfrageAnlassLoesungItemOTO item = new BCcgdAnfrageAnlassLoesungItemOTO();
        item.setDeletePermissionLevel(BCnPermissionLevel.DISABLED);
        item.setModifyAktivPermissionLevel(BCnPermissionLevel.DISABLED);
        item.setModifyTextsPermissionLevel(BCnPermissionLevel.DISABLED);
        item.setBezeichnung(BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey("$$Sonstige Bemerkung##")));
        item.setIdAnfrageAnlassLoesung(null);
        item.setIstDefault(false);
        item.setAktiv(true);
        item.setBeschreibung(null);
        item.setTyp(BCnAnfrageAnlassLoesungTyp.BEMERKUNG);
        return item;
    }

    @Override
    public List<BCiAnfrageLoesungItemOTO> getAnfrageAnlassLoesungList4Combo(Long aIdAnfrageAnlassLoesung, Long aIdAnfrageAnlass, BCnAnfrageAnlassLoesungTyp aTyp) {
        if (aIdAnfrageAnlass == null) {
            throw BCsExceptionFactory.localizableException(
                    BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey("$$You have to select Anlass first to load data of Loesung.##")),
                    BCnMessageType.WARNING);
        }

        return this.anfrageAnlassDAO.getAnfrageAnlassLoesungList4Combo(aIdAnfrageAnlassLoesung, aIdAnfrageAnlass, aTyp);
    }

    @Override
    public BCcKulanzAnlassEO getKulanzAnlassEntity(Long aIdKulanzAnlass) {
        return this.anfrageAnlassDAO.getKulanzAnlassEntity(aIdKulanzAnlass);
    }

    @Override
    public BCcKulanzAnlassLoesungEO getKulanzAnlassLoesungEntity(final Long aIdKulanzAnlassLoesung) {
        return this.anfrageAnlassDAO.getKulanzAnlassLoesungEntity(aIdKulanzAnlassLoesung);
    }
}
