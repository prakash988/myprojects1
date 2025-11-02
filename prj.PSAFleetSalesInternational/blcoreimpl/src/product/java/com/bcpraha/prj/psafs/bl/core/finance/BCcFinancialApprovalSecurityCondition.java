package com.bcpraha.prj.psafs.bl.core.finance;

import java.util.Collection;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.core.common.BCcGeneralMarketMandantSecurityCondition;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalSecurityCondition}
 * </p>
 * <p>
 * Description: Financial approval security condition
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
public class BCcFinancialApprovalSecurityCondition extends BCcGeneralMarketMandantSecurityCondition
		implements BCiFinancialApprovalSecurityCondition {

	private final Boolean isConfidential;
	private final Collection<BCcDataId> financialApprovalAuthorizationGroupIdCollection;

	/**
	 * @param aMarketMandantCondition market mandant condition
	 * @param aIsConfidential is confidential
	 * @param aFinancialApprovalAuthorizationGroupIdCollection financial approval authorization group id collection
	 */
	public BCcFinancialApprovalSecurityCondition(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			Collection<BCcDataId> aFinancialApprovalAuthorizationGroupIdCollection) {
		super(aMarketMandantCondition);
		isConfidential = aIsConfidential;
		financialApprovalAuthorizationGroupIdCollection = aFinancialApprovalAuthorizationGroupIdCollection;
	}

	@Override
	public Boolean getIsConfidential() {
		return isConfidential;
	}

	@Override
	public Collection<BCcDataId> getFinancialApprovalAuthorizationGroupIdCollection() {
		return financialApprovalAuthorizationGroupIdCollection;
	}
}
