package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolBaseConditionTemplateType}
 * </p>
 * <p>
 * Description: Protocol base condition template type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.07.2018 12:25
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolBaseConditionTemplateType implements BCiLocalizedEnumItem {

	CAR_MODEL_SET(
			"Car model set template",
			"CMS",
			false,
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACTCONDTIONTEMPLATETYPE_CARMODEL);

	private final boolean internal;
	private final String templateCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolBaseConditionTemplateType(
			String aText, String aTemplateCode,
			boolean aInternal,
			BCiResourceKey aLocalizationKey) {
		internal = aInternal;
		templateCode = aTemplateCode;
		text = aText;
		localizationKey = aLocalizationKey;
	}

	/**
	 * Gets internal
	 *
	 * @return value of internal
	 */
	public boolean isInternal() {
		return internal;
	}

	/**
	 * Gets templateCode
	 *
	 * @return value of templateCode
	 */
	public String getTemplateCode() {
		return templateCode;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public String getText() {
		return text;
	}
}
