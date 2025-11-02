package com.bcpraha.prj.sdbp.bl.facade.admin.planning;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcStockPlanningParameterTestParameter}
 * </p>
 * <p>
 * Description: Stock planning parameter test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.05.2021 14:37
 */
public class BCcStockPlanningParameterTestParameter implements BCiStockPlanningParameterTestParameter {

	private final BCcDataId stockPlanningParameterId;
	private final List<BCcDataId> carModelIdList;
	private final List<BCcDataId> customerCategoryIdList;
	private final Date validSince;
	private final Date validUntil;
	private final Integer expectedStockPlanningParameterCount;
	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * @param aStockPlanningParameterId stock planning parameter id
	 * @param aCarModelIdList car model id list
	 * @param aCustomerCategoryIdList customer category id list
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aExpectedStockPlanningParameterCount expected count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcStockPlanningParameterTestParameter(
			BCcDataId aStockPlanningParameterId,
			List<BCcDataId> aCarModelIdList,
			List<BCcDataId> aCustomerCategoryIdList,
			Date aValidSince,
			Date aValidUntil,
			Integer aExpectedStockPlanningParameterCount,
			BCiExpectedExceptions aExpectedExceptions) {

		stockPlanningParameterId = aStockPlanningParameterId;
		carModelIdList = aCarModelIdList;
		customerCategoryIdList = aCustomerCategoryIdList;
		validSince = aValidSince;
		validUntil = aValidUntil;
		expectedStockPlanningParameterCount = aExpectedStockPlanningParameterCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public Integer getExpectedStockPlanningParameterCount() {
		return expectedStockPlanningParameterCount;
	}

	@Override
	public BCcDataId getStockPlanningParameterId() {
		return stockPlanningParameterId;
	}

	@Override
	public List<BCcDataId> getCarModelIdList() {
		return carModelIdList;
	}

	@Override
	public List<BCcDataId> getCustomerCategoryIdList() {
		return customerCategoryIdList;
	}

	@Override
	public Date getValidSince() {
		return validSince;
	}

	@Override
	public Date getValidUntil() {
		return validUntil;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
