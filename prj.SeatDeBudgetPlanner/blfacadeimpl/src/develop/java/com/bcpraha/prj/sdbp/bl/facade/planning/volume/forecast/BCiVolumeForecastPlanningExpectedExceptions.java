package com.bcpraha.prj.sdbp.bl.facade.planning.volume.forecast;

/**
 * <p>
 * Title: {@link BCiVolumeForecastPlanningExpectedExceptions}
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
 * @date 26.05.2022 9:17
 */
public interface BCiVolumeForecastPlanningExpectedExceptions {

	/**
	 * @return exception
	 */
	Class<?> getExpectedVolumeForecastPlanDetailViewingException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedVolumeForecastPlanCreationException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedVolumeForecastPlanPublishException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedVolumeForecastPlanTemplateGenerationException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedVolumeForecastPlanDataExportException();

}
