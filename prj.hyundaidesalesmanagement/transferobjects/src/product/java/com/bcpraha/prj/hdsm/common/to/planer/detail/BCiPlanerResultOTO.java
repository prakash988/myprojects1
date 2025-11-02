package com.bcpraha.prj.hdsm.common.to.planer.detail;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiPlanerResultOTO}
 * </p>
 * <p>
 * Description: Common interface for LW/VFW planer data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 04.04 16:02:53
 */
public interface BCiPlanerResultOTO extends BCiOutputDataObject {

	/**
	 * Gets Ausnahmegenehmigung creation permission level
	 *
	 * @return Ausnahmegenehmigung creation permission level
	 */
	BCnPermissionLevel getAusnahmegenehmigungCreatePermissionLevel();

	/**
	 * Gets Ausnahmegenehmigung view permission level
	 *
	 * @return Ausnahmegenehmigung view permission level
	 */
	BCnPermissionLevel getAusnahmegenehmigungViewPermissionLevel();

	/**
	 * Gets Ausnahmegenehmigung modification permission level
	 *
	 * @return Ausnahmegenehmigung modification permission level
	 */
	BCnPermissionLevel getAusnahmegenehmigungModificationPermissionLevel();

}
