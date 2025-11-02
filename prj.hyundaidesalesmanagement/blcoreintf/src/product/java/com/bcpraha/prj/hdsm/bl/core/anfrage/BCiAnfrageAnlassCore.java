package com.bcpraha.prj.hdsm.bl.core.anfrage;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageAnlassLoesungTyp;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageTypProgramCode;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.common.to.anfrage.*;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringITO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonString4ComboOTO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzAnlassEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzAnlassLoesungEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzTypEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRolleEO;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.function.Supplier;

/**
 * <p>
 * Title: {@link BCiAnfrageAnlassCore}
 * </p>
 * <p>
 * Description: Anfrage anlass core
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 27.04.2023 12:03
 */
public interface BCiAnfrageAnlassCore {

    /**
     * browse data
     * @param aDataFilter, filter settings
     * @return
     */
    BCigdAnfrageAnlassBrowseViewOTO getBrowseData(BCiDataFilterITO<?> aDataFilter,BCiSessionBenutzer aSessionBenutzer);

    /**
     * browse item count
     * @param aDataFilter, filter settings
     * @return
     */
    Long getBrowseItemListCount(BCiDataFilterITO<?> aDataFilter);

    /**
     * Update value of "Geprueft" by request from PL
     *
     * @param aRequest request from PL
     */
    void updateGeprueftForAnfrageAnlass(BCiAnfrageAnlassGeprueftUpdateRequestITO aRequest, BCiSessionBenutzer aSessionBenutzer);

    /**
     * @return list of Anfrage types for combo in browse list filter
     */
    List<BCiCommonString4ComboOTO> getKulanzTypList4Combo();

    /**
     * @param aRequest request for deletion of certain Anfrage-Anlass
     */
    void deleteKulanzAnlass(BCiAnfrageAnlassDeleteRequestITO aRequest);

    /**
     * @param aIdAnfrageAnlass identifier of Anfrage-Anlass
     * @return data for detail of Anfrage-Anlass
     */
    @Transactional(readOnly = true, rollbackFor = Throwable.class)
    BCiAnfrageAnlassInfoOTO getAnfrageAnlassBasicInfo(Long aIdAnfrageAnlass);

    /**
     * @param aAnfrageTypProgramCode Kulanz-Typ
     * @return default data for empty new Kulanz-Anlass detail
     */
    BCiAnfrageAnlassInfoOTO getAnfrageAnlassTemplate4NewAnlass(BCnAnfrageTypProgramCode aAnfrageTypProgramCode);

    /**
     * @param aIdAnfrageAnlass copied Kulanz-Anlass
     * @return data for new Kulanz-Anlass based on the given Kulanz-Anlass (identified by ID in parameter)
     */
    BCiAnfrageAnlassInfoOTO getAnfrageAnlassTemplate4CopiedAnlass(Long aIdAnfrageAnlass);

    /**
     * @param aUserRole list of user roles
     * @return list of items for the combo (e.g. Empfaenger-Liste)
     */
    List<BCiCommonLongAndStringOTO> getBenutzerRolleList4Combo(final BCnBenutzerRolle... aUserRole);

    /**
     * @param aIdAnfrageAnlass {@link BCcKulanzAnlassEO#getIdKulanzAnlass()}
     * @return entity identified by the specified ID
     */
    BCcKulanzAnlassEO getAnfrageAnlassEntity(Long aIdAnfrageAnlass);

    /**
     * @param aAnfrageTypProgramCode Anfrage-Typ program code
     * @return Anfrage-Typ entity
     */
    BCcKulanzTypEO getAnfrageTyp(BCnAnfrageTypProgramCode aAnfrageTypProgramCode);

    /**
     * @param aKulanzAnlassEO entity to be inserted
     * @return identifier of the newly created entity
     */
    Long insertKulanzAnlass(BCcKulanzAnlassEO aKulanzAnlassEO);

    /**
     * @param aKulanzAnlassEO entity to be updated
     */
    void updateKulanzAnlass(BCcKulanzAnlassEO aKulanzAnlassEO);

    /**
     * @param aIdAnfrageAnlass identifier of Anfrage-Anlass
     * @return true if Anfrage-Anlass is already used by some Kulanz, false otherwise
     */
    boolean isAnfrageAnlassInUse(Long aIdAnfrageAnlass);

    /**
     * Merge request from PL into the entity
     *
     * @param aAnfrageAnlassEntity Kulanz Anfrage entity as target of merge operation
     * @param aLoesungList        Loesung list coming from PL
     */
    void mergeAnfrageAnlassLoesungList(
            BCcKulanzAnlassEO aAnfrageAnlassEntity,
            List<BCiAnfrageAnlassLoesungItemITO> aLoesungList);

    /**
     * @param aIdKulanzAnlass identifier of this Anfrage-Anlass
     * @param aKulanzTyp      tested Anfrage-Typ
     * @param aBezeichnung    tested Bezeichnung
     * @return true if there is different Anfrage-Anlass than this with the same  Kulanz-Typ and Bezeichnung
     */
    boolean existsAnfrageAnlassWithName(Long aIdKulanzAnlass, BCcKulanzTypEO aKulanzTyp, String aBezeichnung);

    /**
     * Merge request from PL into the entity
     *
     * @param aKulanzAnlassEntity Kulanz Anlass entity as target of merge operation
     * @param aEinzelfreigabeList Einzelfreigabe list coming from PL
     * @param aRolleList    Rolle List to process
     * @return true if Einzelfreigabe-List was changed, false otherwise (no change was necessary)
     */
    boolean mergeAnfrageAnlassRolleList(
            BCcKulanzAnlassEO aKulanzAnlassEntity,
            List<BCiCommonLongAndStringITO> aEinzelfreigabeList,
            Supplier<List<BCcRolleEO>> aRolleList);

    /**
     * @param aIdAnfrageAnlass identifier of selected Anlass
     * @return list of options for combobox "Loesung"
     */
    List<BCiAnfrageLoesungItemOTO> getAnfrageAnlassLoesungList4Combo(Long aIdAnfrageAnlassLoesung, Long aIdAnfrageAnlass, BCnAnfrageAnlassLoesungTyp aTyp);

    /**
     * @param aIdKulanzAnlass {@link BCcKulanzAnlassEO#getIdKulanzAnlass()}
     * @return entity identified by the specified ID
     */
    BCcKulanzAnlassEO getKulanzAnlassEntity(Long aIdKulanzAnlass);

    /**
     * @param aIdKulanzAnlassLoesung identifier of Kulanz-Anlass-Loesung
     * @return entity of the given identifier
     */
    BCcKulanzAnlassLoesungEO getKulanzAnlassLoesungEntity(Long aIdKulanzAnlassLoesung);
}
