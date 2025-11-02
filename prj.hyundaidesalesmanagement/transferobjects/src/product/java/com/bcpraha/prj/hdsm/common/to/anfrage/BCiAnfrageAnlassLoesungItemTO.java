package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiSmartDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageAnlassLoesungTyp;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzAnlassLoesungEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

import javax.validation.constraints.Size;

/**
 * <p>
 * Title: {@link BCiAnfrageAnlassLoesungItemTO}
 * </p>
 * <p>
 * Description: Item for the grid "Loesungen" in detail of Anfrage-Anlass
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappl
 * @date 02.05.2023 09:44
 */
public interface BCiAnfrageAnlassLoesungItemTO extends BCiSmartDataObject {
    /**
     * @return {@link BCcKulanzAnlassLoesungEO#getIdKulanzAnlassLoesung()}
     */
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_LOESUNG_ENTITY.ID_KULANZ_ANLASS_LOESUNG__NULLABLE)
    Long getIdAnfrageAnlassLoesung();

    /**
     * @return {@link BCcKulanzAnlassLoesungEO#getBezeichnung()}
     */
    @Size(max = BCcgDbMetadata.KULANZ_ANLASS_LOESUNG_ENTITY.BEZEICHNUNG__LENGTH)
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_LOESUNG_ENTITY.BEZEICHNUNG__NULLABLE)
    String getBezeichnung();

    /**
     * @return {@link BCcKulanzAnlassLoesungEO#getBeschreibung()}
     */
    @Size(max = BCcgDbMetadata.KULANZ_ANLASS_LOESUNG_ENTITY.BESCHREIBUNG__LENGTH)
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_LOESUNG_ENTITY.BESCHREIBUNG__NULLABLE)
    String getBeschreibung();

    /**
     * @return {@link BCcKulanzAnlassLoesungEO#getIstDefault()}
     */
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_LOESUNG_ENTITY.IST_DEFAULT__NULLABLE)
    Boolean getIstDefault();

    /**
     * @return {@link BCcKulanzAnlassLoesungEO#getAktiv()}
     */
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_LOESUNG_ENTITY.AKTIV__NULLABLE)
    Boolean getAktiv();

    /**
     * @return {@link BCcKulanzAnlassLoesungEO#getTyp()}
     */
    @Nullable(value = false)
    BCnAnfrageAnlassLoesungTyp getTyp();
}
