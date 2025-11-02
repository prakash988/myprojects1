package com.bcpraha.prj.psafs.bl.facade.to.customer.performance;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPerformanceItemOTO;

/**
 * <p>
 * Title: {@link BCiCustomerPerformanceBrowseViewOTO}
 * </p>
 * <p>
 * Description: Customer performance browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 22. 11. 2016 9:37:31
 */
@PlTO
public interface BCiCustomerPerformanceBrowseViewOTO extends BCiBaseDataListOTO<BCiCustomerPerformanceItemOTO> {

	/**
	 * Gets current year
	 *
	 * @return current year
	 */
	Integer getCurrentYear();

	/**
	 * Gets current quarter
	 *
	 * @return current quarter
	 */
	Integer getCurrentQuarter();

	/* Action permissions */

	/**
	 * @return the permission level for the customer performance list exporting
	 */
	BCnPermissionLevel getCustomerPerformanceListExportPermissionLevel();

	/**
	 * @return permission level for accessing car bonus application global list
	 */
	BCnPermissionLevel getViewCarBonusApplicationListPermissionLevel();

}
