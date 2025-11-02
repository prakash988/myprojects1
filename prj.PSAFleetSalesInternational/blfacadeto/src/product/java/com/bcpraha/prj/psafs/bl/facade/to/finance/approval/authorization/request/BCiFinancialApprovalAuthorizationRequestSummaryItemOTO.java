package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRequestSummaryItemOTO}
 * </p>
 * <p>
 * Description: Financial approval authorization request summary item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.08.2022 16:40
 */
@PlTO
public interface BCiFinancialApprovalAuthorizationRequestSummaryItemOTO extends BCiOutputDataObject {

	/**
	 * @return filter type
	 */
	BCnFinancialApprovalAuthorizationRequestFilterType getFilterType();

	/**
	 * @return request count
	 */
	Integer getRequestCount();

}
