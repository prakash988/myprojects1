package com.bcpraha.prj.psafs.bl.common.system;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnEmailTemplateContext}
 * </p>
 * <p>
 * Description: Email template context
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.06.2023 16:31
 */
@PlEnum(generateConstants = true)
public enum BCnEmailTemplateContext implements BCiLocalizedEnumItem {

	FINANCIAL_APPROVAL(
			"Financial approval",
			BCrgPSAFSBundle.SYSTEM_ENUM_EMAILTEMPLATECONTEXT_FINANCIALAPPROVAL),
	FINANCIAL_APPROVAL_CONFIDENTIAL(
			"Financial approval confidential",
			BCrgPSAFSBundle.SYSTEM_ENUM_EMAILTEMPLATECONTEXT_CONFIDENTIALFINANCIALAPPRO),
	CUSTOMER_PAYMENT_TERM(
			"Customer payment term",
			BCrgPSAFSBundle.SYSTEM_ENUM_EMAILTEMPLATECONTEXT_CUSTOMERPAYMENTTERM);

	private final String text;
	private final BCiResourceKey localizationKey;

	BCnEmailTemplateContext(String aText, BCiResourceKey aLocalizationKey) {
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