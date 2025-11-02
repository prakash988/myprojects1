package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerUserItemOTO;

/**
 * <p>
 * Title: {@link BCiCustomerUserBrowseViewOTO}
 * </p>
 * <p>
 * Description: Customer user browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 62 $
 * @date 6.12.2015 13:16:34
 */
@PlTO
public interface BCiCustomerUserBrowseViewOTO extends BCiBaseDataListOTO<BCiCustomerUserItemOTO> {

	/* Action securities */

	/**
	 * Indicates whether a new "customer user" can be created or not
	 *
	 * @return permission level for the "customer user" creation
	 */
	BCnPermissionLevel getCustomerUserCreationPermissionLevel();

	/**
	 * @return the permission level for the customer user list exporting
	 */
	BCnPermissionLevel getCustomerUserListExportPermissionLevel();

}
