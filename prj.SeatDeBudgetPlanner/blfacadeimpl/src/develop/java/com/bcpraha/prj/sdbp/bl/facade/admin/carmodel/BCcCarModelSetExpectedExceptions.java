package com.bcpraha.prj.sdbp.bl.facade.admin.carmodel;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcCarModelSetExpectedExceptions}
 * </p>
 * <p>
 * Description: CarModelSet expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 7/25/2023 1:37 PM
 */
public class BCcCarModelSetExpectedExceptions extends BCcExpectedExceptions implements BCiCarModelSetExpectedExceptions {

	private final Class<?> availableCarModelSetMemberItemListExceptionClass;
	private final Class<?> availablePlanningInstrumentTypeListExceptionClass;
	private final Class<?> availableYearListExceptionClass;

	/**
	 * Constructs {@link BCcCarModelSetExpectedExceptions}
	 *
	 * @param aExceptionClass expected exception class for all tests
	 */
	public BCcCarModelSetExpectedExceptions(
			Class<?> aExceptionClass) {
		super(aExceptionClass);
		availableCarModelSetMemberItemListExceptionClass =
				availablePlanningInstrumentTypeListExceptionClass =
						availableYearListExceptionClass =
								aExceptionClass;
	}

	/**
	 * Constructs {@link BCcCarModelSetExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass creation expected exception
	 * @param aModificationExceptionClass modification expected exception
	 * @param aDeletionExceptionClass deletion expected exception
	 * @param aAvailableCarModelSetMemberItemListExceptionClass available car model set member item list expected exception
	 * @param aAvailablePlanningInstrumentTypeListExceptionClass available planning instrument type list expected exception
	 * @param aAvailableYearListExceptionClass available year list expected exception
	 */
	public BCcCarModelSetExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aAvailableCarModelSetMemberItemListExceptionClass,
			Class<?> aAvailablePlanningInstrumentTypeListExceptionClass,
			Class<?> aAvailableYearListExceptionClass) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		availableCarModelSetMemberItemListExceptionClass = aAvailableCarModelSetMemberItemListExceptionClass;
		availablePlanningInstrumentTypeListExceptionClass = aAvailablePlanningInstrumentTypeListExceptionClass;
		availableYearListExceptionClass = aAvailableYearListExceptionClass;
	}

	@Override
	public Class<?> getExpectedAvailableCarModelSetMemberItemListException() {
		return availableCarModelSetMemberItemListExceptionClass;
	}

	@Override
	public Class<?> getExpectedAvailablePlanningInstrumentTypeListException() {
		return availablePlanningInstrumentTypeListExceptionClass;
	}

	@Override
	public Class<?> getExpectedAvailableYearListException() {
		return availableYearListExceptionClass;
	}
}
