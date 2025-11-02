package com.bcpraha.prj.psafs.bl.facade.finance;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCiFinancialApprovalAuthorizationRequestListOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCiFinancialApprovalAuthorizationRequestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCiFinancialApprovalAuthorizationRequestSummaryListOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCnFinancialApprovalAuthorizationRequestFilterType;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCiFinancialApprovalRequestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCiNewFinancialApprovalRequestMessageITO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRequestFacade}
 * </p>
 * <p>
 * Description: Financial approval request facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.08.2022 16:30
 */
@Validated
public interface BCiFinancialApprovalAuthorizationRequestFacade {

	/**
	 * Gets financial approval request summary
	 *
	 * @return financial approval request summary
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalAuthorizationRequestSummaryListOTO getFinancialApprovalAuthorizationRequestSummaryList();

	/**
	 * @param aFilterType filter type
	 * @return financial approval type
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalAuthorizationRequestListOTO getFinancialApprovalAuthorizationRequestList(
			@NotNull BCnFinancialApprovalAuthorizationRequestFilterType aFilterType);

	/**
	 * @param aFinancialApprovalAuthorizationId financial approval authorization id
	 * @return financial approval authorization request
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalAuthorizationRequestOTO getFinancialApprovalAuthorizationRequest(@NotNull BCcDataId aFinancialApprovalAuthorizationId);

	/**
	 * Accepts the financial approval authorization request
	 * @param aFinancialApprovalAuthorizationId financial approval authorization id
	 * @param aComment the comment
	 */
	void acceptFinancialApprovalAuthorizationRequest(@NotNull BCcDataId aFinancialApprovalAuthorizationId, String aComment);

	/**
	 * Accepts the financial approval authorization request
	 * @param aFinancialApprovalAuthorizationId financial approval authorization id
	 * @param aComment the comment
	 */
	void rejectFinancialApprovalAuthorizationRequest(@NotNull BCcDataId aFinancialApprovalAuthorizationId, String aComment);


	/**
	 * Gets financial approval request detail
	 *
	 * @param aFinancialApprovalRequestId the identifier of the financial approval request
	 * @return financial approval request detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalRequestDetailOTO getFinancialApprovalRequestDetail(@NotNull BCcDataId aFinancialApprovalRequestId);

	/**
	 * Creates new financial approval request message
	 *
	 * @param aNewFinancialApprovalRequestMessageITO data
	 * @return identifier of the new financial approval request message
	 */
	@NotNull
	BCcDataId createFinancialApprovalRequestMessage(@NotNull @Valid @ValidTO BCiNewFinancialApprovalRequestMessageITO aNewFinancialApprovalRequestMessageITO);

}
