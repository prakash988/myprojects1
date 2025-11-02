package com.bcpraha.prj.psafs.bl.facade.system;

/**
 * <p>
 * Title: {@link BCcSystemExpectedExceptions}
 * </p>
 * <p>
 * Description: System expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @version $Rev$
 * @date 25.5.2018 15:52
 */
public class BCcSystemExpectedExceptions implements BCiSystemExpectedExceptions {

	private final Class<?> expectedGiveConsentToPersonalDataException;
	private final Class<?> expectedWithdrawConsentToPersonalDataException;
	private final Class<?> expectedExternalBankProductBrowseViewException;
	private final Class<?> expectedExternalBankProductBrowseExportException;
	private final Class<?> expectedCleanDatabaseException;

	/**
	 * Constructs {@link BCcSystemExpectedExceptions}
	 *
	 * @param aExpectedGiveConsentToPersonalDataException expected exception
	 * @param aExpectedWithdrawConsentToPersonalDataException expected exception
	 * @param aExpectedExternalBankProductBrowseViewException expected exception
	 * @param aExpectedExternalBankProductBrowseExportException expected exception
	 * @param aExpectedCleanDatabaseException expected exception
	 */
	public BCcSystemExpectedExceptions(
			Class<?> aExpectedGiveConsentToPersonalDataException,
			Class<?> aExpectedWithdrawConsentToPersonalDataException,
			Class<?> aExpectedExternalBankProductBrowseViewException,
			Class<?> aExpectedExternalBankProductBrowseExportException,
			Class<?> aExpectedCleanDatabaseException) {
		expectedGiveConsentToPersonalDataException = aExpectedGiveConsentToPersonalDataException;
		expectedWithdrawConsentToPersonalDataException = aExpectedWithdrawConsentToPersonalDataException;
		expectedExternalBankProductBrowseViewException = aExpectedExternalBankProductBrowseViewException;
		expectedExternalBankProductBrowseExportException = aExpectedExternalBankProductBrowseExportException;
		expectedCleanDatabaseException = aExpectedCleanDatabaseException;
	}

	@Override
	public Class<?> getExpectedGiveConsentToPersonalDataException() {
		return expectedGiveConsentToPersonalDataException;
	}

	@Override
	public Class<?> getExpectedWithdrawConsentToPersonalDataException() {
		return expectedWithdrawConsentToPersonalDataException;
	}

	@Override
	public Class<?> getExpectedExternalBankProductBrowseViewException() {
		return expectedExternalBankProductBrowseViewException;
	}

	@Override
	public Class<?> getExpectedExternalBankProductBrowseExportException() {
		return expectedExternalBankProductBrowseExportException;
	}

	@Override
	public Class<?> getExpectedCleanDatabaseException() {
		return expectedCleanDatabaseException;
	}
}
