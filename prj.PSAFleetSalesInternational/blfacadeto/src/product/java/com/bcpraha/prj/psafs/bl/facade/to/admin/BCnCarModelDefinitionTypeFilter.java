package com.bcpraha.prj.psafs.bl.facade.to.admin;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCarModelDefinitionTypeFilter}
 * </p>
 * <p>
 * Description: Car model mandant group filter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.01.2023 13:58
 */
@PlEnum(generateConstants = true)
public enum BCnCarModelDefinitionTypeFilter implements BCiLocalizedEnumItem {

	ALL("All", BCrgPSAFSBundle.ADMIN_ENUM_CARMODELDEFINITIONTYPEFILTER_ALL, null),
	PSA(
			"PSA",
			BCrgPSAFSBundle.ADMIN_ENUM_CARMODELDEFINITIONTYPEFILTER_PSA,
			BCnCarModelDefinitionType.PSA),
	FCA(
			"FCA",
			BCrgPSAFSBundle.ADMIN_ENUM_CARMODELDEFINITIONTYPEFILTER_FCA,
			BCnCarModelDefinitionType.FCA);

	private final String text;
	private final BCiResourceKey localizationKey;
	private final BCnCarModelDefinitionType carModelDefinitionType;

	BCnCarModelDefinitionTypeFilter(
			String aText,
			BCiResourceKey aLocalizationKey,
			BCnCarModelDefinitionType aCarModelDefinitionType) {
		text = aText;
		localizationKey = aLocalizationKey;
		carModelDefinitionType = aCarModelDefinitionType;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return name();
	}

	/**
	 * @return car model definition
	 */
	public BCnCarModelDefinitionType getCarModelDefinitionType() {
		return carModelDefinitionType;
	}
}