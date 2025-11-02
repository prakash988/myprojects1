package com.bcpraha.prj.sdsc.bl.facade.system;

/**
 * <p>
 * Title: {@link BCcSystemExpectedExceptions}
 * </p>
 * <p>
 * Description: System expected exceptions.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 2/21/2019 9:42 AM
 */
public class BCcSystemExpectedExceptions implements BCiSystemExpectedExceptions {

	private final Class<?> expectedConfirmSystemMessageException;
	private final Class<?> expectedSalesmanContextSelectionException;
	private final Class<?> expectedGetAvailableSalesmanListException;
	private final Class<?> expectedGetAvailableRegionListException;
	private final Class<?> expectedGetAvailableDistrictListException;

	/**
	 * @param aExpectedException exception
	 */

	public BCcSystemExpectedExceptions(Class<?> aExpectedException) {
		expectedConfirmSystemMessageException = aExpectedException;
		expectedSalesmanContextSelectionException = aExpectedException;
		expectedGetAvailableSalesmanListException = aExpectedException;
		expectedGetAvailableRegionListException = aExpectedException;
		expectedGetAvailableDistrictListException = aExpectedException;
	}

	/**
	 * @param aExpectedConfirmSystemMessageException expected confirm system message exception message
	 * @param aExpectedSalesmanContextSelectionException expected salesman context selection exception
	 * @param aExpectedGetAvailableSalesmanListException expected get available salesman list exception
	 * @param aExpectedGetAvailableRegionListException expected get available region list exception
	 * @param aExpectedGetAvailableDistrictListException expected get available district list exception
	 */

	public BCcSystemExpectedExceptions(
			Class<?> aExpectedConfirmSystemMessageException,
			Class<?> aExpectedSalesmanContextSelectionException,
			Class<?> aExpectedGetAvailableSalesmanListException,
			Class<?> aExpectedGetAvailableRegionListException, Class<?> aExpectedGetAvailableDistrictListException) {
		expectedConfirmSystemMessageException = aExpectedConfirmSystemMessageException;
		expectedSalesmanContextSelectionException = aExpectedSalesmanContextSelectionException;
		expectedGetAvailableSalesmanListException = aExpectedGetAvailableSalesmanListException;
		expectedGetAvailableRegionListException = aExpectedGetAvailableRegionListException;
		expectedGetAvailableDistrictListException = aExpectedGetAvailableDistrictListException;
	}

	@Override
	public Class<?> getExpectedConfirmSystemMessageException() {
		return expectedConfirmSystemMessageException;
	}

	@Override
	public Class<?> getExpectedSalesmanContextSelectionDataException() {
		return expectedSalesmanContextSelectionException;
	}

	@Override
	public Class<?> getExpectedGetAvailableSalesmanListException() {
		return expectedGetAvailableSalesmanListException;
	}

	@Override
	public Class<?> getExpectedGetAvailableRegionListException() {
		return expectedGetAvailableRegionListException;
	}

	@Override
	public Class<?> getExpectedGetAvailableDistrictListException() {
		return expectedGetAvailableDistrictListException;
	}
}
