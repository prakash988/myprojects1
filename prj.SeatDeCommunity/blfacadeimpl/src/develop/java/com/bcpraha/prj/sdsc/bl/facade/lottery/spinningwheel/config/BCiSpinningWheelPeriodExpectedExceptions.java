package com.bcpraha.prj.sdsc.bl.facade.lottery.spinningwheel.config;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiSpinningWheelPeriodExpectedExceptions}
 * </p>
 * <p>
 * Description: Spinning wheel period expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 19.07.2024 8:51
 */
public interface BCiSpinningWheelPeriodExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return exception
	 */
	Class<?> getExpectedSpinningWheelPeriodCopyingException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedSpinningWheelPeriodPublicationException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedSpinningWheelPeriodWithdrawalException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedSpinningWheelPeriodValidationException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedSpinningWheelDrawReportGenerationException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedSpinningWheelPrizeOverviewReportGenerationException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedSpinningWheelDailyOverviewReportGenerationException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedSpinningWheelSalesmanReportGenerationException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedNewSpinningWheelPrizesDistributionException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedAllSpinningWheelPrizesRedistributionException();

	/**
	 * @return expected exceptions for base data
	 */
	BCiSpinningWheelConfigurationModifiableDataExpectedExceptions getSpinningWheelPeriodBaseDataExpectedExceptions();

	/**
	 * @return expected exceptions for base rules definition
	 */
	BCiSpinningWheelConfigurationModifiableDataExpectedExceptions getSpinningWheelRulesDefinitionExpectedExceptions();
}
