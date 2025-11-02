package com.bcpraha.prj.psafs.bl.facade.admin.centralaccount;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcCentralAccountExpectedExceptions}
 * </p>
 * <p>
 * Description: Central account expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 08.07.2024 13:08
 */
public class BCcCentralAccountExpectedExceptions extends BCcExpectedExceptions implements BCiCentralAccountExpectedExceptions {

	private final Class<?> expectedCentralAccountDetailForNewException;
	private final Class<?> expectedCentralAccountGetAvailableMarketListException;
	private final Class<?> expectedCentralAccountGetAvailableMandantListException;
	private final Class<?> expectedCentralAccountGetAvailableFilterMarketNameListException;
	private final Class<?> expectedCentralAccountGetAvailableFilterMandantListException;
	private final Class<?> expectedCentralAccountGetAvailableFilterProtocolSalesTypeListException;
	private final Class<?> expectedCentralAccountFindRrdiNumbersException;

	/**
	 * @param aExceptionClass exception
	 */
	public BCcCentralAccountExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedCentralAccountDetailForNewException = aExceptionClass;
		expectedCentralAccountGetAvailableMarketListException = aExceptionClass;
		expectedCentralAccountGetAvailableMandantListException = aExceptionClass;
		expectedCentralAccountGetAvailableFilterMarketNameListException = aExceptionClass;
		expectedCentralAccountGetAvailableFilterMandantListException = aExceptionClass;
		expectedCentralAccountGetAvailableFilterProtocolSalesTypeListException = aExceptionClass;
		expectedCentralAccountFindRrdiNumbersException = aExceptionClass;
	}

	/**
	 * @param aBrowseViewExceptionClass exception
	 * @param aBrowseExportExceptionClass exception
	 * @param aViewDetailExceptionClass exception
	 * @param aCreationExceptionClass exception
	 * @param aModificationExceptionClass exception
	 * @param aDeletionExceptionClass exception
	 * @param aExpectedCentralAccountDetailForNewException exception
	 * @param aExpectedCentralAccountGetAvailableMarketListException exception
	 * @param aExpectedCentralAccountGetAvailableMandantListException exception
	 * @param aExpectedCentralAccountGetAvailableFilterMarketNameListException exception
	 * @param aExpectedCentralAccountGetAvailableFilterMandantListException exception
	 * @param aExpectedCentralAccountGetAvailableFilterProtocolSalesTypeListException exception
	 * @param aExpectedCentralAccountFindRrdiNumbersException exception
	 */
	public BCcCentralAccountExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedCentralAccountDetailForNewException,
			Class<?> aExpectedCentralAccountGetAvailableMarketListException,
			Class<?> aExpectedCentralAccountGetAvailableMandantListException,
			Class<?> aExpectedCentralAccountGetAvailableFilterMarketNameListException,
			Class<?> aExpectedCentralAccountGetAvailableFilterMandantListException,
			Class<?> aExpectedCentralAccountGetAvailableFilterProtocolSalesTypeListException,
			Class<?> aExpectedCentralAccountFindRrdiNumbersException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedCentralAccountDetailForNewException = aExpectedCentralAccountDetailForNewException;
		expectedCentralAccountGetAvailableMarketListException = aExpectedCentralAccountGetAvailableMarketListException;
		expectedCentralAccountGetAvailableMandantListException = aExpectedCentralAccountGetAvailableMandantListException;
		expectedCentralAccountGetAvailableFilterMarketNameListException = aExpectedCentralAccountGetAvailableFilterMarketNameListException;
		expectedCentralAccountGetAvailableFilterMandantListException = aExpectedCentralAccountGetAvailableFilterMandantListException;
		expectedCentralAccountGetAvailableFilterProtocolSalesTypeListException = aExpectedCentralAccountGetAvailableFilterProtocolSalesTypeListException;
		expectedCentralAccountFindRrdiNumbersException = aExpectedCentralAccountFindRrdiNumbersException;
	}

	@Override
	public Class<?> getExpectedCentralAccountDetailForNewException() {
		return expectedCentralAccountDetailForNewException;
	}

	@Override
	public Class<?> getExpectedCentralAccountGetAvailableMarketListException() {
		return expectedCentralAccountGetAvailableMarketListException;
	}

	@Override
	public Class<?> getExpectedCentralAccountGetAvailableMandantListException() {
		return expectedCentralAccountGetAvailableMandantListException;
	}

	@Override
	public Class<?> getExpectedCentralAccountGetAvailableFilterMarketNameListException() {
		return expectedCentralAccountGetAvailableFilterMarketNameListException;
	}

	@Override
	public Class<?> getExpectedCentralAccountGetAvailableFilterMandantListException() {
		return expectedCentralAccountGetAvailableFilterMandantListException;
	}

	@Override
	public Class<?> getExpectedCentralAccountGetAvailableFilterProtocolSalesTypeListException() {
		return expectedCentralAccountGetAvailableFilterProtocolSalesTypeListException;
	}

	@Override
	public Class<?> getExpectedCentralAccountFindRrdiNumbersException() {
		return expectedCentralAccountFindRrdiNumbersException;
	}
}
