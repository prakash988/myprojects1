package com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalRequestTypeITO}
 * </p>
 * <p>
 * Description: Financial Approval Request Type ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 05.08.2022 17:51
 */
@PlTO
public interface BCiFinancialApprovalRequestTypeITO extends BCiInputDataObject {

	/**
	 * @return financial approval request type name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_TYPE_ENTITY.REQUEST_TYPE_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_TYPE_ENTITY.REQUEST_TYPE_NAME_LENGTH)
	String getFinancialApprovalRequestTypeName();
}
