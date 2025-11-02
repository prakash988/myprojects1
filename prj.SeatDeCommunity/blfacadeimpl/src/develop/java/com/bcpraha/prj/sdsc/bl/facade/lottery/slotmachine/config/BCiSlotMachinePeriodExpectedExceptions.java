package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiSlotMachinePeriodExpectedExceptions}
 * </p>
 * <p>
 * Description: Slot machine period expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.09.2017 16:05
 */
public interface BCiSlotMachinePeriodExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return exception
	 */
	Class<?> getExpectedSlotMachinePeriodCopyingException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedSlotMachinePeriodPublicationException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedSlotMachinePeriodWithdrawalException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedSlotMachinePeriodValidationException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedSlotMachineDrawReportGenerationException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedSlotMachinePrizeOverviewReportGenerationException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedSlotMachineDailyOverviewReportGenerationException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedSlotMachineSalesmanReportGenerationException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedNewSlotMachinePrizesDistributionException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedAllSlotMachinePrizesRedistributionException();

	/**
	 * @return expected exceptions for base data
	 */
	BCiSlotMachineConfigurationModifiableDataExpectedExceptions getSlotMachinePeriodBaseDataExpectedExceptions();

	/**
	 * @return expected exceptions for info layout definition data
	 */
	BCiSlotMachineConfigurationModifiableDataExpectedExceptions getSlotMachineInfoLayoutDefinitionDataExpectedExceptions();

	/**
	 * @return expected exceptions for panel layout definition data
	 */
	BCiSlotMachineConfigurationModifiableDataExpectedExceptions getSlotMachinePanelLayoutDefinitionDataExpectedExceptions();

	/**
	 * @return expected exceptions for base rules definition
	 */
	BCiSlotMachineConfigurationModifiableDataExpectedExceptions getSlotMachineRulesDefinitionExpectedExceptions();

	/**
	 * @return expected exceptions for overview definition data
	 */
	BCiSlotMachineConfigurationModifiableDataExpectedExceptions getSlotMachineOverviewDefinitionDataExpectedExceptions();

	/**
	 * @return expected exceptions for prize overview data
	 */
	BCiSlotMachineConfigurationModifiableDataExpectedExceptions getSlotMachinePrizeOverviewDefinitionDataExpectedExceptions();

}
