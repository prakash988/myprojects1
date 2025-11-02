package com.bcpraha.prj.psafs.bl.facade.to.admin;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCustomerContractConditionItemOTO;

/**
 * <p>
 * Title: {@link BCiCustomerContractConditionBrowseViewOTO}
 * </p>
 * <p>
 * Description: customer contract condition browse view
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/13/2019 1:29 PM
 */
@PlTO
public interface BCiCustomerContractConditionBrowseViewOTO extends BCiBaseDataListOTO<BCiCustomerContractConditionItemOTO> {

	/* Action permissions */

	/**
	 * Indicates whether a list of customer contract conditions can be exported
	 *
	 * @return permission level for the customer contract conditions list exporting
	 */
	BCnPermissionLevel getCustomerContractConditionListExportPermissionLevel();
}
