package com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiBonusExclusionConditionItemOTO}
 * </p>
 * <p>
 * Description: Bonus exclusion item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.08.2021 15:09
 */
@PlTO
public interface BCiBonusExclusionConditionItemOTO extends BCiOutputDataObject {

	/**
	 * @return description
	 */
	String getExclusionDescription();

	/**
	 * @return createdByUserName
	 */
	String getCreatedByUserName();

	/**
	 * @return createdAt
	 */
	Date getCreatedAt();

	/**
	 * @return changedByUserName
	 */
	String getChangedByUserName();

	/**
	 * @return changedAt
	 */
	Date getChangedAt();

	/**
	 * @return the permission level for removing the item from the list
	 */
	BCnPermissionLevel getExclusionItemRemovalPermissionLevel();

}
