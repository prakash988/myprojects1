package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiAnfrageAnlassBrowseViewOTO}
 * </p>
 * <p>
 * Description: Anfrage Anlass Browse View OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 26.04.2023 17:00
 */
@PlTO
public interface BCiAnfrageAnlassBrowseViewOTO extends BCiBaseDataListOTO<BCiAnfrageAnlassBrowseViewItemOTO> {

    /**
     * Indicates whether a list of haendlers can be exported
     *
     * @return permission level for the user list exporting
     */
    BCnPermissionLevel getAnfrageAnlassListExportPermissionLevel();
}