package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiSmartDataObject;
import com.bcpraha.common.common.datamng.annotation.DisableValidation;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageTypProgramCode;
import com.bcpraha.prj.hdsm.bl.common.common.BCnAdminInternAllClassification;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiVersionable;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzAnlassEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

import javax.validation.constraints.Size;
import java.util.List;

/**
 * <p>
 * Title: {@link BCiAnfrageAnlassInfoTO}
 * </p>
 * <p>
 * Description: Anfrage Anlass data - common properties for ITO and OTO.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 02.05.2023 09:37
 */
public interface BCiAnfrageAnlassInfoTO <LongAndString extends BCiCommonLongAndStringTO, LoesungItem extends BCiAnfrageAnlassLoesungItemTO>
        extends BCiSmartDataObject, BCiVersionable {
    /**
     * @return {@link BCcKulanzAnlassEO#getIdKulanzAnlass()}
     */
    Long getIdAnfrageAnlass();

    /**
     * @return identification of the parental Anfrage-Typ
     */
    @Nullable(value = false)
    BCnAnfrageTypProgramCode getAnfrageTypProgramCode();


    /**
     * @return {@link BCcKulanzAnlassEO#getAktiv()}
     */
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.AKTIV__NULLABLE)
    Boolean getAktiv();

    /**
     * @return {@link BCcKulanzAnlassEO#getIstDefaultFuerHdl()}
     */
    Boolean getIstDefaultFuerHdl();


    /**
     * @return {@link BCcKulanzAnlassEO#getBezeichnung()}
     */
    @Size(max = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.BEZEICHNUNG__LENGTH)
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.BEZEICHNUNG__NULLABLE)
    String getBezeichnung();

    /**
     * @return {@link BCcKulanzAnlassEO#getBenutzerGrpAlsZustFreig()}
     */
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.ID_BENUTZER_GRP_ALS_ZUST_FREIG__NULLABLE)
    LongAndString getBenutzerGrpAlsZustFreig();

    /**
     * @return set of Loesungen for this Anlass
     */
    List<LoesungItem> getLoesungList();

    /**
     * @return list of Einzelfreigaben for this Anlass
     */
    List<LongAndString> getEinzelfreigabeList();

    /**
     * @return {@link BCcKulanzAnlassEO#getBenutzerGrpAlsZustDefault()}
     */
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.ID_BENUTZER_GRP_ALS_ZUST_DT__NULLABLE)
    LongAndString getBenutzerGrpAlsZustDefault();


    /**
     * @return list of ErstellungList for this Anlass
     */
    List<LongAndString> getErstellungList();

    /**
     * @return list of SichtbarkeitList for this Anlass
     */
    BCnAdminInternAllClassification getSichtbarkeit();


    /**
     * @return list of BearbeitungList for this Anlass
     */
    List<LongAndString> getBearbeitungList();
}
