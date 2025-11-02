package com.bcpraha.prj.psafs.bl.core.finance;

import java.util.Collection;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalRequestSecurityCondition}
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
 * @date 24.05.2022 9:12
 */
public class BCcFinancialApprovalRequestSecurityCondition implements BCiFinancialApprovalRequestSecurityCondition{

private final Collection<BCcDataId> financialApprovalAuthorizationGroupIdCollection;

	/**
	 * @param aFinancialApprovalAuthorizationGroupIdCollection financial approval authorization group id collection
	 */
	public BCcFinancialApprovalRequestSecurityCondition(Collection<BCcDataId> aFinancialApprovalAuthorizationGroupIdCollection) {
		financialApprovalAuthorizationGroupIdCollection = aFinancialApprovalAuthorizationGroupIdCollection;
	}

	@Override
	public Collection<BCcDataId> getFinancialApprovalAuthorizationGroupIdCollection() {
		return financialApprovalAuthorizationGroupIdCollection;
	}
}
