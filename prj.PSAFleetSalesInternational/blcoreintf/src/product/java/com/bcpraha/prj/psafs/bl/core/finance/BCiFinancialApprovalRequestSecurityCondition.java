package com.bcpraha.prj.psafs.bl.core.finance;

import java.util.Collection;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.common.BCiCommonSecurityCondition;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalRequestSecurityCondition}
 * </p>
 * <p>
 * Description: financial approval request security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 24.05.2022 9:10
 */
public interface BCiFinancialApprovalRequestSecurityCondition extends BCiCommonSecurityCondition {

	/**
	 * @return financial approval authorization group id collection
	 */
	Collection<BCcDataId> getFinancialApprovalAuthorizationGroupIdCollection();
}
