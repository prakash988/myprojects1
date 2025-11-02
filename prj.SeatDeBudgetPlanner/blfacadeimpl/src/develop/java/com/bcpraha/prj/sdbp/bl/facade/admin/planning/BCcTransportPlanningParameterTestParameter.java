package com.bcpraha.prj.sdbp.bl.facade.admin.planning;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcTransportPlanningParameterTestParameter}
 * </p>
 * <p>
 * Description: Transport planning parameter test parameter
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
public class BCcTransportPlanningParameterTestParameter implements BCiTransportPlanningParameterTestParameter {

	private final BCcDataId transportPlanningParameterId;
	private final Date validSince;
	private final Date validUntil;
	private final List<BCcDataId> carModelIdList;
	private final Integer expectedTransportPlanningParameterCount;
	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * @param aTransportPlanningParameterId parameter id
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aCarModelIdList car model id list
	 * @param aExpectedTransportPlanningParameterCount expected count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcTransportPlanningParameterTestParameter(
			BCcDataId aTransportPlanningParameterId,
			Date aValidSince,
			Date aValidUntil,
			List<BCcDataId> aCarModelIdList, Integer aExpectedTransportPlanningParameterCount,
			BCiExpectedExceptions aExpectedExceptions) {
		transportPlanningParameterId = aTransportPlanningParameterId;
		validSince = aValidSince;
		validUntil = aValidUntil;
		carModelIdList = aCarModelIdList;
		expectedTransportPlanningParameterCount = aExpectedTransportPlanningParameterCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getTransportPlanningParameterId() {
		return transportPlanningParameterId;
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
	public List<BCcDataId> getCarModelIdList() {
		return carModelIdList;
	}

	@Override
	public Integer getExpectedTransportPlanningParameterCount() {
		return expectedTransportPlanningParameterCount;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
