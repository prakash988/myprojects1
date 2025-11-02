package com.bcpraha.prj.psafs.bl.facade.admin.finance.notification;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalEmailNotificationBuybackType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalEmailNotificationConfidentialType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalEmailNotificationF2mType;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalEmailNotificationTestParameter}
 * </p>
 * <p>
 * Description: Financial Approval Email Notification Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 10.08.2022 12:41
 */
public interface BCiFinancialApprovalEmailNotificationTestParameter extends BCiCommonTestParameter,
		BCiExpectedExceptionsProvider<BCiFinancialApprovalEmailNotificationExpectedExceptions> {

	/**
	 * @return financial approval email notification id
	 */
	BCcDataId getFinancialApprovalEmailNotificationId();

	/**
	 * @return financial approval authorization group id
	 */
	BCcDataId getFinancialApprovalAuthorizationGroupId();

	/**
	 * @return market id
	 */
	BCcDataId getMarketId();

	/**
	 * @return mandant id
	 */
	BCcDataId getMandantId();

	/**
	 * @return financial approval customer category id
	 */
	BCcDataId getFinancialApprovalCustomerCategoryId();

	/**
	 * @return financial approval car segment id
	 */
	BCcDataId getFinancialApprovalCarSegmentId();

	/**
	 * @return is buyback
	 */
	BCnFinancialApprovalEmailNotificationBuybackType getBuyback();

	/**
	 * @return is f2m
	 */
	BCnFinancialApprovalEmailNotificationF2mType getF2m();

	/**
	 * @return is confidential
	 */
	BCnFinancialApprovalEmailNotificationConfidentialType getConfidential();

	/**
	 * Gets email.
	 *
	 * @return email
	 */
	String getEmail();

	/**
	 * Gets comment.
	 *
	 * @return the comment
	 */
	String getComment();

	/**
	 * @return expected number of found financial approval email notifications
	 */
	int getExpectedFinancialApprovalEmailNotificationCount();
}
