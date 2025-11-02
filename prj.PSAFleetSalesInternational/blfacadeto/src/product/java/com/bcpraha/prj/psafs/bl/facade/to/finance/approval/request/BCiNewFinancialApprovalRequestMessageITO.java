package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiNewFinancialApprovalRequestMessageITO}
 * </p>
 * <p>
 * Description: New financial approval request message ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.05.2022 10:52
 */
@PlTO
public interface BCiNewFinancialApprovalRequestMessageITO extends BCiFinancialApprovalRequestMessageITO {

	/**
	 * @return financial approval request id
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.FINANCIAL_APPROVAL_REQUEST_ID_NULLABLE)
	BCcDataId getFinancialApprovalRequestId();

}
