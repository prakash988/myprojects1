package com.bcpraha.prj.psafs.bl.common.system;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnEmailTemplateDynamicField}
 * </p>
 * <p>
 * Description: Financial approval email dynamic field
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.09.2022 10:53
 */
@PlEnum(generateConstants = true, generateFields = true)
public enum BCnEmailTemplateDynamicField implements BCiLocalizedEnumItem {
	CUSTOMER_NAME("{CUSTOMER_NAME}", "customerName", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALEMAILDYNAMICFIELD_CUSTONERNAME),
	MARKET_NAME("{MARKET_NAME}", "marketName", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALEMAILDYNAMICFIELD_MARKETNAME),
	MANDANT_NAME("{MANDANT_NAME}", "mandantName", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALEMAILDYNAMICFIELD_MANDANTNAME),
	URL("{URL}", "url", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALEMAILDYNAMICFIELD_URL);

	private final String fieldCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnEmailTemplateDynamicField(
			String aFieldCode,
			String aText,
			BCiResourceKey aLocalizationKey) {
		fieldCode = aFieldCode;
		text = aText;
		localizationKey = aLocalizationKey;
	}

	/**
	 * @return field code
	 */
	public String getFieldCode() {
		return fieldCode;
	}

	/**
	 * @return effective field code
	 */
	public String getEffectiveFieldCode() {
		return StringUtils.substring(fieldCode, 1, fieldCode.length() - 1);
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