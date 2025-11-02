package com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalEmailNotificationBuybackType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalEmailNotificationConfidentialType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalEmailNotificationF2mType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalEmailNotificationITO}
 * </p>
 * <p>
 * Description: Financial Approval Email Notification ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 10.08.2022 16:07
 */
@PlTO
public interface BCiFinancialApprovalEmailNotificationITO extends BCiInputDataObject {

	/**
	 * @return financial approval authorization group id
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE)
	BCcDataId getFinancialApprovalAuthorizationGroupId();

	/**
	 * @return market id
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.MARKET_ID_NULLABLE)
	BCcDataId getMarketId();

	/**
	 * @return mandant id
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.MANDANT_ID_NULLABLE)
	BCcDataId getMandantId();

	/**
	 * @return financial approval customer category id
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE)
	BCcDataId getFinancialApprovalCustomerCategoryId();

	/**
	 * @return financial approval car segment id
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_CAR_SEGMENT_ID_NULLABLE)
	BCcDataId getFinancialApprovalCarSegmentId();

	/**
	 * @return is buyback
	 */
	@Nullable(false)
	BCnFinancialApprovalEmailNotificationBuybackType getBuyback();

	/**
	 * @return is f2m
	 */
	@Nullable(false)
	BCnFinancialApprovalEmailNotificationF2mType getF2m();

	/**
	 * @return is confidential
	 */
	@Nullable(false)
	BCnFinancialApprovalEmailNotificationConfidentialType getConfidential();

	/**
	 * @return email
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.EMAIL_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_USER_ENTITY.EMAIL_LENGTH)
	String getEmail();

	/**
	 * @return comment
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.COMMENT_NULLABLE)
	String getComment();

}
