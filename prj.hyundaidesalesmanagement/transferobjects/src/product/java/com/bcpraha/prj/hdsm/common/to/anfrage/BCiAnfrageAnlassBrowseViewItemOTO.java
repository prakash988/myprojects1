package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageTypProgramCode;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzAnlassEO;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCiAnfrageAnlassBrowseViewItemOTO}
 * </p>
 * <p>
 * Description: Kulanz Anlass Browse View Item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 26.04.2023 16:51
 */
@PlTO(idProperty = "idAnfrageAnlass")
@BlTO
public interface BCiAnfrageAnlassBrowseViewItemOTO extends BCiOutputDataObject {
    /**
     * @return identifier of Kulanz-Anlass
     */
    Long getIdAnfrageAnlass();

    /**
     * @return identifier of Kulanz-Typ
     */
    BCnAnfrageTypProgramCode getAnfrageTypCode();

    /**
     *  @return identification of the parental Kulanz-Typ
     */
    String getAnfrageTypBezeichnung();

    /**
     * @return {@link BCcKulanzAnlassEO#getAktiv()}
     */
    Boolean getAktiv();

    /**
     * @return {@link BCcKulanzAnlassEO#getBezeichnung()}
     */
    String getBezeichnung();


    /**
     * @return {@link BCcKulanzAnlassEO#getCreateDate()}
     */
    Date getCreateDate();

    /**
     * @return {@link BCcKulanzAnlassEO#getCreateUser()}
     */
    String getCreateUser();

    /**
     * @return {@link BCcKulanzAnlassEO#getDatumVorbereitet()}
     */
    Date getDatumVorbereitet();

    /**
     * @return {@link BCcKulanzAnlassEO#getBenutzerAlsVorbereitet()}
     */
    Long getIdBenutzerAlsVorbereitet();

    /**
     * @return {@link BCcKulanzAnlassEO#getBenutzerAlsVorbereitet()}
     */
    String getBenutzerAlsVorbereitet();

    /**
     * @return {@link BCcKulanzAnlassEO#getIstGeprueft()}
     */
    Boolean getIstGeprueft();

    /**
     * @return {@link BCcKulanzAnlassEO#getDatumGeprueft()}
     */
    Date getDatumGeprueft();

    /**
     * @return {@link BCcKulanzAnlassEO#getBenutzerAlsGeprueftDurch()}
     */
    String getBenutzerAlsGeprueftDurch();

    /**
     * @return permission for direct changing of the field "Geprueft" in the view mode
     */
    BCnPermissionLevel getModifyGeprueftPermissionLevel();

    /**
     * @return true if this Anfrage-Anlass is used by some Anfrage - so that deletion is not permitted
     */
    Boolean getIsAnlassUsedByKulanz();

    /**
     * @return permission for removal of this Anlass
     */
    BCnPermissionLevel getDeleteAnlassPermissionLevel();

    /**
     * @return change date of this Anfrage-Anlass
     */
    Date getChangeDate();

    /**
     * @return change timestamp of this Anfrage-Anlass
     */
    Long getChangeTimestamp();



}
