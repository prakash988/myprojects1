package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiNewFinancialApprovalRequestITO}
 * </p>
 * <p>
 * Description: Financial approval request ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.05.2022 10:45
 */
@PlTO
public interface BCiNewFinancialApprovalRequestITO extends BCiInputDataObject {

	/**
	 * @return financial approval id
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE)
	BCcDataId getFinancialApprovalId();

	/**
	 * @return financial approval request type
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.FINANCIAL_APPROVAL_REQUEST_TYPE_ID_NULLABLE)
	BCcDataId getFinancialApprovalRequestTypeId();

	/**
	 * @return subject
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.SUBJECT_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.SUBJECT_LENGTH)
	String getSubject();

	/**
	 * @return financial approval authorization group id list
	 */
	@Nullable(false)
	List<BCcDataId> getFinancialApprovalAuthorizationGroupIdList();

	/**
	 * @return first message
	 */
	@Valid
	@Nullable(false)
	BCiFinancialApprovalRequestMessageITO getFinancialApprovalRequestMessage();

}
