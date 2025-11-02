package com.bcpraha.prj.sdbp.bl.facade.admin.carmodel;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;

/**
 * <p>
 * Title: {@link BCcCarModelTestParameter}
 * </p>
 * <p>
 * Description: Car model test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 7/19/2023 3:52 PM
 */
public class BCcCarModelTestParameter implements BCiCarModelTestParameter {

	private final Integer expectedCarModelCount;
	private final BCcDataId carModelId;
	private final BCnCarBrand carBrand;
	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCarModelFacadeTestParameter}
	 *
	 * @param aExpectedCarModelCount expected car model count
	 * @param aCarModelId car model ID
	 * @param aCarBrand car brand
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcCarModelTestParameter(
			Integer aExpectedCarModelCount,
			BCcDataId aCarModelId,
			BCnCarBrand aCarBrand,
			BCiExpectedExceptions aExpectedExceptions) {
		expectedCarModelCount = aExpectedCarModelCount;
		carModelId = aCarModelId;
		carBrand = aCarBrand;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public Integer getExpectedCarModelCount() {
		return expectedCarModelCount;
	}

	@Override
	public BCcDataId getCarModelId() {
		return carModelId;
	}

	@Override
	public BCnCarBrand getCarBrand() {
		return carBrand;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
