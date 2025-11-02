package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRequestSummaryListOTO}
 * </p>
 * <p>
 * Description: Financial approval authorization request summary OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.08.2022 16:34
 */
@PlTO
public interface BCiFinancialApprovalAuthorizationRequestSummaryListOTO extends BCiOutputDataObject {

	/**
	 * @return summary list
	 */
	List<BCiFinancialApprovalAuthorizationRequestSummaryItemOTO> getSummaryList();

}
