package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiAnfrageDefaultInfoOTO}
 * </p>
 * <p>
 * Description: : Default preset for the anfrage creation dialog
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 23-06-2023 13:00
 */
@PlTO
public interface BCiAnfrageDefaultInfoOTO  extends BCiOutputDataObject {
	/**
	 * @return default value of Dealer
	 */
	BCiHaendlerWithNameShortInfoOTO getHaendlerInfo();
	/**
	 * Gets haendler field permisssion level.
	 *
	 * @return the haendler field permisssion level
	 */
	BCnPermissionLevel getHaendlerFieldPermisssionLevel();

	/**
	 * Gets other field permisssion level.
	 *
	 * @return the other field permisssion level
	 */
	BCnPermissionLevel getOtherFieldPermisssionLevel();

	/**
	 * Gets emp faenger modification permisssion level.
	 *
	 * @return the emp faenger modification permisssion level
	 */
	BCnPermissionLevel getEmpFaengerModificationPermisssionLevel();
}
