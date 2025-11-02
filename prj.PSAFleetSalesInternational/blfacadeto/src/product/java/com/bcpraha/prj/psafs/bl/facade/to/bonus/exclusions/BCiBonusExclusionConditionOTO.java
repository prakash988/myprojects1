package com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusExclusionType;

/**
 * <p>
 * Title: {@link BCiBonusExclusionConditionOTO}
 * </p>
 * <p>
 * Description: Bonus exclusion common condition OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.08.2021 15:04
 */
@PlTO
public interface BCiBonusExclusionConditionOTO extends BCiOutputDataObject {

	/*
	 * There are no @Nullable annotations because of the client needs
	 */

	/**
	 * @return exclusion type
	 */
	BCnBonusExclusionType getExclusionType();

	/**
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * @return valid until
	 */
	Date getValidUntil();

	/**
	 * @return bonus exclusion condition permission level
	 */
	BCnPermissionLevel getBonusExclusionConditionPermissionLevel();
}
