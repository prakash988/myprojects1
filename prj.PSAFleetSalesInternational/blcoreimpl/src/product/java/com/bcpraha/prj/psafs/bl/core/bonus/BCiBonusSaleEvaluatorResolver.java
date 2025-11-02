package com.bcpraha.prj.psafs.bl.core.bonus;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiBonusSaleEvaluatorResolver}
 * </p>
 * <p>
 * Description: Bonus evaluation provider cache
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
public interface BCiBonusSaleEvaluatorResolver {

	/**
	 * Bonus evaluation provider
	 *
	 * @param aBonusId bonus id
	 * @return bonus evaluation provider
	 */
	BCiBonusSaleEvaluator getBonusSaleEvaluator(BCcDataId aBonusId);

}
