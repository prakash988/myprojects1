package com.bcpraha.prj.sdsc.bl.facade.prize;

/**
 * <p>
 * Title: {@link BCcPrizeExpectedExceptions}
 * </p>
 * <p>
 * Description: Expected exceptions for Prize facade test case.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 5/3/2019 1:01 PM
 */
public class BCcPrizeExpectedExceptions implements BCiPrizeExpectedExceptions {

	private final Class<?> expectedSalesmanPrizeConfigurationModificationException;
	private final Class<?> expectedAcceptedPrizeListViewException;
	private final Class<?> expectedAcceptedPrizeListExportException;
	private final Class<?> expectedProfitTaxationReportException;
	private final Class<?> expectedAvailableProfitTaxationYearListException;
	private final Class<?> expectedNewPrizeListViewException;
	private final Class<?> expectedNewPrizeListExportException;
	private final Class<?> expectedRefusedPrizeListViewException;
	private final Class<?> expectedRefusedPrizeListExportException;
	private final Class<?> expectedPrizeListViewException;
	private final Class<?> expectedPrizeListExportException;
	private final Class<?> expectedAvailablePrizeDocumentListException;
	private final Class<?> expectedPrizeViewConfigurationModificationException;
	private final Class<?> expectedPrizeAcceptanceDataException;
	private final Class<?> expectedDecidingPrizeAcceptanceException;
	private final Class<?> expectedPrizeModificationException;
	private final Class<?> expectedModifyPrizeException;
	private final Class<?> expectedPrizeImportingException;
	private final Class<?> expectedPrizeAcceptanceException;

	/**
	 * Constructs {@link BCcPrizeExpectedExceptions}
	 *
	 * @param aExpectedSalesmanPrizeConfigurationModificationException expected salesman prize overview configuration modification exception
	 * @param aExpectedAcceptedPrizeListViewException expected prize accepted prize list view exception
	 * @param aExpectedAcceptedPrizeListExportException expected prize accepted list browse export exception
	 * @param aExpectedProfitTaxationReportException expected profit taxation report exception
	 * @param aExpectedAvailableProfitTaxationYearListException expected available profit taxation year list exception
	 * @param aExpectedNewPrizeListViewException expected new prize list view exception
	 * @param aExpectedNewPrizeListExportException expected new prize list export exception
	 * @param aExpectedRefusedPrizeBrowseViewException expected refused prize list view exception
	 * @param aExpectedRefusedPrizeListExportException expected refused prize list export exception
	 * @param aExpectedPrizeListViewException expected prize list view exception
	 * @param aExpectedPrizeListExportException expected prize list export exception
	 * @param aExpectedAvailablePrizeDocumentListException expected available prize document list exception
	 * @param aExpectedPrizeViewConfigurationModificationException expected prize view configuration modification exception
	 * @param aExpectedPrizeAcceptanceDataException expected prize acceptance data exception
	 * @param aExpectedDecidingPrizeAcceptanceException expected deciding prize acceptance exception
	 * @param aExpectedPrizeModificationException expected prize modification exception
	 * @param aExpectedModifyPrizeException expected modify prize exception
	 * @param aExpectedPrizeImportingException expected prize importing exception
	 * @param  aExpectedPrizeAcceptanceException expected prize acceptance exception
	 */
	public BCcPrizeExpectedExceptions(
			Class<?> aExpectedSalesmanPrizeConfigurationModificationException,
			Class<?> aExpectedAcceptedPrizeListViewException,
			Class<?> aExpectedAcceptedPrizeListExportException,
			Class<?> aExpectedProfitTaxationReportException,
			Class<?> aExpectedAvailableProfitTaxationYearListException,
			Class<?> aExpectedNewPrizeListViewException,
			Class<?> aExpectedNewPrizeListExportException,
			Class<?> aExpectedRefusedPrizeBrowseViewException,
			Class<?> aExpectedRefusedPrizeListExportException,
			Class<?> aExpectedPrizeListViewException,
			Class<?> aExpectedPrizeListExportException,
			Class<?> aExpectedAvailablePrizeDocumentListException,
			Class<?> aExpectedPrizeViewConfigurationModificationException,
			Class<?> aExpectedPrizeAcceptanceDataException,
			Class<?> aExpectedDecidingPrizeAcceptanceException,
			Class<?> aExpectedPrizeModificationException,
			Class<?> aExpectedModifyPrizeException,
			Class<?> aExpectedPrizeImportingException,
			Class<?> aExpectedPrizeAcceptanceException) {
		expectedSalesmanPrizeConfigurationModificationException = aExpectedSalesmanPrizeConfigurationModificationException;
		expectedAcceptedPrizeListViewException = aExpectedAcceptedPrizeListViewException;
		expectedAcceptedPrizeListExportException = aExpectedAcceptedPrizeListExportException;
		expectedProfitTaxationReportException = aExpectedProfitTaxationReportException;
		expectedAvailableProfitTaxationYearListException = aExpectedAvailableProfitTaxationYearListException;
		expectedNewPrizeListViewException = aExpectedNewPrizeListViewException;
		expectedNewPrizeListExportException = aExpectedNewPrizeListExportException;
		expectedRefusedPrizeListViewException = aExpectedRefusedPrizeBrowseViewException;
		expectedRefusedPrizeListExportException = aExpectedRefusedPrizeListExportException;
		expectedPrizeListViewException = aExpectedPrizeListViewException;
		expectedPrizeListExportException = aExpectedPrizeListExportException;
		expectedAvailablePrizeDocumentListException = aExpectedAvailablePrizeDocumentListException;
		expectedPrizeViewConfigurationModificationException = aExpectedPrizeViewConfigurationModificationException;
		expectedPrizeAcceptanceDataException = aExpectedPrizeAcceptanceDataException;
		expectedDecidingPrizeAcceptanceException = aExpectedDecidingPrizeAcceptanceException;
		expectedPrizeModificationException = aExpectedPrizeModificationException;
		expectedModifyPrizeException = aExpectedModifyPrizeException;
		expectedPrizeImportingException = aExpectedPrizeImportingException;
		expectedPrizeAcceptanceException = aExpectedPrizeAcceptanceException;
	}

	/**
	 * Constructs {@link BCcPrizeExpectedExceptions}
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcPrizeExpectedExceptions(Class<?> aExceptionClass) {
		expectedSalesmanPrizeConfigurationModificationException = aExceptionClass;
		expectedAcceptedPrizeListViewException = aExceptionClass;
		expectedAcceptedPrizeListExportException = aExceptionClass;
		expectedProfitTaxationReportException = aExceptionClass;
		expectedAvailableProfitTaxationYearListException = aExceptionClass;
		expectedNewPrizeListViewException = aExceptionClass;
		expectedNewPrizeListExportException = aExceptionClass;
		expectedRefusedPrizeListViewException = aExceptionClass;
		expectedRefusedPrizeListExportException = aExceptionClass;
		expectedPrizeListViewException = aExceptionClass;
		expectedPrizeListExportException = aExceptionClass;
		expectedAvailablePrizeDocumentListException = aExceptionClass;
		expectedPrizeViewConfigurationModificationException = aExceptionClass;
		expectedPrizeAcceptanceDataException = aExceptionClass;
		expectedDecidingPrizeAcceptanceException = aExceptionClass;
		expectedPrizeModificationException = aExceptionClass;
		expectedModifyPrizeException = aExceptionClass;
		expectedPrizeImportingException = aExceptionClass;
		expectedPrizeAcceptanceException = aExceptionClass;
	}

	@Override
	public Class<?> getExpectedSalesmanPrizeViewConfigurationModificationException() {
		return expectedSalesmanPrizeConfigurationModificationException;
	}

	@Override
	public Class<?> getExpectedAcceptedPrizeListViewException() {
		return expectedAcceptedPrizeListViewException;
	}

	@Override
	public Class<?> getExpectedAcceptedPrizeListExportException() {
		return expectedAcceptedPrizeListExportException;
	}

	@Override
	public Class<?> getExpectedProfitTaxationReportException() {
		return expectedProfitTaxationReportException;
	}

	@Override
	public Class<?> getExpectedAvailableProfitTaxationYearListException() {
		return expectedAvailableProfitTaxationYearListException;
	}

	@Override
	public Class<?> getExpectedNewPrizeListViewException() {
		return expectedNewPrizeListViewException;
	}

	@Override
	public Class<?> getExpectedNewPrizeListExportException() {
		return expectedNewPrizeListExportException;
	}

	@Override
	public Class<?> getExpectedRefusedPrizeListViewException() {
		return expectedRefusedPrizeListViewException;
	}

	@Override
	public Class<?> getExpectedRefusedPrizeListExportException() {
		return expectedRefusedPrizeListExportException;
	}

	@Override
	public Class<?> getExpectedPrizeListViewException() {
		return expectedPrizeListViewException;
	}

	@Override
	public Class<?> getExpectedPrizeListExportException() {
		return expectedPrizeListExportException;
	}

	@Override
	public Class<?> getExpectedAvailablePrizeDocumentListException() {
		return expectedAvailablePrizeDocumentListException;
	}

	@Override
	public Class<?> getExpectedPrizeViewConfigurationModificationException() {
		return expectedPrizeViewConfigurationModificationException;
	}

	@Override
	public Class<?> getExpectedPrizeAcceptanceDataException() {
		return expectedPrizeAcceptanceDataException;
	}

	@Override
	public Class<?> getDecidingPrizeAcceptanceException() {
		return expectedDecidingPrizeAcceptanceException;
	}

	@Override
	public Class<?> getExpectedPrizeModificationDataException() {
		return expectedPrizeModificationException;
	}

	@Override
	public Class<?> getExpectedModifyPrizeException() {
		return expectedModifyPrizeException;
	}

	@Override
	public Class<?> getExpectedPrizeImportationException() {
		return expectedPrizeImportingException;
	}

	@Override
	public Class<?> getExpectedPrizeAcceptanceException() {
		return expectedPrizeAcceptanceException;
	}
}
