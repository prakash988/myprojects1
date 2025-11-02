package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiNewFinancialApprovalITO}
 * </p>
 * <p>
 * Description: New Financial Approval ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 20.04.2022 18:43
 */
@PlTO
public interface BCiNewFinancialApprovalITO extends BCiFinancialApprovalITO {

	/**
	 * @return customer id
	 */
	BCcDataId getCustomerId();

	/**
	 * @return protocol id
	 */
	BCcDataId getProtocolId();

	/**
	 * @return protocol request id
	 */
	BCcDataId getProtocolRequestId();

	/**
	 * @return profitability study id
	 */
	BCcDataId getProfitabilityStudyId();

}
