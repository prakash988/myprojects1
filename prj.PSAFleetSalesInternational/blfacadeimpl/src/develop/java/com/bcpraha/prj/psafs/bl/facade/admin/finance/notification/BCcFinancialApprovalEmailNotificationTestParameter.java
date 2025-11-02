package com.bcpraha.prj.psafs.bl.facade.admin.finance.notification;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalEmailNotificationBuybackType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalEmailNotificationConfidentialType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalEmailNotificationF2mType;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalEmailNotificationTestParameter}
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
 * @date 10.08.2022 12:36
 */
public class BCcFinancialApprovalEmailNotificationTestParameter extends BCcCommonTestParameter
		implements BCiFinancialApprovalEmailNotificationTestParameter {

	private final BCcDataId financialApprovalEmailNotificationId;
	private final BCcDataId financialApprovalAuthorizationGroupId;
	private final BCcDataId marketId;
	private final BCcDataId mandantId;
	private final BCcDataId financialApprovalCustomerCategoryId;
	private final BCcDataId financialApprovalCarSegmentId;
	private final BCnFinancialApprovalEmailNotificationBuybackType buyback;
	private final BCnFinancialApprovalEmailNotificationF2mType f2m;
	private final BCnFinancialApprovalEmailNotificationConfidentialType confidential;
	private final String email;
	private final String comment;
	private final Integer expectedFinancialApprovalEmailNotificationCount;
	private final BCiFinancialApprovalEmailNotificationExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcFinancialApprovalEmailNotificationTestParameter}.
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aFinancialApprovalEmailNotificationId financial approval email notification id
	 * @param aFinancialApprovalAuthorizationGroupId financial approval authorization group ID
	 * @param aMarketId market ID
	 * @param aMandantId mandant ID
	 * @param aFinancialApprovalCustomerCategoryId financial approval customer category ID
	 * @param aFinancialApprovalCarSegmentId financial approval car segment ID
	 * @param aBuyback is buyback
	 * @param aF2m is F2M
	 * @param aConfidential is confidential
	 * @param aEmail email
	 * @param aComment the comment
	 * @param aExpectedFinancialApprovalEmailNotificationCount expected financial approval email notification count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcFinancialApprovalEmailNotificationTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aFinancialApprovalEmailNotificationId,
			BCcDataId aFinancialApprovalAuthorizationGroupId,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aFinancialApprovalCustomerCategoryId,
			BCcDataId aFinancialApprovalCarSegmentId,
			BCnFinancialApprovalEmailNotificationBuybackType aBuyback,
			BCnFinancialApprovalEmailNotificationF2mType aF2m,
			BCnFinancialApprovalEmailNotificationConfidentialType aConfidential,
			String aEmail,
			String aComment,
			int aExpectedFinancialApprovalEmailNotificationCount,
			BCiFinancialApprovalEmailNotificationExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);
		financialApprovalEmailNotificationId = aFinancialApprovalEmailNotificationId;
		financialApprovalAuthorizationGroupId = aFinancialApprovalAuthorizationGroupId;
		marketId = aMarketId;
		mandantId = aMandantId;
		financialApprovalCustomerCategoryId = aFinancialApprovalCustomerCategoryId;
		financialApprovalCarSegmentId = aFinancialApprovalCarSegmentId;
		buyback = aBuyback;
		f2m = aF2m;
		confidential = aConfidential;
		email = aEmail;
		comment = aComment;
		expectedFinancialApprovalEmailNotificationCount = aExpectedFinancialApprovalEmailNotificationCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getFinancialApprovalEmailNotificationId() {
		return financialApprovalEmailNotificationId;
	}

	@Override
	public BCcDataId getFinancialApprovalAuthorizationGroupId() {
		return financialApprovalAuthorizationGroupId;
	}

	@Override
	public BCcDataId getMarketId() {
		return marketId;
	}

	@Override
	public BCcDataId getMandantId() {
		return mandantId;
	}

	@Override
	public BCcDataId getFinancialApprovalCustomerCategoryId() {
		return financialApprovalCustomerCategoryId;
	}

	@Override
	public BCcDataId getFinancialApprovalCarSegmentId() {
		return financialApprovalCarSegmentId;
	}

	@Override
	public BCnFinancialApprovalEmailNotificationBuybackType getBuyback() {
		return buyback;
	}

	@Override
	public BCnFinancialApprovalEmailNotificationF2mType getF2m() {
		return f2m;
	}

	@Override
	public BCnFinancialApprovalEmailNotificationConfidentialType getConfidential() {
		return confidential;
	}

	@Override
	public String getEmail() {
		return email;
	}

	@Override
	public String getComment() {
		return comment;
	}

	@Override
	public int getExpectedFinancialApprovalEmailNotificationCount() {
		return expectedFinancialApprovalEmailNotificationCount;
	}

	@Override
	public BCiFinancialApprovalEmailNotificationExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
