package com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedFinancialApprovalRequestTypeITO}
 * </p>
 * <p>
 * Description: Changed Financial Approval Request Type ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 05.08.2022 17:57
 */
@PlTO
public interface BCiChangedFinancialApprovalRequestTypeITO extends BCiFinancialApprovalRequestTypeITO, BCiVersionable {

	/**
	 * @return financial approval request type id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_TYPE_ENTITY.FINANCIAL_APPROVAL_REQUEST_TYPE_ID_NULLABLE)
	BCcDataId getFinancialApprovalRequestTypeId();
}
