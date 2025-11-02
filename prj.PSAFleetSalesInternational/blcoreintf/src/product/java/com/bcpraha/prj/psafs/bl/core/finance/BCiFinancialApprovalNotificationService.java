package com.bcpraha.prj.psafs.bl.core.finance;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalNotificationService}
 * </p>
 * <p>
 * Description: financial approval notification service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10.08.2022 15:39
 */
public interface BCiFinancialApprovalNotificationService {

	/**
	 * notify financial approval cancellation
	 *
	 * @param aFinancialApprovalId identifier of the financial approval
	 */
	void notifyFinancialApprovalCancellation(BCcDataId aFinancialApprovalId);

	/**
	 * notify financial approval validation
	 *
	 * @param aFinancialApprovalAuthorizationRankingGroupId identifier of the financial approval authorization ranking group
	 */
	void notifyFinancialApprovalValidation(BCcDataId aFinancialApprovalAuthorizationRankingGroupId);

	/**
	 * notify financial approval approved
	 *
	 * @param aFinancialApprovalId identifier of the financial approval
	 */
	void notifyFinancialApprovalApproved(BCcDataId aFinancialApprovalId);

	/**
	 * notify financial approval rejected
	 *
	 * @param aFinancialApprovalId identifier of the financial approval
	 */
	void notifyFinancialApprovalRejected(BCcDataId aFinancialApprovalId);

	/**
	 * notify financial approval request authorization group creation
	 *
	 * @param aFinancialApprovalRequestId identifier of the financial approval request authorization group
	 */
	void notifyFinancialApprovalRequestCreation(BCcDataId aFinancialApprovalRequestId);

	/**
	 * notify pending financial approval authorization ranking group
	 *
	 * @param aFinancialApprovalAuthorizationRankingGroupId identifier of the financial approval authorization ranking group
	 */
	void notifyPendingFinancialApprovalAuthorization(BCcDataId aFinancialApprovalAuthorizationRankingGroupId);
}
