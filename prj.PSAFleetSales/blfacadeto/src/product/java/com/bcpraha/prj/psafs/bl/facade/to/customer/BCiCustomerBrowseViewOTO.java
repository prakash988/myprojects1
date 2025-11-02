package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerItemOTO;

/**
 * <p>
 * Title: {@link BCiCustomerBrowseViewOTO}
 * </p>
 * <p>
 * Description: Customer browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 11.2.2013 14:04:34
 */
@PlTO
public interface BCiCustomerBrowseViewOTO extends BCiBaseDataListOTO<BCiCustomerItemOTO> {


	/* Action permissions */

	/**
	 * Indicates whether a new "customer" can be created or not
	 *
	 * @return permission level for the "customer" creation
	 */
	BCnPermissionLevel getCustomerCreationPermissionLevel();

	/**
	 * Indicates whether a new "customer" including a new customer contract can be created or not
	 *
	 * @return permission level for the "customer" including a new customer contract creation
	 */
	BCnPermissionLevel getCustomerIncludingCustomerContractCreationPermissionLevel();

	/**
	 * @return permission level for exporting customer list
	 */
	BCnPermissionLevel getCustomerExportListPermissionLevel();

}
