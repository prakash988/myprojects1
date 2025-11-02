package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnFinancialApprovalTypeAuthorizationMarketRestrictionType}
 * </p>
 * <p>
 * Description: Financial approval type authorization restriction type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.06.2022 16:37
 */
@PlEnum(generateConstants = true)
public enum BCnFinancialApprovalTypeAuthorizationMarketRestrictionType implements BCiLocalizedEnumItem {

	IGNORE(
			"Ignore",
			BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALTYPEAUTHORIZATIONMARKETRESTRI),
	INCLUDE(
			"Include",
			BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALTYPEAUTHORIZATIONMARKETRESTRI1),
	EXCLUDE(
			"Exclude",
			BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALTYPEAUTHORIZATIONMARKETRESTRI2);

	private final String text;
	private final BCiResourceKey resourceKey;

	BCnFinancialApprovalTypeAuthorizationMarketRestrictionType(String aText, BCiResourceKey aResourceKey) {
		text = aText;
		resourceKey = aResourceKey;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return resourceKey;
	}

	@Override
	public String getName() {
		return name();
	}
}