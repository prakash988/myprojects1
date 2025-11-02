package com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalEmailNotificationBuybackType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalEmailNotificationConfidentialType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalEmailNotificationF2mType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalEmailNotificationDetailOTO}
 * </p>
 * <p>
 * Description: Financial Approval Email Notification Detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 09.08.2022 16:18
 */
@PlTO
@BlTO
public interface BCiFinancialApprovalEmailNotificationDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return financial approval email notification id
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ID_NULLABLE)
	BCcDataId getFinancialApprovalEmailNotificationId();

	/**
	 * @return financial approval authorization group id
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getFinancialApprovalAuthorizationGroup();

	/**
	 * @return market
	 */
	@Nullable(false)
	BCiKeyValueOTO<BCcDataId, String> getMarket();

	/**
	 * @return mandant
	 */
	@Nullable(false)
	BCiKeyValueOTO<BCcDataId, String> getMandant();

	/**
	 * @return financial approval customer category
	 */
	@Nullable(false)
	BCiKeyValueOTO<BCcDataId, String> getFinancialApprovalCustomerCategory();

	/**
	 * @return financial approval car segment
	 */
	@Nullable(false)
	BCiKeyValueOTO<BCcDataId, String> getFinancialApprovalCarSegment();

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
	@Nullable(value = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.EMAIL_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.EMAIL_LENGTH)
	String getEmail();

	/**
	 * @return comment
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.COMMENT_NULLABLE)
	String getComment();

	/* Action permissions */

	/**
	 * @return modification permission level
	 */
	BCnPermissionLevel getFinancialApprovalEmailNotificationModificationPermissionLevel();

	/**
	 * @return deletion permission level
	 */
	BCnPermissionLevel getFinancialApprovalEmailNotificationDeletionPermissionLevel();
}
