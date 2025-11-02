package com.bcpraha.prj.psafs.bl.core.bonus.sales;

import java.util.Date;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.prj.psafs.bl.core.bonus.BCnBonusSaleEvaluationResultType;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcSaleEO;

/**
 * <p>
 * Title: {@link BCcCarModelBonusBonusCondition}
 * </p>
 * <p>
 * Description: Car model bonus bonus condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.04.2022 20:10
 */
public class BCcCarModelBonusBonusCondition implements BCiBonusCondition {

	private final Set<String> carModelVersionCodeSet;

	/**
	 * @param aBonusEO bonus exclusion
	 */
	public BCcCarModelBonusBonusCondition(BCcBonusEO aBonusEO) {
		carModelVersionCodeSet = aBonusEO.getBonusCarModelCollection().stream()
				.flatMap(e -> e.getCarModel().getCarModelVersionCollection().stream())
				.map(e -> e.getExternalCarModelVersion().getCarModelVersionCode())
				.collect(Collectors.toSet());
	}

	@Override
	public BCnBonusSaleEvaluationResultType evaluateCondition(BCcSaleEO aSaleEO, Date aReferenceDate) {

		String carModelVersionCode = aSaleEO.getCarModelVersionCode();
		if (StringUtils.isEmpty(carModelVersionCode)) {
			return BCnBonusSaleEvaluationResultType.INVALID;
		}

		return carModelVersionCodeSet.contains(carModelVersionCode)
				? BCnBonusSaleEvaluationResultType.VALID
				: BCnBonusSaleEvaluationResultType.INVALID;
	}
}
