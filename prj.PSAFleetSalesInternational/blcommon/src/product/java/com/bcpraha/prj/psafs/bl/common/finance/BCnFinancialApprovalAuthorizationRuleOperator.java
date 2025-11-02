package com.bcpraha.prj.psafs.bl.common.finance;

import java.util.stream.Stream;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnFinancialApprovalAuthorizationRuleOperator}
 * </p>
 * <p>
 * Description: Financial approval authorization rule operator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.06.2022 10:32
 */
public enum BCnFinancialApprovalAuthorizationRuleOperator implements BCiPersistentItem<String> {

	EQUALS("EQ", "equals", BCnComparisonOperator.EQUALS),
	GREATER_THAN("GT", "greaterThan", BCnComparisonOperator.GREATER_THAN),
	GREATER_THAN_OR_EQUALS("GE", "greaterThanOrEquals", BCnComparisonOperator.GREATER_THAN_OR_EQUALS),
	LESS_THAN("LT", "lessThan", BCnComparisonOperator.LESS_THAN),
	LESS_THAN_OR_EQUALS("LE", "lessThanOrEquals", BCnComparisonOperator.LESS_THAN_OR_EQUALS),
	INCLUDE("IC", "Include", null),
	EXCLUDE("EC", "Exclude", null);

	private final String itemCode;
	private final String text;
	private final BCnComparisonOperator operator;

	BCnFinancialApprovalAuthorizationRuleOperator(String aItemCode, String aText, BCnComparisonOperator aOperator) {
		itemCode = aItemCode;
		text = aText;
		operator = aOperator;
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
	 * @return operator
	 */
	public BCnComparisonOperator getOperator() {
		return operator;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnFinancialApprovalAuthorizationRuleOperator findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnFinancialApprovalAuthorizationRuleOperator.values(), aItemCode);
	}

	/**
	 * Finds rule operator for given comparison operator
	 *
	 * @param aOperator operator
	 * @return operator
	 */
	public static BCnFinancialApprovalAuthorizationRuleOperator resolveOperator(BCnComparisonOperator aOperator) {
		return Stream.of(BCnFinancialApprovalAuthorizationRuleOperator.values())
				.filter(e -> BCsObjectUtils.objectsEqual(e.getOperator(), aOperator))
				.findFirst()
				.orElseThrow(() -> new IllegalArgumentException("Unsupported operator [" + aOperator + "]"));

	}
}
