package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzAnlassEO;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCiAnfrageAnlassInfoOTO}
 * </p>
 * <p>
 * Description: Anfrage Anlass data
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
@PlTO(idProperty = "idAnfrageAnlass")
public interface BCiAnfrageAnlassInfoOTO extends BCiOutputDataObject, BCiAnfrageAnlassInfoTO<BCiCommonLongAndStringOTO, BCiAnfrageAnlassLoesungItemOTO> {
    /**
     * @return {@link BCcKulanzAnlassEO#getCreateDate()}
     */
    Date getCreateDate();

    /**
     * @return {@link BCcKulanzAnlassEO#getCreateUser())}
     */
    String getCreateUserFullName();

    /**
     * @return {@link BCcKulanzAnlassEO#getDatumVorbereitet()}
     */
    Date getDatumVorbereitet();

    /**
     * @return {@link BCcKulanzAnlassEO#getBenutzerAlsVorbereitet()}
     */
    String getBenutzerAlsVorbereitet();

    BCnPermissionLevel getAnfrageAnlassModifyPermission();

    BCnPermissionLevel getAnfrageAnlassDefineFieldsPermission();

}
