package com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiBudgetAnalysisPromoteActionTypeBudgetGroupOTO}
 * </p>
 * <p>
 * Description: Budget analysis promote action type budget group OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.07.2021 10:40
 */
@PlTO
public interface BCiBudgetAnalysisPromoteActionTypeBudgetGroupOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return is checked
	 */
	boolean isSelected();

}
