package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationUserItemOTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalTypeAuthorizationUserBrowseViewOTO}
 * </p>
 * <p>
 * Description: Financial approval type authorization user borwse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.12.2023 12:11
 */
@PlTO
public interface BCiFinancialApprovalTypeAuthorizationUserBrowseViewOTO
		extends BCiBaseDataListOTO<BCiFinancialApprovalTypeAuthorizationUserItemOTO> {

	/**
	 * @return authorization group name
	 */
	String getAuthorizationGroupName();

}
