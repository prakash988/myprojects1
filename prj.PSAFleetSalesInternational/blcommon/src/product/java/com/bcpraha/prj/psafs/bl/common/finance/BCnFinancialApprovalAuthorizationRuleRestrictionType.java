package com.bcpraha.prj.psafs.bl.common.finance;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnFinancialApprovalAuthorizationRuleRestrictionType}
 * </p>
 * <p>
 * Description: Financial approval authorization rule restriction type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.06.2022 10:15
 */
public enum BCnFinancialApprovalAuthorizationRuleRestrictionType
		implements BCiPersistentItem<String>, BCiFinancialApprovalAuthorizationRuleRestrictionValidationGroup {

	TOTAL_CAR_COUNT("V", "Total car count"),
	CAR_MODEL("M", "Car model"),
	GROSS_PROFIT_PER_VEHICLE("GA", "Gross profit per vehicle"),
	GROSS_PROFIT_RATIO("GP", "Gross profit ratio"),
	GROSS_PROFIT_GAP("GG", "Gross profit gap"),
	BUYBACK("BB", "Buyback"),
	MINIMAL_RETENTION("RE", "Minimal retention"),
	MAXIMAL_MILEAGE("MI", "Maximal mileage"),
	ICE_CAR_COUNT("IV", "Ice car count"),
	LEV_CAR_COUNT("LV", "Lev car count");

	private final String itemCode;
	private final String text;

	BCnFinancialApprovalAuthorizationRuleRestrictionType(String aItemCode, String aText) {
		itemCode = aItemCode;
		text = aText;
	}

	@Override
	public String getItemCode() {
		return itemCode;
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
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnFinancialApprovalAuthorizationRuleRestrictionType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnFinancialApprovalAuthorizationRuleRestrictionType.values(), aItemCode);
	}

}
