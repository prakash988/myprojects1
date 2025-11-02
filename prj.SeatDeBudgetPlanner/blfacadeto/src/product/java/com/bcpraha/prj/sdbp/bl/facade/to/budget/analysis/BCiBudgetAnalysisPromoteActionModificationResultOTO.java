package com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiBudgetAnalysisPromoteActionModificationResultOTO}
 * </p>
 * <p>
 * Description: Budget analysis
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.04.2021 11:18
 */
@PlTO
public interface BCiBudgetAnalysisPromoteActionModificationResultOTO extends BCiOutputDataObject {

	/**
	 * @return current protocol action item
	 */
	@Valid
	BCiBudgetAnalysisPromoteActionItemOTO getCurrentPromoteActionItem();

}
