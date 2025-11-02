package com.bcpraha.prj.psafs.bl.core.bonus.sales;

import java.util.Date;

import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusExclusionConditionType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusExclusionType;
import com.bcpraha.prj.psafs.bl.core.bonus.BCnBonusSaleEvaluationResultType;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusExclusionEO;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcSaleEO;

/**
 * <p>
 * Title: {@link BCcCommonBonusExclusion}
 * </p>
 * <p>
 * Description: Abstract bonus exclusion
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.03.2022 15:46
 */
public abstract class BCcCommonBonusExclusion implements BCiBonusCondition {

	private final BCcDateRange validPeriod;
	private final BCnBonusExclusionType bonusExclusionType;
	private final BCnBonusExclusionConditionType bonusExclusionConditionType;

	/**
	 * @param aBonusExclusionEO bonus exclusion
	 */
	public BCcCommonBonusExclusion(BCcBonusExclusionEO aBonusExclusionEO) {
		validPeriod = BCcDateRange.of(aBonusExclusionEO.getValidSince(), aBonusExclusionEO.getValidUntil());
		bonusExclusionType = aBonusExclusionEO.getBonusExclusionType();
		bonusExclusionConditionType = aBonusExclusionEO.getBonusExclusionConditionType();
	}

	/**
	 * @param aSaleEO sales
	 * @param aReferenceDate reference date
	 * @return evaluation type
	 */
	public BCnBonusSaleEvaluationResultType evaluateCondition(BCcSaleEO aSaleEO, Date aReferenceDate) {

		boolean isExclusionRelevant = resolveIsExclusionRelevant(aReferenceDate);
		if (!isExclusionRelevant) {
			return BCnBonusSaleEvaluationResultType.VALID;
		}
		boolean isValid = validateExclusion(aSaleEO);
		if (isValid) {
			return BCnBonusSaleEvaluationResultType.VALID;
		}

		BCnBonusExclusionType bonusExclusionType = getBonusExclusionType();
		if (BCnBonusExclusionType.NOT_COUNTED.equals(bonusExclusionType)) {
			return BCnBonusSaleEvaluationResultType.INVALID;
		}
		return BCnBonusSaleEvaluationResultType.COUNTED;
	}

	protected final boolean resolveIsExclusionRelevant(Date aReferenceDate) {
		if (aReferenceDate == null) {
			return true;
		}

		BCcDateRange validPeriod = getValidPeriod();

		return BCsCommonUtils.resolveIsInDateRange(validPeriod, aReferenceDate);
	}

	protected abstract boolean validateExclusion(BCcSaleEO aSaleEO);

	protected final BCcDateRange getValidPeriod() {
		return validPeriod;
	}

	protected final BCnBonusExclusionType getBonusExclusionType() {
		return bonusExclusionType;
	}

	protected final BCnBonusExclusionConditionType getBonusExclusionConditionType() {
		return bonusExclusionConditionType;
	}
}
