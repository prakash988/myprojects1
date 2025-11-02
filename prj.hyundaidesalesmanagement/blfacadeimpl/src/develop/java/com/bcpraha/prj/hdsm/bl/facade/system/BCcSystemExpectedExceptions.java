package com.bcpraha.prj.hdsm.bl.facade.system;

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

	/**
	 * Constructs {@link BCcSystemExpectedExceptions}
	 *
	 * @param aExpectedGiveConsentToPersonalDataException expected exception
	 * @param aExpectedWithdrawConsentToPersonalDataException expected exception
	 */
	public BCcSystemExpectedExceptions(
			Class<?> aExpectedGiveConsentToPersonalDataException,
			Class<?> aExpectedWithdrawConsentToPersonalDataException) {
		expectedGiveConsentToPersonalDataException = aExpectedGiveConsentToPersonalDataException;
		expectedWithdrawConsentToPersonalDataException = aExpectedWithdrawConsentToPersonalDataException;
	}

	@Override
	public Class<?> getExpectedGiveConsentToPersonalDataException() {
		return expectedGiveConsentToPersonalDataException;
	}

	@Override
	public Class<?> getExpectedWithdrawConsentToPersonalDataException() {
		return expectedWithdrawConsentToPersonalDataException;
	}
}
