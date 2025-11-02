package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcSlotMachinePeriodExpectedExceptions}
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
 * @date 20.09.2017 16:14
 */
public class BCcSlotMachinePeriodExpectedExceptions extends BCcExpectedExceptions implements BCiSlotMachinePeriodExpectedExceptions {

	private final Class<?> expectedSlotMachinePeriodCopyingException;
	private final Class<?> expectedSlotMachinePeriodPublicationException;
	private final Class<?> expectedSlotMachinePeriodWithdrawalException;
	private final Class<?> expectedSlotMachinePeriodValidationException;
	private final Class<?> expectedSlotMachineDrawReportGenerationException;
	private final Class<?> expectedSlotMachinePrizeOverviewReportGenerationException;
	private final Class<?> expectedSlotMachineDailyOverviewReportGenerationException;
	private final Class<?> expectedSlotMachineSalesmanReportGenerationException;
	private final Class<?> expectedNewSlotMachinePrizesDistributionException;
	private final Class<?> expectedAllSlotMachinePrizesRedistributionException;
	private final BCiSlotMachineConfigurationModifiableDataExpectedExceptions slotMachineBaseDataExpectedExceptions;
	private final BCiSlotMachineConfigurationModifiableDataExpectedExceptions slotMachineInfoLayoutDefinitionDataExpectedExceptions;
	private final BCiSlotMachineConfigurationModifiableDataExpectedExceptions slotMachinePanelLayoutDefinitionDataExpectedExceptions;
	private final BCiSlotMachineConfigurationModifiableDataExpectedExceptions slotMachineRulesDefinitionExpectedExceptions;
	private final BCiSlotMachineConfigurationModifiableDataExpectedExceptions slotMachineOverviewDefinitionDataExpectedExceptions;
	private final BCiSlotMachineConfigurationModifiableDataExpectedExceptions slotMachinePrizeOverviewDefinitionDataExpectedExceptions;

	/**
	 * Constructs {@link BCcExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 * @param aExpectedSlotMachinePeriodCopyingException copy expected exception
	 * @param aExpectedSlotMachinePeriodPublicationException expected exceptions
	 * @param aExpectedSlotMachinePeriodWithdrawalException expected exceptions
	 * @param aExpectedSlotMachinePeriodValidationException expected exceptions
	 * @param aExpectedSlotMachineDrawReportGenerationException expected exceptions
	 * @param aExpectedSlotMachinePrizeOverviewReportGenerationException expected exceptions
	 * @param aExpectedSlotMachineDailyOverviewReportGenerationException expected exceptions
	 * @param aExpectedSlotMachineSalesmanReportGenerationException expected exceptions
	 * @param aExpectedNewSlotMachinePrizesDistributionException expected exceptions
	 * @param aExpectedAllSlotMachinePrizesRedistributionException expected exceptions
	 * @param aSlotMachineBaseDataExpectedExceptions expected data exceptions
	 * @param aSlotMachineInfoLayoutDefinitionDataExpectedExceptions expected data exceptions
	 * @param aSlotMachinePanelLayoutDefinitionDataExpectedExceptions expected data exceptions
	 * @param aSlotMachineRulesDefinitionExpectedExceptions expected data exceptions
	 * @param aSlotMachineOverviewDefinitionDataExpectedExceptions expected data exceptions
	 * @param aSlotMachinePrizeOverviewDefinitionDataExpectedExceptions expected data exceptions
	 */
	public BCcSlotMachinePeriodExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedSlotMachinePeriodCopyingException,
			Class<?> aExpectedSlotMachinePeriodPublicationException,
			Class<?> aExpectedSlotMachinePeriodWithdrawalException,
			Class<?> aExpectedSlotMachinePeriodValidationException,
			Class<?> aExpectedSlotMachineDrawReportGenerationException,
			Class<?> aExpectedSlotMachinePrizeOverviewReportGenerationException,
			Class<?> aExpectedSlotMachineDailyOverviewReportGenerationException,
			Class<?> aExpectedSlotMachineSalesmanReportGenerationException, Class<?> aExpectedNewSlotMachinePrizesDistributionException,
			Class<?> aExpectedAllSlotMachinePrizesRedistributionException,
			BCiSlotMachineConfigurationModifiableDataExpectedExceptions aSlotMachineBaseDataExpectedExceptions,
			BCiSlotMachineConfigurationModifiableDataExpectedExceptions aSlotMachineInfoLayoutDefinitionDataExpectedExceptions,
			BCiSlotMachineConfigurationModifiableDataExpectedExceptions aSlotMachinePanelLayoutDefinitionDataExpectedExceptions,
			BCiSlotMachineConfigurationModifiableDataExpectedExceptions aSlotMachineRulesDefinitionExpectedExceptions,
			BCiSlotMachineConfigurationModifiableDataExpectedExceptions aSlotMachineOverviewDefinitionDataExpectedExceptions,
			BCiSlotMachineConfigurationModifiableDataExpectedExceptions aSlotMachinePrizeOverviewDefinitionDataExpectedExceptions) {

		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);

		expectedSlotMachinePeriodCopyingException = aExpectedSlotMachinePeriodCopyingException;
		expectedSlotMachinePeriodPublicationException = aExpectedSlotMachinePeriodPublicationException;
		expectedSlotMachinePeriodWithdrawalException = aExpectedSlotMachinePeriodWithdrawalException;
		expectedSlotMachinePeriodValidationException = aExpectedSlotMachinePeriodValidationException;
		expectedSlotMachineDrawReportGenerationException = aExpectedSlotMachineDrawReportGenerationException;
		expectedSlotMachinePrizeOverviewReportGenerationException = aExpectedSlotMachinePrizeOverviewReportGenerationException;
		expectedSlotMachineDailyOverviewReportGenerationException = aExpectedSlotMachineDailyOverviewReportGenerationException;
		expectedSlotMachineSalesmanReportGenerationException = aExpectedSlotMachineSalesmanReportGenerationException;
		expectedNewSlotMachinePrizesDistributionException = aExpectedNewSlotMachinePrizesDistributionException;
		expectedAllSlotMachinePrizesRedistributionException = aExpectedAllSlotMachinePrizesRedistributionException;
		slotMachineBaseDataExpectedExceptions = aSlotMachineBaseDataExpectedExceptions;
		slotMachineInfoLayoutDefinitionDataExpectedExceptions = aSlotMachineInfoLayoutDefinitionDataExpectedExceptions;
		slotMachinePanelLayoutDefinitionDataExpectedExceptions = aSlotMachinePanelLayoutDefinitionDataExpectedExceptions;
		slotMachineRulesDefinitionExpectedExceptions = aSlotMachineRulesDefinitionExpectedExceptions;
		slotMachineOverviewDefinitionDataExpectedExceptions = aSlotMachineOverviewDefinitionDataExpectedExceptions;
		slotMachinePrizeOverviewDefinitionDataExpectedExceptions = aSlotMachinePrizeOverviewDefinitionDataExpectedExceptions;
	}

	/**
	 * Constructs {@link BCcExpectedExceptions}
	 *
	 * @param aExceptionClass expected exception
	 * @param aDataExpectedExceptions expected data exceptions
	 */
	public BCcSlotMachinePeriodExpectedExceptions(
			Class<?> aExceptionClass,
			BCiSlotMachineConfigurationModifiableDataExpectedExceptions aDataExpectedExceptions) {
		super(aExceptionClass);

		expectedSlotMachinePeriodCopyingException = aExceptionClass;
		expectedSlotMachinePeriodPublicationException = aExceptionClass;
		expectedSlotMachinePeriodWithdrawalException = aExceptionClass;
		expectedSlotMachinePeriodValidationException = aExceptionClass;
		expectedSlotMachineDrawReportGenerationException = aExceptionClass;
		expectedSlotMachinePrizeOverviewReportGenerationException = aExceptionClass;
		expectedSlotMachineDailyOverviewReportGenerationException = aExceptionClass;
		expectedSlotMachineSalesmanReportGenerationException = aExceptionClass;
		expectedNewSlotMachinePrizesDistributionException = aExceptionClass;
		expectedAllSlotMachinePrizesRedistributionException = aExceptionClass;
		slotMachineBaseDataExpectedExceptions = aDataExpectedExceptions;
		slotMachineInfoLayoutDefinitionDataExpectedExceptions = aDataExpectedExceptions;
		slotMachinePanelLayoutDefinitionDataExpectedExceptions = aDataExpectedExceptions;
		slotMachineRulesDefinitionExpectedExceptions = aDataExpectedExceptions;
		slotMachineOverviewDefinitionDataExpectedExceptions = aDataExpectedExceptions;
		slotMachinePrizeOverviewDefinitionDataExpectedExceptions = aDataExpectedExceptions;
	}

	@Override
	public Class<?> getExpectedSlotMachinePeriodCopyingException() {
		return expectedSlotMachinePeriodCopyingException;
	}

	@Override
	public Class<?> getExpectedSlotMachinePeriodPublicationException() {
		return expectedSlotMachinePeriodPublicationException;
	}

	@Override
	public Class<?> getExpectedSlotMachinePeriodWithdrawalException() {
		return expectedSlotMachinePeriodWithdrawalException;
	}

	@Override
	public Class<?> getExpectedSlotMachinePeriodValidationException() {
		return expectedSlotMachinePeriodValidationException;
	}

	@Override
	public Class<?> getExpectedSlotMachineDrawReportGenerationException() {
		return expectedSlotMachineDrawReportGenerationException;
	}

	@Override
	public Class<?> getExpectedSlotMachinePrizeOverviewReportGenerationException() {
		return expectedSlotMachinePrizeOverviewReportGenerationException;
	}

	@Override
	public Class<?> getExpectedSlotMachineDailyOverviewReportGenerationException() {
		return expectedSlotMachineDailyOverviewReportGenerationException;
	}

	@Override
	public Class<?> getExpectedSlotMachineSalesmanReportGenerationException() {
		return expectedSlotMachineSalesmanReportGenerationException;
	}

	@Override
	public Class<?> getExpectedNewSlotMachinePrizesDistributionException() {
		return expectedNewSlotMachinePrizesDistributionException;
	}

	@Override
	public Class<?> getExpectedAllSlotMachinePrizesRedistributionException() {
		return expectedAllSlotMachinePrizesRedistributionException;
	}

	@Override
	public BCiSlotMachineConfigurationModifiableDataExpectedExceptions getSlotMachinePeriodBaseDataExpectedExceptions() {
		return slotMachineBaseDataExpectedExceptions;
	}

	@Override
	public BCiSlotMachineConfigurationModifiableDataExpectedExceptions getSlotMachineInfoLayoutDefinitionDataExpectedExceptions() {
		return slotMachineInfoLayoutDefinitionDataExpectedExceptions;
	}

	@Override
	public BCiSlotMachineConfigurationModifiableDataExpectedExceptions getSlotMachinePanelLayoutDefinitionDataExpectedExceptions() {
		return slotMachinePanelLayoutDefinitionDataExpectedExceptions;
	}

	@Override
	public BCiSlotMachineConfigurationModifiableDataExpectedExceptions getSlotMachineRulesDefinitionExpectedExceptions() {
		return slotMachineRulesDefinitionExpectedExceptions;
	}

	@Override
	public BCiSlotMachineConfigurationModifiableDataExpectedExceptions getSlotMachineOverviewDefinitionDataExpectedExceptions() {
		return slotMachineOverviewDefinitionDataExpectedExceptions;
	}

	@Override
	public BCiSlotMachineConfigurationModifiableDataExpectedExceptions getSlotMachinePrizeOverviewDefinitionDataExpectedExceptions() {
		return slotMachinePrizeOverviewDefinitionDataExpectedExceptions;
	}
}
