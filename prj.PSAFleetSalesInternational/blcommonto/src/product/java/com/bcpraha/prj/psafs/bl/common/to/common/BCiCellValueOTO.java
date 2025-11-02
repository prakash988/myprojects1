package com.bcpraha.prj.psafs.bl.common.to.common;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiCellValueOTO}
 * </p>
 * <p>
 * Description: The common cell value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 27. 6. 2016 14:26:59
 * @version $Rev$
 */
@PlTO
public interface BCiCellValueOTO<T> extends BCiVersionable, BCiOutputDataObject {

	/**
	 * @return the value
	 */
	T getValue();

	/**
	 * @return the tool tip for the cell value
	 */
	String getTooltip();

	/**
	 * @return It indicates the "dirty" value
	 */
	boolean isDirty();

	/**
	 * @return the permission level for cell value modification
	 */
	BCnPermissionLevel getModificationPermissionLevel();

}
