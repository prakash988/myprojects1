package com.bcpraha.prj.psafs.bl.core.finance;

import java.util.Collection;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalSecurityCondition}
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
 * @date 24.05.2022 9:10
 */
public interface BCiFinancialApprovalSecurityCondition extends BCiGeneralMarketMandantSecurityCondition {

	/**
	 * @return the "confidential" flag
	 */
	Boolean getIsConfidential();

	/**
	 * @return financial approval authorization group id collection
	 */
	Collection<BCcDataId> getFinancialApprovalAuthorizationGroupIdCollection();
}
