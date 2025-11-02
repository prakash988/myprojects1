package com.bcpraha.prj.hdsm.bl.facade.anfrage;

import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnAnfrageAnlassGridViewType;
import com.bcpraha.prj.hdsm.common.to.anfrage.*;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonString4ComboOTO;
import org.springframework.transaction.annotation.Transactional;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import java.util.List;

/**
 * <p>
 * Title: {@link BCiAnfrageAnlassFacade}
 * </p>
 * <p>
 * Description: Anfrage Anlass Facade interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 26.04.2023 14:12
 */
public interface BCiAnfrageAnlassFacade {

    @Valid
    @ValidTO
    @Transactional(readOnly = true)
    BCnAnfrageAnlassGridViewType modifyViewType(BCnAnfrageAnlassGridViewType aViewType);

    /**
     * Get browse data for Meine fahrzeuge
     *
     * @param aDataFilter Data filter
     * @return browse data for Meine fahrzeuge
     */
    @NotNull
    @Valid
    @ValidTO
    BCigdAnfrageAnlassBrowseViewOTO getBrowseData(@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

    /**
     * Update value of "Geprueft" by request from PL
     *
     * @param aRequest request from PL
     */
    void updateGeprueftForAnfrageAnlass(@Valid @ValidTO BCiAnfrageAnlassGeprueftUpdateRequestITO aRequest);

    /**
     * @param aFilter data filter
     * @return process identifier.
     */
    @NotNull
    String getAnfrageAnlassBrowseExportAsyncProcess(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

    /**
     * @return list of Anfrage-Typ for combobox
     */
    @Valid
    @ValidTO
    @Transactional(readOnly = true, rollbackFor = Throwable.class)
    List<BCiCommonString4ComboOTO> getAnfrageTypList4Combo();

    /**
     * @param aRequest request for deletion of certain Anfrage-Anlass
     */
    void deleteAnfrageAnlass(@Valid @ValidTO BCiAnfrageAnlassDeleteRequestITO aRequest);

    /**
     * @param aIdAnfrageAnlass identifier of Anfrage-Anlass
     * @return data for detail of Anfrage-Anlass
     */
    @Valid
    @ValidTO
    @Transactional(readOnly = true, rollbackFor = Throwable.class)
    BCiAnfrageAnlassInfoOTO getAnfrageAnlassBasicInfo(@Valid Long aIdAnfrageAnlass);

    /**
     * @param aRequestITO request for data
     * @return Anfrage-Anlass item initialized for adding of new Anfrage-Anlass (according to the parameter either initialized
     * 		according to the copied Anlass or empty)
     */
    @Transactional(readOnly = true, rollbackFor = Throwable.class)
    BCiAnfrageAnlassInfoOTO getAnfrageAnlassTemplateForNew(@Valid @ValidTO BCiAnfrageAnlassTemplateRequestITO aRequestITO);


    /**
     * @param aRequest data from PL
     * @return identifier of the newly inserted Anfrage-Anlass
     */
    @Valid
    @ValidTO
    Long insertAnfrageAnlass(@Valid @ValidTO BCiAnfrageAnlassInfoITO aRequest);

    /**
     * @return list of user groups to be selected as Einzelfreigabe role
     */
    @Valid
    @ValidTO
    @Transactional(readOnly = true, rollbackFor = Throwable.class)
    List<BCiCommonLongAndStringOTO> getBenutzerRolleList4EinzelfreigabeCombo();


    /**
     * getSichtbarkeitList
     * @return
     */
    @Valid
    @ValidTO
    @Transactional(readOnly = true, rollbackFor = Throwable.class)
    List<BCiLocalizedEnumOTO> getSichtbarkeitList();

    /**
     * getBenutzerGrpList4ErstellungCombo
     * @return
     */
    @Valid
    @ValidTO
    @Transactional(readOnly = true, rollbackFor = Throwable.class)
    List<BCiCommonLongAndStringOTO> getBenutzerRolleList4ErstellungCombo();

    /**
     * @return list user user roles for the combobox "Zustaendigkeit fuer status Freigegeben"
     */
    @Valid
    @ValidTO
    @Transactional(readOnly = true, rollbackFor = Throwable.class)
    List<BCiCommonLongAndStringOTO> getBenutzerRolleList4ZustaendigkeitCombo();
    /**
     * getBenutzerGrpList4BearbeitungCombo
     * @return
     */
    @Valid
    @ValidTO
    @Transactional(readOnly = true, rollbackFor = Throwable.class)
    List<BCiCommonLongAndStringOTO> getBenutzerRolleList4BearbeitungCombo();

    /**
     * @param aRequest data from PL
     */
    void updateAnfrageAnlass(@Valid @ValidTO BCiAnfrageAnlassInfoITO aRequest);
}
