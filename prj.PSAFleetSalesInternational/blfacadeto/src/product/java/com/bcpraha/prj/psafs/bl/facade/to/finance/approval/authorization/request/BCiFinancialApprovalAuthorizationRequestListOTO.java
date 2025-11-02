package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRequestListOTO}
 * </p>
 * <p>
 * Description: Financial approval authorization request list
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.08.2022 16:31
 */
@PlTO
public interface BCiFinancialApprovalAuthorizationRequestListOTO extends BCiOutputDataObject {

	/**
	 * @return filter type
	 */
	BCnFinancialApprovalAuthorizationRequestFilterType getFilterType();

	/**
	 * @return request list
	 */
	List<BCiFinancialApprovalAuthorizationRequestItemOTO> getRequestList();

	/**
	 * @return request count
	 */
	Integer getRequestCount();

}
