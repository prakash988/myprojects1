package com.bcpraha.prj.hdsm.bl.core.common;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.common.to.system.BCcgdRechtItemOTO;
import com.bcpraha.prj.hdsm.common.to.system.BCiRechtItemOTO;
import com.bcpraha.prj.hdsm.common.to.system.BCigdRechtItemOTO;

/**
 * <p>
 * Title: {@link BCsRechtHelper}
 * </p>
 * <p>
 * Description: Recht item oto object helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/8/2019 12:49 PM
 */
public class BCsRechtHelper {

	/**
	 * Creates permission item with a given level.
	 *
	 * @param aPermissionLevel permission level to set
	 * @return new permission item
	 */
	public static BCiRechtItemOTO createRechtItem(BCnPermissionLevel aPermissionLevel) {
		BCigdRechtItemOTO rechtItemOTO = new BCcgdRechtItemOTO();
		rechtItemOTO.setPermissionLevel(aPermissionLevel);
		return rechtItemOTO;
	}
}
