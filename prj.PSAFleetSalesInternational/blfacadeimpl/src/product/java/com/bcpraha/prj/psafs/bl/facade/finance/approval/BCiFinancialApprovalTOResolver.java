package com.bcpraha.prj.psafs.bl.facade.finance.approval;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCiFinancialApprovalRequestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCiFinancialApprovalRequestMessageITO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestMessageEO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalTOResolver}
 * </p>
 * <p>
 * Description: Financial approval TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.08.2022 15:24
 */
public interface BCiFinancialApprovalTOResolver {

	/**
	 * Gets financial approval request detail.
	 *
	 * @param aSessionUser the session user
	 * @param aFinancialApprovalRequestEO the financial approval request
	 * @return the financial approval request detail
	 */
	BCiFinancialApprovalRequestDetailOTO getFinancialApprovalRequestDetail(
			BCiSessionUser aSessionUser,
			BCcFinancialApprovalRequestEO aFinancialApprovalRequestEO);

	/**
	 * Create financial approval request message financial approval request message.
	 *
	 * @param aFinancialApprovalRequestMessageITO the financial approval request message ito
	 * @param aFinancialApprovalRequestEO the financial approval request
	 * @param aFinancialApprovalAuthorizationGroupEO the financial approval authorization group
	 * @param aModificationContext the modification context
	 * @return the financial approval request message
	 */
	BCcFinancialApprovalRequestMessageEO createFinancialApprovalRequestMessage(
			BCiFinancialApprovalRequestMessageITO aFinancialApprovalRequestMessageITO,
			BCcFinancialApprovalRequestEO aFinancialApprovalRequestEO,
			BCcFinancialApprovalAuthorizationGroupEO aFinancialApprovalAuthorizationGroupEO,
			BCcDataModificationContext aModificationContext);

	/**
	 * Resolve current user financial approval authorization group
	 *
	 * @param aSessionUser the session user
	 * @param aFinancialApprovalEO the financial approval
	 * @param aFinancialApprovalAuthorizationGroupRequired the financial approval authorization group required
	 * @return the financial approval authorization group
	 */
	BCcFinancialApprovalAuthorizationGroupEO resolveCurrentUserFinancialApprovalAuthorizationGroup(
			BCiSessionUser aSessionUser,
			BCcFinancialApprovalEO aFinancialApprovalEO,
			boolean aFinancialApprovalAuthorizationGroupRequired);

	/**
	 * @param aFinancialApprovalEO financial approval EO
	 * @return invalidation message
	 */
	BCiMessageOTO getFinancialApprovalCancellationMessage(BCcFinancialApprovalEO aFinancialApprovalEO);

}
