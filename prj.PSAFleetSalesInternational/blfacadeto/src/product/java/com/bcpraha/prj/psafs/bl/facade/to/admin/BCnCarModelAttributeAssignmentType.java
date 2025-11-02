package com.bcpraha.prj.psafs.bl.facade.to.admin;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCarModelAttributeAssignmentType}
 * </p>
 * <p>
 * Description: Car model attribute assign type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.07.2018 14:52
 */
@PlEnum(generateConstants = true)
public enum BCnCarModelAttributeAssignmentType implements BCiLocalizedEnumItem {

	IGNORE(
			"Ignore",
			BCrgPSAFSBundle.ADMIN_ENUM_CARMODELATTRIBUTEASSIGNEMNTTYPE_IGNORE,
			false),
	INCLUDE(
			"Include",
			BCrgPSAFSBundle.ADMIN_ENUM_CARMODELATTRIBUTEASSIGNEMNTTYPE_INCLUDE,
			true),
	EXCLUDE(
			"Exclude",
			BCrgPSAFSBundle.ADMIN_ENUM_CARMODELATTRIBUTEASSIGNEMNTTYPE_EXCLUDE,
			false);

	private final String text;
	private final BCiResourceKey localizationKey;
	private final boolean included;

	BCnCarModelAttributeAssignmentType(String aText, BCiResourceKey aLocalizationKey, boolean aIncluded) {
		text = aText;
		localizationKey = aLocalizationKey;
		included = aIncluded;
	}

	/**
	 * Gets included
	 *
	 * @return value of included
	 */
	public boolean isIncluded() {
		return included;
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
}
