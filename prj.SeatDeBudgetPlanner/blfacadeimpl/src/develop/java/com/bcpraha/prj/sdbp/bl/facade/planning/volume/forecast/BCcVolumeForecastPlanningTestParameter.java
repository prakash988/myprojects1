package com.bcpraha.prj.sdbp.bl.facade.planning.volume.forecast;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcVolumeForecastPlanningTestParameter}
 * </p>
 * <p>
 * Description: Volume forecast planning test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.05.2022 9:47
 */
public class BCcVolumeForecastPlanningTestParameter extends BCcCommonTestParameter implements BCiVolumeForecastPlanningTestParameter {

	private final BCcDataId volumeForecastPlanId;
	private final BCcDataId planningInstrumentInputId;
	private final BCnDataSourceType dataSourceType;
	private final String volumeForecastPlanFilePath;
	private final BCiVolumeForecastPlanningExpectedExceptions expectedExceptions;

	/**
	 * @param aUserTestParameter user
	 * @param aVolumeForecastPlanId volume forecast plan id
	 * @param aPlanningInstrumentInputId planning instrument input id
	 * @param aDataSourceType data source type
	 * @param aVolumeForecastPlanFilePath volume forecast plan file path
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcVolumeForecastPlanningTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aVolumeForecastPlanId,
			BCcDataId aPlanningInstrumentInputId,
			BCnDataSourceType aDataSourceType,
			String aVolumeForecastPlanFilePath,
			BCiVolumeForecastPlanningExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);
		volumeForecastPlanId = aVolumeForecastPlanId;
		planningInstrumentInputId = aPlanningInstrumentInputId;
		dataSourceType = aDataSourceType;
		volumeForecastPlanFilePath = aVolumeForecastPlanFilePath;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getVolumeForecastPlanId() {
		return volumeForecastPlanId;
	}

	@Override
	public BCcDataId getPlanningInstrumentInputId() {
		return planningInstrumentInputId;
	}

	@Override
	public BCnDataSourceType getDataSourceType() {
		return dataSourceType;
	}

	@Override
	public String getVolumeForecastPlanFilePath() {
		return volumeForecastPlanFilePath;
	}

	@Override
	public BCiVolumeForecastPlanningExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
