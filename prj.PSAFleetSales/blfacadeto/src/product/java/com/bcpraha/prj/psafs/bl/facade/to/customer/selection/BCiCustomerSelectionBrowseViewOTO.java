package com.bcpraha.prj.psafs.bl.facade.to.customer.selection;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerSelectionItemOTO;

/**
 * <p>
 * Title: {@link BCiCustomerSelectionBrowseViewOTO}
 * </p>
 * <p>
 * Description: Customer selection browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 62 $
 * @date 13.8.2014 22:16:34
 */
@PlTO
public interface BCiCustomerSelectionBrowseViewOTO extends BCiBaseDataListOTO<BCiCustomerSelectionItemOTO> {


	/* Action securities */

	/**
	 * Indicates whether a new "customer selection" can be created or not
	 *
	 * @return permission level for the "customer selection" creation
	 */
	BCnPermissionLevel getCustomerSelectionCreationPermissionLevel();

	/**
	 * @return the permission level for the customer selection list exporting
	 */
	BCnPermissionLevel getCustomerSelectionListExportPermissionLevel();

}
