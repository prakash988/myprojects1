package com.bcpraha.prj.sdbp.bl.facade.budget.analysis;

import java.util.Objects;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcBudgetAnalysisCondition}
 * </p>
 * <p>
 * Description: Budget analysis condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.05.2021 11:37
 */
public class BCcBudgetAnalysisCondition {

	private final BCcDataId carModelId;
	private final BCcDataId customerCategoryId;
	private final BCcDataId promoteActionVersionId;

	/**
	 * @param aCarModelId the car model id
	 * @param aCustomerCategoryId the customer category id
	 * @param aPromoteActionVersionId the promote action version id
	 */
	public BCcBudgetAnalysisCondition(BCcDataId aCarModelId, BCcDataId aCustomerCategoryId, BCcDataId aPromoteActionVersionId) {
		promoteActionVersionId = aPromoteActionVersionId;
		carModelId = aCarModelId;
		customerCategoryId = aCustomerCategoryId;
	}

	/**
	 * Gets car model id.
	 *
	 * @return the car model id
	 */
	public BCcDataId getCarModelId() {
		return carModelId;
	}

	/**
	 * Gets customer category id.
	 *
	 * @return the customer category id
	 */
	public BCcDataId getCustomerCategoryId() {
		return customerCategoryId;
	}

	/**
	 * Gets promote action version id.
	 *
	 * @return the promote action version id
	 */
	public BCcDataId getPromoteActionVersionId() {
		return promoteActionVersionId;
	}

	@Override
	public boolean equals(Object aO) {
		if (this == aO) {
			return true;
		}
		if (aO == null || getClass() != aO.getClass()) {
			return false;
		}
		BCcBudgetAnalysisCondition that = (BCcBudgetAnalysisCondition) aO;
		return Objects.equals(carModelId, that.carModelId) && Objects.equals(customerCategoryId, that.customerCategoryId)
				&& Objects.equals(promoteActionVersionId, that.promoteActionVersionId);
	}

	@Override
	public int hashCode() {
		return Objects.hash(carModelId, customerCategoryId, promoteActionVersionId);
	}
}
