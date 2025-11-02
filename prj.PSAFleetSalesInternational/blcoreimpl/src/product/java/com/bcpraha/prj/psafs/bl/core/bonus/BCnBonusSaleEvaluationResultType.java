package com.bcpraha.prj.psafs.bl.core.bonus;

import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusSalesEvaluationType;

/**
 * <p>
 * Title: {@link BCnBonusSaleEvaluationResultType}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.04.2022 15:28
 */
public enum BCnBonusSaleEvaluationResultType {

	INVALID(null),
	COUNTED(BCnBonusSalesEvaluationType.COUNTED),
	VALID(BCnBonusSalesEvaluationType.PAID);

	private final BCnBonusSalesEvaluationType bonusSalesEvaluationType;

	BCnBonusSaleEvaluationResultType(BCnBonusSalesEvaluationType aBonusSalesEvaluationType) {
		bonusSalesEvaluationType = aBonusSalesEvaluationType;
	}

	/**
	 * @return bonus sales evaluation type
	 */
	public BCnBonusSalesEvaluationType getBonusSalesEvaluationType() {
		return bonusSalesEvaluationType;
	}
}
