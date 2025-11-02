package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPersonItemOTO;

/**
 * <p>
 * Title: {@link BCiCustomerPersonBrowseViewOTO}
 * </p>
 * <p>
 * Description: Customer person browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 5.6.2013 10:26:28
 */
@PlTO
public interface BCiCustomerPersonBrowseViewOTO extends BCiBaseDataListOTO<BCiCustomerPersonItemOTO> {


	/* Action permissions */

	/**
	 * Indicates whether a new "customer person" can be created or not
	 *
	 * @return permission level for the "customer person" creation
	 */
	BCnPermissionLevel getCustomerPersonCreationPermissionLevel();

	/**
	 * Indicates whether the global viewing of customer persons is enabled or not
	 *
	 * @return permission level for the "customer person" viewing
	 */
	BCnPermissionLevel getCustomerPersonsViewingPermissionLevel();

	/**
	 * Indicates whether the global modification of customer persons is enabled or not
	 *
	 * @return permission level
	 */
	BCnPermissionLevel getCustomerPersonsModificationPermissionLevel();

	/**
	 * Indicates whether a customer person list can be exported
	 *
	 * @return permission level for the customer person list export
	 */
	BCnPermissionLevel getCustomerPersonListExportPermissionLevel();

}
