package com.bcpraha.prj.sdsc.bl.facade.lottery.spinningwheel.config;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcSpinningWheelPeriodExpectedExceptions}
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
 * @date 19.07.2024 9:12
 */
public class BCcSpinningWheelPeriodExpectedExceptions extends BCcExpectedExceptions implements BCiSpinningWheelPeriodExpectedExceptions {

	private final Class<?> expectedSpinningWheelPeriodCopyingException;
	private final Class<?> expectedSpinningWheelPeriodPublicationException;
	private final Class<?> expectedSpinningWheelPeriodWithdrawalException;
	private final Class<?> expectedSpinningWheelPeriodValidationException;
	private final Class<?> expectedSpinningWheelDrawReportGenerationException;
	private final Class<?> expectedSpinningWheelPrizeOverviewReportGenerationException;
	private final Class<?> expectedSpinningWheelDailyOverviewReportGenerationException;
	private final Class<?> expectedSpinningWheelSalesmanReportGenerationException;
	private final Class<?> expectedNewSpinningWheelPrizesDistributionException;
	private final Class<?> expectedAllSpinningWheelPrizesRedistributionException;
	private final BCiSpinningWheelConfigurationModifiableDataExpectedExceptions spinningWheelPeriodBaseDataExpectedExceptions;
	private final BCiSpinningWheelConfigurationModifiableDataExpectedExceptions spinningWheelRulesDefinitionExpectedExceptions;

	/**
	 * Constructs {@link BCcSpinningWheelPeriodExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass expected exception
	 * @param aBrowseExportExceptionClass expected exception
	 * @param aViewDetailExceptionClass expected exception
	 * @param aCreationExceptionClass expected exception
	 * @param aModificationExceptionClass expected exception
	 * @param aDeletionExceptionClass expected exception
	 * @param aExpectedSpinningWheelPeriodCopyingException expected exception
	 * @param aExpectedSpinningWheelPeriodPublicationException expected exception
	 * @param aExpectedSpinningWheelPeriodWithdrawalException expected exception
	 * @param aExpectedSpinningWheelPeriodValidationException expected exception
	 * @param aExpectedSpinningWheelDrawReportGenerationException expected exception
	 * @param aExpectedSpinningWheelPrizeOverviewReportGenerationException expected exception
	 * @param aExpectedSpinningWheelDailyOverviewReportGenerationException expected exception
	 * @param aExpectedSpinningWheelSalesmanReportGenerationException expected exception
	 * @param aExpectedNewSpinningWheelPrizesDistributionException expected exception
	 * @param aExpectedAllSpinningWheelPrizesRedistributionException expected exception
	 * @param aSpinningWheelPeriodBaseDataExpectedExceptions expected exceptions
	 * @param aSpinningWheelRulesDefinitionExpectedExceptions expected exceptions
	 */
	public BCcSpinningWheelPeriodExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedSpinningWheelPeriodCopyingException,
			Class<?> aExpectedSpinningWheelPeriodPublicationException,
			Class<?> aExpectedSpinningWheelPeriodWithdrawalException,
			Class<?> aExpectedSpinningWheelPeriodValidationException,
			Class<?> aExpectedSpinningWheelDrawReportGenerationException,
			Class<?> aExpectedSpinningWheelPrizeOverviewReportGenerationException,
			Class<?> aExpectedSpinningWheelDailyOverviewReportGenerationException,
			Class<?> aExpectedSpinningWheelSalesmanReportGenerationException,
			Class<?> aExpectedNewSpinningWheelPrizesDistributionException,
			Class<?> aExpectedAllSpinningWheelPrizesRedistributionException,
			BCiSpinningWheelConfigurationModifiableDataExpectedExceptions aSpinningWheelPeriodBaseDataExpectedExceptions,
			BCiSpinningWheelConfigurationModifiableDataExpectedExceptions aSpinningWheelRulesDefinitionExpectedExceptions) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedSpinningWheelPeriodCopyingException = aExpectedSpinningWheelPeriodCopyingException;
		expectedSpinningWheelPeriodPublicationException = aExpectedSpinningWheelPeriodPublicationException;
		expectedSpinningWheelPeriodWithdrawalException = aExpectedSpinningWheelPeriodWithdrawalException;
		expectedSpinningWheelPeriodValidationException = aExpectedSpinningWheelPeriodValidationException;
		expectedSpinningWheelDrawReportGenerationException = aExpectedSpinningWheelDrawReportGenerationException;
		expectedSpinningWheelPrizeOverviewReportGenerationException = aExpectedSpinningWheelPrizeOverviewReportGenerationException;
		expectedSpinningWheelDailyOverviewReportGenerationException = aExpectedSpinningWheelDailyOverviewReportGenerationException;
		expectedSpinningWheelSalesmanReportGenerationException = aExpectedSpinningWheelSalesmanReportGenerationException;
		expectedNewSpinningWheelPrizesDistributionException = aExpectedNewSpinningWheelPrizesDistributionException;
		expectedAllSpinningWheelPrizesRedistributionException = aExpectedAllSpinningWheelPrizesRedistributionException;
		spinningWheelPeriodBaseDataExpectedExceptions = aSpinningWheelPeriodBaseDataExpectedExceptions;
		spinningWheelRulesDefinitionExpectedExceptions = aSpinningWheelRulesDefinitionExpectedExceptions;
	}

	/**
	 * @param aExceptionClass expected exception
	 * @param aDataExpectedExceptions expected exceptions
	 */
	public BCcSpinningWheelPeriodExpectedExceptions(
			Class<?> aExceptionClass,
			BCiSpinningWheelConfigurationModifiableDataExpectedExceptions aDataExpectedExceptions) {
		super(aExceptionClass);
		expectedSpinningWheelPeriodCopyingException = aExceptionClass;
		expectedSpinningWheelPeriodPublicationException = aExceptionClass;
		expectedSpinningWheelPeriodWithdrawalException = aExceptionClass;
		expectedSpinningWheelPeriodValidationException = aExceptionClass;
		expectedSpinningWheelDrawReportGenerationException = aExceptionClass;
		expectedSpinningWheelPrizeOverviewReportGenerationException = aExceptionClass;
		expectedSpinningWheelDailyOverviewReportGenerationException = aExceptionClass;
		expectedSpinningWheelSalesmanReportGenerationException = aExceptionClass;
		expectedNewSpinningWheelPrizesDistributionException = aExceptionClass;
		expectedAllSpinningWheelPrizesRedistributionException = aExceptionClass;
		spinningWheelPeriodBaseDataExpectedExceptions = aDataExpectedExceptions;
		spinningWheelRulesDefinitionExpectedExceptions = aDataExpectedExceptions;
	}

	/**
	 * @return the expectedSpinningWheelPeriodCopyingException
	 */
	@Override
	public Class<?> getExpectedSpinningWheelPeriodCopyingException() {
		return expectedSpinningWheelPeriodCopyingException;
	}

	/**
	 * @return the expectedSpinningWheelPeriodPublicationException
	 */
	@Override
	public Class<?> getExpectedSpinningWheelPeriodPublicationException() {
		return expectedSpinningWheelPeriodPublicationException;
	}

	/**
	 * @return the expectedSpinningWheelPeriodWithdrawalException
	 */
	@Override
	public Class<?> getExpectedSpinningWheelPeriodWithdrawalException() {
		return expectedSpinningWheelPeriodWithdrawalException;
	}

	/**
	 * @return the expectedSpinningWheelPeriodValidationException
	 */
	@Override
	public Class<?> getExpectedSpinningWheelPeriodValidationException() {
		return expectedSpinningWheelPeriodValidationException;
	}

	/**
	 * @return the expectedSpinningWheelDrawReportGenerationException
	 */
	@Override
	public Class<?> getExpectedSpinningWheelDrawReportGenerationException() {
		return expectedSpinningWheelDrawReportGenerationException;
	}

	/**
	 * @return the expectedSpinningWheelPrizeOverviewReportGenerationException
	 */
	@Override
	public Class<?> getExpectedSpinningWheelPrizeOverviewReportGenerationException() {
		return expectedSpinningWheelPrizeOverviewReportGenerationException;
	}

	/**
	 * @return the expectedSpinningWheelDailyOverviewReportGenerationException
	 */
	@Override
	public Class<?> getExpectedSpinningWheelDailyOverviewReportGenerationException() {
		return expectedSpinningWheelDailyOverviewReportGenerationException;
	}

	/**
	 * @return the expectedSpinningWheelSalesmanReportGenerationException
	 */
	@Override
	public Class<?> getExpectedSpinningWheelSalesmanReportGenerationException() {
		return expectedSpinningWheelSalesmanReportGenerationException;
	}

	/**
	 * @return the expectedNewSpinningWheelPrizesDistributionException
	 */
	@Override
	public Class<?> getExpectedNewSpinningWheelPrizesDistributionException() {
		return expectedNewSpinningWheelPrizesDistributionException;
	}

	/**
	 * @return the expectedAllSpinningWheelPrizesRedistributionException
	 */
	@Override
	public Class<?> getExpectedAllSpinningWheelPrizesRedistributionException() {
		return expectedAllSpinningWheelPrizesRedistributionException;
	}

	/**
	 * @return the spinningWheelPeriodBaseDataExpectedExceptions
	 */
	@Override
	public BCiSpinningWheelConfigurationModifiableDataExpectedExceptions getSpinningWheelPeriodBaseDataExpectedExceptions() {
		return spinningWheelPeriodBaseDataExpectedExceptions;
	}

	/**
	 * @return the spinningWheelRulesDefinitionExpectedExceptions
	 */
	@Override
	public BCiSpinningWheelConfigurationModifiableDataExpectedExceptions getSpinningWheelRulesDefinitionExpectedExceptions() {
		return spinningWheelRulesDefinitionExpectedExceptions;
	}
}
