package com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.customerbranch.BCiCustomerBranchItemOTO;

/**
 * <p>
 * Title: {@link BCiCustomerBranchBrowseViewOTO}
 * </p>
 * <p>
 * Description: Customer branch browse view OTO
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
public interface BCiCustomerBranchBrowseViewOTO extends BCiBaseDataListOTO<BCiCustomerBranchItemOTO> {

	/* Action permissions */

	/**
	 * Indicates whether a new customer branch can be created or not
	 *
	 * @return permission level for the customer branch creation
	 */
	BCnPermissionLevel getCustomerBranchCreationPermissionLevel();

	/**
	 * Indicates whether a list of customer branches can be exported
	 *
	 * @return permission level for the customer branch list exporting
	 */
	BCnPermissionLevel getCustomerBranchListExportPermissionLevel();
}

