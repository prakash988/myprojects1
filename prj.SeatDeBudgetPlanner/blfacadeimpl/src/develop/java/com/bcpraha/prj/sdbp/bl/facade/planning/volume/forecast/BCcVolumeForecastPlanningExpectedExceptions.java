package com.bcpraha.prj.sdbp.bl.facade.planning.volume.forecast;

/**
 * <p>
 * Title: {@link BCcVolumeForecastPlanningExpectedExceptions}
 * </p>
 * <p>
 * Description: Volume forecast planning expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.05.2022 9:44
 */
public class BCcVolumeForecastPlanningExpectedExceptions implements BCiVolumeForecastPlanningExpectedExceptions {

	private final Class<?> expectedVolumeForecastPlanDetailViewingException;
	private final Class<?> expectedVolumeForecastPlanCreationException;
	private final Class<?> expectedVolumeForecastPlanPublishException;
	private final Class<?> expectedVolumeForecastPlanTemplateGenerationException;
	private final Class<?> expectedVolumeForecastPlanDataExportException;

	/**
	 * @param aExpectedException exception
	 */
	public BCcVolumeForecastPlanningExpectedExceptions(
			Class<?> aExpectedException) {
		expectedVolumeForecastPlanDetailViewingException = aExpectedException;
		expectedVolumeForecastPlanCreationException = aExpectedException;
		expectedVolumeForecastPlanPublishException = aExpectedException;
		expectedVolumeForecastPlanTemplateGenerationException = aExpectedException;
		expectedVolumeForecastPlanDataExportException = aExpectedException;
	}

	/**
	 * @param aExpectedVolumeForecastPlanDetailViewingException exception
	 * @param aExpectedVolumeForecastPlanCreationException exception
	 * @param aExpectedVolumeForecastPlanPublishException exception
	 * @param aExpectedVolumeForecastPlanTemplateGenerationException exception
	 * @param aExpectedVolumeForecastPlanDataExportException exception
	 */
	public BCcVolumeForecastPlanningExpectedExceptions(
			Class<?> aExpectedVolumeForecastPlanDetailViewingException,
			Class<?> aExpectedVolumeForecastPlanCreationException,
			Class<?> aExpectedVolumeForecastPlanPublishException,
			Class<?> aExpectedVolumeForecastPlanTemplateGenerationException,
			Class<?> aExpectedVolumeForecastPlanDataExportException) {
		expectedVolumeForecastPlanDetailViewingException = aExpectedVolumeForecastPlanDetailViewingException;
		expectedVolumeForecastPlanCreationException = aExpectedVolumeForecastPlanCreationException;
		expectedVolumeForecastPlanPublishException = aExpectedVolumeForecastPlanPublishException;
		expectedVolumeForecastPlanTemplateGenerationException = aExpectedVolumeForecastPlanTemplateGenerationException;
		expectedVolumeForecastPlanDataExportException = aExpectedVolumeForecastPlanDataExportException;
	}

	@Override
	public Class<?> getExpectedVolumeForecastPlanDetailViewingException() {
		return expectedVolumeForecastPlanDetailViewingException;
	}

	@Override
	public Class<?> getExpectedVolumeForecastPlanCreationException() {
		return expectedVolumeForecastPlanCreationException;
	}

	@Override
	public Class<?> getExpectedVolumeForecastPlanPublishException() {
		return expectedVolumeForecastPlanPublishException;
	}

	@Override
	public Class<?> getExpectedVolumeForecastPlanTemplateGenerationException() {
		return expectedVolumeForecastPlanTemplateGenerationException;
	}

	@Override
	public Class<?> getExpectedVolumeForecastPlanDataExportException() {
		return expectedVolumeForecastPlanDataExportException;
	}
}
