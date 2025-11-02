package com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions;

import java.util.List;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiBonusExclusionListConditionOTO}
 * </p>
 * <p>
 * Description: Bonus exclusion list condition OTO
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
public interface BCiBonusExclusionListConditionOTO<T extends BCiBonusExclusionConditionItemOTO> extends BCiBonusExclusionConditionOTO {

	/**
	 * @return item list
	 */
	List<T> getItemList();

	/**
	 * @return the permission level for adding the item to the list
	 */
	BCnPermissionLevel getExclusionItemAddingPermissionLevel();

}
