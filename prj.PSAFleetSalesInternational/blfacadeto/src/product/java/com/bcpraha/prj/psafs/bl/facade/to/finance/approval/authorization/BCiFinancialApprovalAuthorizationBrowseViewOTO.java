package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationBrowseViewOTO}
 * </p>
 * <p>
 * Description: Financial approval authorization browe view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.06.2022 13:10
 */
@PlTO
public interface BCiFinancialApprovalAuthorizationBrowseViewOTO extends BCiBaseDataListOTO<BCiFinancialApprovalAuthorizationItemOTO> {

	/**
	 * @return the permission level for the financial approval authorization list exporting
	 */
	BCnPermissionLevel getFinancialApprovalAuthorizationListExportPermissionLevel();

}
