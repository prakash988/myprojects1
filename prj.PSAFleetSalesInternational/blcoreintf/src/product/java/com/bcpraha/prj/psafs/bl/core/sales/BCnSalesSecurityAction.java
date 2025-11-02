package com.bcpraha.prj.psafs.bl.core.sales;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnSalesSecurityAction}
 * </p>
 * <p>
 * Description: sales security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/23/2021 12:30 PM
 */
public enum BCnSalesSecurityAction implements BCiSecurityAction {

	UPDATE_SALES,

	VIEW_SALES_ANALYSIS_LIST,
	EXPORT_SALES_ANALYSIS_LIST,
	VIEW_SALES,
	UPDATE_SELECTED_SALES_DATA
}
