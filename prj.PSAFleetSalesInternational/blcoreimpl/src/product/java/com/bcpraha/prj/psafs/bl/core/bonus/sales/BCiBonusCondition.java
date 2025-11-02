package com.bcpraha.prj.psafs.bl.core.bonus.sales;

import java.util.Date;

import com.bcpraha.prj.psafs.bl.core.bonus.BCnBonusSaleEvaluationResultType;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcSaleEO;

/**
 * <p>
 * Title: {@link BCiBonusCondition}
 * </p>
 * <p>
 * Description: Bonus condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.03.2022 16:39
 */
public interface BCiBonusCondition {

	/**
	 * @param aSaleEO sale EO
	 * @param aReferenceDate reference date
	 * @return evaluation type
	 */
	BCnBonusSaleEvaluationResultType evaluateCondition(BCcSaleEO aSaleEO, Date aReferenceDate);

}
