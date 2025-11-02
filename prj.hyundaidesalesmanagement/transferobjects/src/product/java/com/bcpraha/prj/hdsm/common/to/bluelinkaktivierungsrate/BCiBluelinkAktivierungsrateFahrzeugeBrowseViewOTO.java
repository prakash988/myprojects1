package com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiBluelinkAktivierungsrateFahrzeugeBrowseViewOTO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author radka.kolembusova
 * @date 22.06.2023
 */
@PlTO
public interface BCiBluelinkAktivierungsrateFahrzeugeBrowseViewOTO extends BCiBaseDataListOTO<BCiBluelinkAktivierungsrateFahrzeugeBrowseViewItemOTO> {

	/**
	 * Indicates whether a list of haendlers can be exported
	 *
	 * @return permission level for the user list exporting
	 */
	BCnPermissionLevel getBluelinkAktivierungsrateFahrzeugeListExportPermissionLevel();
}

