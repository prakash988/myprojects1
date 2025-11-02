package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.plan;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcPromoteActionPlanTestParameter}
 * </p>
 * <p>
 * Description: promote action planning version test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/23/2019 12:19 PM
 */
public class BCcPromoteActionPlanTestParameter implements BCiPromoteActionPlanTestParameter {

	private final BCcDataId promoteActionVersionId;
	private final BCcDataId promoteActionSectionApprovalId;
	private final BigDecimal simplePlanBudget;
	private final Integer simplePlanVolumeValue;
	private final String budgetPlanDocumentPath;
	private final BCcDataId tocInternalDocumentId;
	private final BCcDataId tocDealerDocumentId;
	private final BCcDataId tocCustomerDocumentId;
	private final Double expectedPlannedBudget;
	private final Integer expectedPlannedVolumeValue;

	private final BCiPromoteActionPlanExpectedExceptions expectedExceptions;

	/**
	 * @param aPromoteActionVersionId the identifier of the promote action version
	 * @param aPromoteActionSectionApprovalId the identifier of the promote action section approval
	 * @param aSimplePlanBudget simple plan budget
	 * @param aSimplePlanVolumeValue simple plan volume value
	 * @param aBudgetPlanDocumentPath the identifier of the budget plan document
	 * @param aTocInternalDocumentId the identifier of the internal document
	 * @param aTocDealerDocumentId the identifier of the dealer document
	 * @param aTocCustomerDocumentId the identifier of the dealer document
	 * @param aExpectedPlannedBudget expected planned budget
	 * @param aExpectedPlannedVolumeValue expected planned volume value
	 * @param aExpectedExceptions expected exception
	 */
	public BCcPromoteActionPlanTestParameter(
			BCcDataId aPromoteActionVersionId,
			BCcDataId aPromoteActionSectionApprovalId,
			BigDecimal aSimplePlanBudget,
			Integer aSimplePlanVolumeValue,
			String aBudgetPlanDocumentPath,
			BCcDataId aTocInternalDocumentId,
			BCcDataId aTocDealerDocumentId,
			BCcDataId aTocCustomerDocumentId,
			Double aExpectedPlannedBudget,
			Integer aExpectedPlannedVolumeValue,
			BCiPromoteActionPlanExpectedExceptions aExpectedExceptions) {
		promoteActionVersionId = aPromoteActionVersionId;
		promoteActionSectionApprovalId = aPromoteActionSectionApprovalId;
		simplePlanBudget = aSimplePlanBudget;
		simplePlanVolumeValue = aSimplePlanVolumeValue;
		budgetPlanDocumentPath = aBudgetPlanDocumentPath;
		tocInternalDocumentId = aTocInternalDocumentId;
		tocDealerDocumentId = aTocDealerDocumentId;
		tocCustomerDocumentId = aTocCustomerDocumentId;
		expectedPlannedBudget = aExpectedPlannedBudget;
		expectedPlannedVolumeValue = aExpectedPlannedVolumeValue;
		expectedExceptions = aExpectedExceptions;
	}

	/**
	 * @return the promoteActionVersionId
	 */
	@Override
	public BCcDataId getPromoteActionVersionId() {
		return promoteActionVersionId;
	}

	@Override
	public BCcDataId getPromoteActionSectionApprovalId() {
		return promoteActionSectionApprovalId;
	}

	@Override
	public BigDecimal getSimplePlanBudget() {
		return simplePlanBudget;
	}

	@Override
	public Integer getSimplePlanVolumeValue() {
		return simplePlanVolumeValue;
	}

	@Override
	public String getBudgetPlanDocumentPath() {
		return budgetPlanDocumentPath;
	}

	@Override
	public BCcDataId getTocInternalDocumentId() {
		return tocInternalDocumentId;
	}

	@Override
	public BCcDataId getTocDealerDocumentId() {
		return tocDealerDocumentId;
	}

	@Override
	public BCcDataId getTocCustomerDocumentId() {
		return tocCustomerDocumentId;
	}

	@Override
	public Double getExpectedPlannedBudget() {
		return expectedPlannedBudget;
	}

	@Override
	public Integer getExpectedPlannedVolumeValue() {
		return expectedPlannedVolumeValue;
	}

	@Override
	public BCiPromoteActionPlanExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
