package com.bcpraha.prj.psafs.bl.facade.to.admin;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCustomerInterestItemOTO;

/**
 * <p>
 * Title: {@link BCiCustomerInterestBrowseViewOTO}
 * </p>
 * <p>
 * Description: Customer interests browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 526 $
 * @date 13.8.2014 14:04:34
 */
@PlTO
public interface BCiCustomerInterestBrowseViewOTO extends BCiBaseDataListOTO<BCiCustomerInterestItemOTO> {

	/* Action permissions */

	/**
	 * Indicates whether a new customer interest can be created or not
	 *
	 * @return permission level for the customer interest creation
	 */
	BCnPermissionLevel getCustomerInterestCreationPermissionLevel();

	/**
	 * Indicates whether a list of customer interests can be exported
	 *
	 * @return permission level for the customer interests list exporting
	 */
	BCnPermissionLevel getCustomerInterestListExportPermissionLevel();
}
