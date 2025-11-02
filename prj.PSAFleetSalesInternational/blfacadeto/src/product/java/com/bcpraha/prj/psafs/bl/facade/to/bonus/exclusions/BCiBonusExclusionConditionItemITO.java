package com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiBonusExclusionConditionItemITO}
 * </p>
 * <p>
 * Description: Bonus exclusion condition item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.08.2021 9:24
 */
@PlTO
public interface BCiBonusExclusionConditionItemITO extends BCiInputDataObject {

	/**
	 * @return item id
	 */
	BCcDataId getItemId();

	/**
	 * @return exclusion description
	 */
	String getExclusionDescription();

}
