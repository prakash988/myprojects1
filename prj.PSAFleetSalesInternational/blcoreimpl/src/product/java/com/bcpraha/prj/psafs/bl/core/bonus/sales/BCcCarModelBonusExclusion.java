package com.bcpraha.prj.psafs.bl.core.bonus.sales;

import java.util.Set;
import java.util.stream.Collectors;

import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusExclusionEO;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcSaleEO;

/**
 * <p>
 * Title: {@link BCcCarModelBonusExclusion}
 * </p>
 * <p>
 * Description: Car model bonus exclusion
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.04.2022 18:54
 */
public class BCcCarModelBonusExclusion extends BCcCommonBonusExclusion {

	private final Set<String> excludedCarModelVersionCodeSet;

	/**
	 * @param aBonusExclusionEO bonus exclusion
	 */
	public BCcCarModelBonusExclusion(BCcBonusExclusionEO aBonusExclusionEO) {
		super(aBonusExclusionEO);

		excludedCarModelVersionCodeSet = aBonusExclusionEO.getBonusExcludedCarModelCollection().stream()
				.flatMap(e -> e.getCarModel().getCarModelVersionCollection().stream())
				.map(e -> e.getExternalCarModelVersion().getCarModelVersionCode())
				.collect(Collectors.toSet());
	}

	@Override
	protected boolean validateExclusion(BCcSaleEO aSaleEO) {

		String carModelVersionCode = aSaleEO.getCarModelVersionCode();
		return carModelVersionCode == null || !excludedCarModelVersionCodeSet.contains(carModelVersionCode);
	}
}
