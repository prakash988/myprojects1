package com.bcpraha.prj.psafs.bl.common.system;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnViewType}
 * </p>
 * <p>
 * Description: View type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.09.2022 12:43
 */
@PlEnum(generateConstants = true, generateFields = true)
public enum BCnViewType {

	FINANCIAL_APPROVAL_DETAIL("FinancialApprovalDetail", "FA"),
	CUSTOMER_PAYMENT_TERM_APPROVAL_DETAIL("CustomerPaymentTermApprovalDetail", "CPTA"),
	CUSTOMER_DETAIL("CustomerDetail", "C");

	/**
	 * From the name are derived names for PL classes, camel case starting with uppercase character
	 */
	private final String viewName;
	private final String routeCode;

	BCnViewType(String aViewName, String aRouteCode) {
		viewName = aViewName;
		routeCode = aRouteCode;
	}

	/**
	 * @return view name
	 */
	public String getViewName() {
		return viewName;
	}

	/**
	 * @return route name
	 */
	public String getRouteCode() {
		return routeCode;
	}

	/**
	 * @param aRouteCode type identifier
	 * @return type corresponding to given identifier
	 */
	public static BCnViewType findItem(String aRouteCode) {
		for (BCnViewType module : values()) {
			if (module.routeCode.equals(aRouteCode)) {
				return module;
			}
		}
		return null;
	}
}
