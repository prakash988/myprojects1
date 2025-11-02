package com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.customerorigin.BCiCustomerOriginItemOTO;

/**
 * <p>
 * Title: {@link BCiCustomerOriginBrowseViewOTO}
 * </p>
 * <p>
 * Description: Customer origin browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.03.2021 13:11
 */
@PlTO
public interface BCiCustomerOriginBrowseViewOTO extends BCiBaseDataListOTO<BCiCustomerOriginItemOTO> {

	/* Action permissions */

	/**
	 * Indicates whether a new customer origin can be created or not
	 *
	 * @return permission level for the customer origin creation
	 */
	BCnPermissionLevel getCustomerOriginCreationPermissionLevel();

	/**
	 * Indicates whether a list of customer origins can be exported
	 *
	 * @return permission level for the customer origin list exporting
	 */
	BCnPermissionLevel getCustomerOriginListExportPermissionLevel();
}

