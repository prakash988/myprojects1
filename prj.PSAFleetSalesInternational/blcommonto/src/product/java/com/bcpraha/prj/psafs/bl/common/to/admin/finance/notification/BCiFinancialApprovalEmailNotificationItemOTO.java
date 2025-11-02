package com.bcpraha.prj.psafs.bl.common.to.admin.finance.notification;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalEmailNotificationBuybackType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalEmailNotificationConfidentialType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalEmailNotificationF2mType;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalEmailNotificationItemOTO}
 * </p>
 * <p>
 * Description: Financial Approval Email Notification Item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 09.08.2022 17:58
 */
@PlTO(idProperty = "financialApprovalEmailNotificationId")
@BlTO
public interface BCiFinancialApprovalEmailNotificationItemOTO extends BCiOutputDataObject {

	/**
	 * Gets financial approval email notification id.
	 *
	 * @return the financial approval email notification id
	 */
	BCcDataId getFinancialApprovalEmailNotificationId();

	/**
	 * @return the authorizationGroupName
	 */
	String getAuthorizationGroupName();

	/**
	 * @return the marketName
	 */
	String getMarketName();

	/**
	 * @return the mandantName
	 */
	String getMandantName();

	/**
	 * @return the customerCategoryName
	 */
	String getCustomerCategoryName();

	/**
	 * @return the carSegmentName
	 */
	String getCarSegmentName();

	/**
	 * @return the buyback
	 */
	BCnFinancialApprovalEmailNotificationBuybackType getBuyback();

	/**
	 * @return the f2m
	 */
	BCnFinancialApprovalEmailNotificationF2mType getF2m();

	/**
	 * @return the confidential
	 */
	BCnFinancialApprovalEmailNotificationConfidentialType getConfidential();

	/**
	 * @return the email
	 */
	String getEmail();

	/**
	 * @return the comment
	 */
	String getComment();
}
