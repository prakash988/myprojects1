package com.bcpraha.prj.sdsc.bl.facade.prize;

/**
 * <p>
 * Title: {@link BCiPrizeExpectedExceptions}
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
 * @date 5/3/2019 12:44 PM
 */
public interface BCiPrizeExpectedExceptions {

	/**
	 * @return expected exception for the prize salesman prize overview view configuration modification
	 */
	Class<?> getExpectedSalesmanPrizeViewConfigurationModificationException();

	/**
	 * @return expected exception for the accepted prize list view
	 */
	Class<?> getExpectedAcceptedPrizeListViewException();

	/**
	 * @return expected exception for accepted prize list export
	 */
	Class<?> getExpectedAcceptedPrizeListExportException();

	/**
	 * @return expected exception for profit taxation report
	 */
	Class<?> getExpectedProfitTaxationReportException();

	/**
	 * @return expected exception for available profit taxation year list
	 */
	Class<?> getExpectedAvailableProfitTaxationYearListException();

	/**
	 * @return expected exception for new prize list view
	 */
	Class<?> getExpectedNewPrizeListViewException();

	/**
	 * @return expected exception for new prize list export
	 */
	Class<?> getExpectedNewPrizeListExportException();

	/**
	 * @return expected exception for refused prize list view
	 */
	Class<?> getExpectedRefusedPrizeListViewException();

	/**
	 * @return expected exception for refused prize list export
	 */
	Class<?> getExpectedRefusedPrizeListExportException();

	/**
	 * @return expected exception for prize list view
	 */
	Class<?> getExpectedPrizeListViewException();

	/**
	 * @return expected exception for prize list export
	 */
	Class<?> getExpectedPrizeListExportException();

	/**
	 * @return expected exception for available prize document list
	 */
	Class<?> getExpectedAvailablePrizeDocumentListException();

	/**
	 * @return expected prize view configuration modification exception
	 */
	Class<?> getExpectedPrizeViewConfigurationModificationException();

	/**
	 * @return expected prize acceptance data exception
	 */
	Class<?> getExpectedPrizeAcceptanceDataException();

	/**
	 * @return expected deciding prize acceptance exception
	 */
	Class<?> getDecidingPrizeAcceptanceException();

	/**
	 * @return expected prize modification data exception
	 */
	Class<?> getExpectedPrizeModificationDataException();

	/**
	 * @return expected modify prize exception
	 */
	Class<?> getExpectedModifyPrizeException();

	/**
	 * @return expected prize importation exception
	 */
	Class<?> getExpectedPrizeImportationException();

	/**
	 * @return expected prize acceptance exception
	 */
	Class<?> getExpectedPrizeAcceptanceException();
}
