package com.bcpraha.prj.psafs.bl.facade.finance.approval.type.authorization;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationType;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTypeAuthorizationTestParameter}
 * </p>
 * <p>
 * Description: Financial Approval Type Authorization Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 30.06.2022 13:49
 */
public class BCcFinancialApprovalTypeAuthorizationTestParameter implements BCiFinancialApprovalTypeAuthorizationTestParameter {

	private final BCcDataId financialApprovalTypeAuthorizationId;
	private final BCcDataId authorizationGroupId;
	private final String authorizationGroupName;
	private final BCnFinancialApprovalAuthorizationType authorizationType;
	private final BCnFinancialApprovalAuthorizationLevel authorizationLevel;
	private final BCcFilterBinaryCondition<?> financialApprovalTypeAuthorizationFilterCondition;
	private final Integer ranking;
	private final Integer expectedFinancialApprovalTypeAuthorizationCount;
	private final Integer expectedFinancialApprovalTypeAuthorizationUserCount;
	private final BCiFinancialApprovalTypeAuthorizationExpectedExceptions expectedExceptions;

	/**
	 * @param aFinancialApprovalTypeAuthorizationId identifier of the transaction
	 * @param aAuthorizationGroupId identifier of the authorization group
	 * @param aAuthorizationGroupName authorization group name
	 * @param aAuthorizationType financial approval authorization type
	 * @param aAuthorizationLevel financial approval authorization level
	 * @param aFinancialApprovalTypeAuthorizationFilterCondition financial approval type authorization filter condition
	 * @param aRanking ranking
	 * @param aExpectedFinancialApprovalTypeAuthorizationCount expected financial approval type authorization count
	 * @param aExpectedFinancialApprovalTypeAuthorizationUserCount expected user count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcFinancialApprovalTypeAuthorizationTestParameter(
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			BCcDataId aAuthorizationGroupId,
			String aAuthorizationGroupName,
			BCnFinancialApprovalAuthorizationType aAuthorizationType,
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			BCcFilterBinaryCondition<?> aFinancialApprovalTypeAuthorizationFilterCondition,
			Integer aRanking, Integer aExpectedFinancialApprovalTypeAuthorizationCount,
			Integer aExpectedFinancialApprovalTypeAuthorizationUserCount,
			BCiFinancialApprovalTypeAuthorizationExpectedExceptions aExpectedExceptions) {
		financialApprovalTypeAuthorizationId = aFinancialApprovalTypeAuthorizationId;
		authorizationGroupId = aAuthorizationGroupId;
		authorizationGroupName = aAuthorizationGroupName;
		authorizationType = aAuthorizationType;
		authorizationLevel = aAuthorizationLevel;
		financialApprovalTypeAuthorizationFilterCondition = aFinancialApprovalTypeAuthorizationFilterCondition;
		ranking = aRanking;
		expectedFinancialApprovalTypeAuthorizationCount = aExpectedFinancialApprovalTypeAuthorizationCount;
		expectedFinancialApprovalTypeAuthorizationUserCount = aExpectedFinancialApprovalTypeAuthorizationUserCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getFinancialApprovalTypeAuthorizationId() {
		return financialApprovalTypeAuthorizationId;
	}

	@Override
	public BCcDataId getAuthorizationGroupId() {
		return authorizationGroupId;
	}

	@Override
	public String getAuthorizationGroupName() {
		return authorizationGroupName;
	}

	@Override
	public BCnFinancialApprovalAuthorizationType getAuthorizationType() {
		return authorizationType;
	}

	@Override
	public BCnFinancialApprovalAuthorizationLevel getAuthorizationLevel() {
		return authorizationLevel;
	}

	@Override
	public Integer getRanking() {
		return ranking;
	}

	@Override
	public BCcFilterBinaryCondition<?> getFinancialApprovalTypeAuthorizationFilterCondition() {
		return financialApprovalTypeAuthorizationFilterCondition;
	}

	@Override
	public Integer getExpectedFinancialApprovalTypeAuthorizationCount() {
		return expectedFinancialApprovalTypeAuthorizationCount;
	}

	@Override
	public Integer getExpectedFinancialApprovalTypeAuthorizationUserCount() {
		return expectedFinancialApprovalTypeAuthorizationUserCount;
	}

	@Override
	public BCiFinancialApprovalTypeAuthorizationExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
