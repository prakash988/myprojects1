package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnFinancialApprovalAuthorizationRuleGcrvMandantRestrictionType}
 * </p>
 * <p>
 * Description: Restriction type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.06.2022 13:32
 */
@PlEnum(generateConstants = true)
public enum BCnFinancialApprovalAuthorizationRuleGcrvMandantRestrictionType implements BCiLocalizedEnumItem {

	ALL(
			"ALL",
			BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALAUTHORIZATIONRULEGCRVMANDANTR),
	EXCLUDE(
			"EXCLUDE",
			BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALAUTHORIZATIONRULEGCRVMANDANTR1),
	INCLUDE(
			"INCLUDE",
			BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALAUTHORIZATIONRULEGCRVMANDANTR2);

	private final String text;
	private final BCiResourceKey localizationKey;

	BCnFinancialApprovalAuthorizationRuleGcrvMandantRestrictionType(
			String aText,
			BCiResourceKey aLocalizationKey) {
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