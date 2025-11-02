package com.bcpraha.prj.hdsm.common.to.anfrage;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiAnfrageBezugInfoOTO}
 * </p>
 * <p>
 * Description: AnfrageBezugInfoOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 03-10-2023 14:15
 */
@PlTO
public interface BCiAnfrageBezugInfoOTO extends BCiOutputDataObject {
	/**
	 * Gets bezug list.
	 *
	 * @return the bezug list
	 */
	List<BCiAnfrageBezugItemOTO> getBezugList();

	/**
	 * Gets import permission.
	 *
	 * @return the import permission
	 */
	BCnPermissionLevel getImportPermission();

	/**
	 * Gets import permission.
	 *
	 * @return the modify permission
	 */
	BCnPermissionLevel getModifyPermission();
}
