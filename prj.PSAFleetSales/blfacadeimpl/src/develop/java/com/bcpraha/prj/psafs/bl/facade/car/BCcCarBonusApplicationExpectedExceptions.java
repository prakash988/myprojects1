package com.bcpraha.prj.psafs.bl.facade.car;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcCarBonusApplicationExpectedExceptions}
 * </p>
 * <p>
 * Description: Car expected exceptions implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 3. 3. 2014 13:46:16
 */
public class BCcCarBonusApplicationExpectedExceptions extends BCcExpectedExceptions implements BCiCarBonusApplicationExpectedExceptions {

	private final Class<?> carBonusApplicationReportGenerationExceptionClass;
	private final Class<?> carBonusApplicationGlobalBrowseViewExceptionClass;
	private final Class<?> carBonusApplicationPaymentListExceptionClass;
	private final Class<?> carBonusApplicationAdvertisingSubsidyGlobalBrowseViewExceptionClass;
	private final Class<?> carBonusApplicationAdvertisingSubsidyBrowseViewExceptionClass;
	private final Class<?> carBonusApplicationAdvertisingSubsidyBrowseExportExceptionClass;
	private final Class<?> externalCarBrowseViewExceptionClass;
	private final Class<?> externalCarBrowseExportExceptionClass;
	private final Class<?> carBonusApplicationOverviewViewingExceptionClass;
	private final Class<?> expectedCarBonusApplicationsUpdateException;

	/**
	 * Constructs {@link BCcCarBonusApplicationExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass ...
	 * @param aBrowseExportExceptionClass ...
	 * @param aViewDetailExceptionClass ...
	 * @param aCreationExceptionClass ...
	 * @param aModificationExceptionClass ...
	 * @param aDeletionExceptionClass ...
	 * @param aCarBonusApplicationReportGenerationExceptionClass ...
	 * @param aCarBonusApplicationGlobalBrowseViewExceptionClass ...
	 * @param aCarBonusApplicationPaymentListExceptionClass ...
	 * @param aCarBonusApplicationAdvertisingSubsidyGlobalBrowseViewExceptionClass ..
	 * @param aCarBonusApplicationAdvertisingSubsidyBrowseViewExceptionClass ...
	 * @param aCarBonusApplicationAdvertisingSubsidyBrowseExportExceptionClass ...
	 * @param aExternalCarBrowseViewExceptionClass ...
	 * @param aExternalCarBrowseExportExceptionClass ...
	 * @param aCarBonusApplicationOverviewViewingExceptionClass ...
	 * @param aExpectedCarBonusApplicationsUpdateException ...
	 */
	public BCcCarBonusApplicationExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aCarBonusApplicationReportGenerationExceptionClass,
			Class<?> aCarBonusApplicationGlobalBrowseViewExceptionClass,
			Class<?> aCarBonusApplicationPaymentListExceptionClass,
			Class<?> aCarBonusApplicationAdvertisingSubsidyGlobalBrowseViewExceptionClass,
			Class<?> aCarBonusApplicationAdvertisingSubsidyBrowseViewExceptionClass,
			Class<?> aCarBonusApplicationAdvertisingSubsidyBrowseExportExceptionClass,
			Class<?> aExternalCarBrowseViewExceptionClass,
			Class<?> aExternalCarBrowseExportExceptionClass,
			Class<?> aCarBonusApplicationOverviewViewingExceptionClass,
			Class<?> aExpectedCarBonusApplicationsUpdateException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);

		this.carBonusApplicationReportGenerationExceptionClass = aCarBonusApplicationReportGenerationExceptionClass;
		this.carBonusApplicationGlobalBrowseViewExceptionClass = aCarBonusApplicationGlobalBrowseViewExceptionClass;
		this.carBonusApplicationPaymentListExceptionClass = aCarBonusApplicationPaymentListExceptionClass;
		this.carBonusApplicationAdvertisingSubsidyGlobalBrowseViewExceptionClass = aCarBonusApplicationAdvertisingSubsidyGlobalBrowseViewExceptionClass;
		this.carBonusApplicationAdvertisingSubsidyBrowseViewExceptionClass = aCarBonusApplicationAdvertisingSubsidyBrowseViewExceptionClass;
		this.carBonusApplicationAdvertisingSubsidyBrowseExportExceptionClass = aCarBonusApplicationAdvertisingSubsidyBrowseExportExceptionClass;
		this.externalCarBrowseViewExceptionClass = aExternalCarBrowseViewExceptionClass;
		this.externalCarBrowseExportExceptionClass = aExternalCarBrowseExportExceptionClass;
		this.carBonusApplicationOverviewViewingExceptionClass = aCarBonusApplicationOverviewViewingExceptionClass;
		expectedCarBonusApplicationsUpdateException = aExpectedCarBonusApplicationsUpdateException;
	}

	/**
	 * Constructs {@link BCcCarBonusApplicationExpectedExceptions}
	 *
	 * @param aExceptionClass ...
	 */
	public BCcCarBonusApplicationExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		this.carBonusApplicationReportGenerationExceptionClass = aExceptionClass;
		this.carBonusApplicationGlobalBrowseViewExceptionClass = aExceptionClass;
		this.carBonusApplicationPaymentListExceptionClass = aExceptionClass;
		this.carBonusApplicationAdvertisingSubsidyGlobalBrowseViewExceptionClass = aExceptionClass;
		this.carBonusApplicationAdvertisingSubsidyBrowseViewExceptionClass = aExceptionClass;
		this.carBonusApplicationAdvertisingSubsidyBrowseExportExceptionClass = aExceptionClass;
		this.externalCarBrowseViewExceptionClass = aExceptionClass;
		this.externalCarBrowseExportExceptionClass = aExceptionClass;
		this.carBonusApplicationOverviewViewingExceptionClass = aExceptionClass;
		expectedCarBonusApplicationsUpdateException = aExceptionClass;
	}

	@Override
	public Class<?> getExpectedCarBonusApplicationReportGenerationException() {
		return this.carBonusApplicationReportGenerationExceptionClass;
	}

	@Override
	public Class<?> getExpectedCarBonusApplicationGlobalBrowseViewException() {
		return this.carBonusApplicationGlobalBrowseViewExceptionClass;
	}

	@Override
	public Class<?> getExpectedCarBonusApplicationPaymentListException() {
		return this.carBonusApplicationPaymentListExceptionClass;
	}

	@Override
	public Class<?> getExpectedCarBonusApplicationAdvertisingSubsidyGlobalBrowseViewException() {
		return this.carBonusApplicationAdvertisingSubsidyGlobalBrowseViewExceptionClass;
	}

	@Override
	public Class<?> getExpectedCarBonusApplicationAdvertisingSubsidyBrowseViewException() {
		return this.carBonusApplicationAdvertisingSubsidyBrowseViewExceptionClass;
	}

	@Override
	public Class<?> getExpectedCarBonusApplicationAdvertisingSubsidyBrowseExportException() {
		return this.carBonusApplicationAdvertisingSubsidyBrowseExportExceptionClass;
	}

	@Override
	public Class<?> getExpectedExternalCarBrowseViewException() {
		return this.externalCarBrowseViewExceptionClass;
	}

	@Override
	public Class<?> getExpectedExternalCarBrowseExportException() {
		return this.externalCarBrowseExportExceptionClass;
	}

	@Override
	public Class<?> getExpectedCarBonusApplicationOverviewViewingException() {
		return this.carBonusApplicationOverviewViewingExceptionClass;
	}

	@Override
	public Class<?> getExpectedCarBonusApplicationsUpdateException() {
		return expectedCarBonusApplicationsUpdateException;
	}
}
