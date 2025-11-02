package com.bcpraha.prj.sdsc.bl.core.sales;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnSalesSecurityAction}
 * </p>
 * <p>
 * Description: Sale security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.01.2019 10:49
 */
public enum BCnSalesSecurityAction implements BCiSecurityAction {

	VIEW_SALES_RATING,
	VIEW_SALE_REGISTRATION_LIST,

	SEARCH_SALE_REGISTRATION,

	CREATE_SALE_REGISTRATION,
	UPDATE_SALE_REGISTRATION,
	UPDATE_ALL_SALE_REGISTRATIONS,
	DELETE_SALE_REGISTRATION,

	DELETE_AVAILABLE_SALE,

	VIEW_SALE_REGISTRATION_STATISTICS,

	VIEW_SALE_REGISTRATION_FORCE_VALIDATION_DATA,
	MODIFY_SALE_REGISTRATION_FORCE_VALIDATION_DATA
}
