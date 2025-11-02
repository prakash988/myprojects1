package com.bcpraha.prj.psafs.bl.core.bonus;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiBonusSaleEvaluator}
 * </p>
 * <p>
 * Description: Bonus evaluation provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.03.2022 15:56
 */
public interface BCiBonusSaleEvaluator {

	/**
	 * @param aSaleId sale id
	 * @return bonus evaluation type
	 */
	BCnBonusSaleEvaluationResultType evaluateSale(BCcDataId aSaleId);

}
