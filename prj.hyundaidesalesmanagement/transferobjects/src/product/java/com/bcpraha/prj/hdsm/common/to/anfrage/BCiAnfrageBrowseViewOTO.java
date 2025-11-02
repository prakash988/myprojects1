package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiAnfrageBrowseViewOTO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 18-05-2023 17:29
 */
public interface BCiAnfrageBrowseViewOTO extends BCiBaseDataListOTO<BCiAnfrageBrowseViewItemOTO> {

	/**
	 * Indicates whether a list of haendlers can be exported
	 *
	 * @return permission level for the user list exporting
	 */

	BCnPermissionLevel getAnfrageListExportPermissionLevel();
}
