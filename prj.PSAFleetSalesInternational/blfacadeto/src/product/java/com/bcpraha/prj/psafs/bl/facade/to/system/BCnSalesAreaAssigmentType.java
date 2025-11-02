package com.bcpraha.prj.psafs.bl.facade.to.system;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnSalesAreaAssigmentType}
 * </p>
 * <p>
 * Description: Sales area type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 11. 2. 2016 12:38:21
 */
@PlEnum(generateConstants = true)
public enum BCnSalesAreaAssigmentType implements BCiLocalizedEnumItem {
	DEFAULT(
			"default",
			BCrgPSAFSBundle.SYSTEM_ENUM_SALESAREAASSIGMENTTYPE_DEFAULT),
	MANUALLY(
			"manually",
			BCrgPSAFSBundle.SYSTEM_ENUM_SALESAREAASSIGMENTTYPE_MANUALLY);

	private final String text;
	private final BCiResourceKey localizationKey;

	BCnSalesAreaAssigmentType(String aText, BCiResourceKey aLocalizationKey) {
		text = aText;
		localizationKey = aLocalizationKey;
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
