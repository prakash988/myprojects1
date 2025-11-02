package com.bcpraha.prj.psafs.bl.facade.protocol;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcProtocolExpectedExceptions}
 * </p>
 * <p>
 * Description: protocol expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/26/2020 9:21 AM
 */
public class BCcProtocolExpectedExceptions extends BCcExpectedExceptions implements BCiProtocolExpectedExceptions {

	private final Class<?> expectedProtocolPortletViewingException;
	private final Class<?> expectedProtocolBaseDataViewingException;
	private final Class<?> expectedProtocolBaseDataModificationException;
	private final Class<?> expectedProtocolStateModificationException;
	private final Class<?> expectedProtocolDealerAccessDataViewingException;
	private final Class<?> expectedProtocolDealerAccessDataModificationException;
	private final Class<?> expectedProtocolLeaserDataViewingException;
	private final Class<?> expectedProtocolLeaserDataModificationException;
	private final Class<?> expectedOverlappingFixConfigurationGettingException;
	private final Class<?> expectedOverlappingProtocolsFixingException;
	private final Class<?> expectedInvalidProtocolCarModelsFixingException;
	private final Class<?> expectedBulkScheduleExternalSystemProtocolDataExportingException;
	private final Class<?> expectedProtocolCarModelOverlappingReportGenerationException;
	private final Class<?> expectedExternalSystemProtocolDataExportSchedulingException;

	/**
	 * Constructs {@link BCcProtocolExpectedExceptions}
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcProtocolExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedProtocolPortletViewingException = aExceptionClass;
		expectedProtocolBaseDataViewingException = aExceptionClass;
		expectedProtocolBaseDataModificationException = aExceptionClass;
		expectedProtocolStateModificationException = aExceptionClass;
		expectedProtocolDealerAccessDataViewingException = aExceptionClass;
		expectedProtocolDealerAccessDataModificationException = aExceptionClass;
		expectedProtocolLeaserDataViewingException = aExceptionClass;
		expectedProtocolLeaserDataModificationException = aExceptionClass;
		expectedOverlappingFixConfigurationGettingException = aExceptionClass;
		expectedOverlappingProtocolsFixingException = aExceptionClass;
		expectedBulkScheduleExternalSystemProtocolDataExportingException = aExceptionClass;
		expectedProtocolCarModelOverlappingReportGenerationException = aExceptionClass;
		expectedInvalidProtocolCarModelsFixingException=aExceptionClass;
		expectedExternalSystemProtocolDataExportSchedulingException = aExceptionClass;
	}

	/**
	 * @param aBrowseViewExceptionClass exception class
	 * @param aBrowseExportExceptionClass exception class
	 * @param aViewDetailExceptionClass exception class
	 * @param aCreationExceptionClass exception class
	 * @param aModificationExceptionClass exception class
	 * @param aDeletionExceptionClass exception class
	 * @param aExpectedProtocolPortletViewingException exception class
	 * @param aExpectedProtocolBaseDataViewingException exception class
	 * @param aExpectedProtocolBaseDataModificationException exception class
	 * @param aExpectedProtocolStateModificationException exception class
	 * @param aExpectedProtocolDealerAccessDataViewingException exception class
	 * @param aExpectedProtocolDealerAccessDataModificationException exception class
	 * @param aExpectedProtocolLeaserDataViewingException exception class
	 * @param aExpectedProtocolLeaserDataModificationException exception class
	 * @param aExpectedOverlappingFixConfigurationGettingException exception class
	 * @param aExpectedOverlappingProtocolsFixingException exception class
	 * @param aExpectedInvalidProtocolCarModelsFixingException  exception class
	 * @param aExpectedBulkScheduleExternalSystemProtocolDataExportingException exception class
	 * @param aExpectedProtocolCarModelOverlappingReportGenerationException exception class
	 * @param aExpectedExternalSystemProtocolDataExportSchedulingException exception class
	 */
	public BCcProtocolExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedProtocolPortletViewingException,
			Class<?> aExpectedProtocolBaseDataViewingException,
			Class<?> aExpectedProtocolBaseDataModificationException,
			Class<?> aExpectedProtocolStateModificationException,
			Class<?> aExpectedProtocolDealerAccessDataViewingException,
			Class<?> aExpectedProtocolDealerAccessDataModificationException,
			Class<?> aExpectedProtocolLeaserDataViewingException,
			Class<?> aExpectedProtocolLeaserDataModificationException,
			Class<?> aExpectedOverlappingFixConfigurationGettingException,
			Class<?> aExpectedOverlappingProtocolsFixingException,
			Class<?> aExpectedInvalidProtocolCarModelsFixingException,
			Class<?> aExpectedBulkScheduleExternalSystemProtocolDataExportingException,
			Class<?> aExpectedProtocolCarModelOverlappingReportGenerationException,
			Class<?> aExpectedExternalSystemProtocolDataExportSchedulingException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedProtocolPortletViewingException = aExpectedProtocolPortletViewingException;
		expectedProtocolBaseDataViewingException = aExpectedProtocolBaseDataViewingException;
		expectedProtocolBaseDataModificationException = aExpectedProtocolBaseDataModificationException;
		expectedProtocolStateModificationException = aExpectedProtocolStateModificationException;
		expectedProtocolDealerAccessDataViewingException = aExpectedProtocolDealerAccessDataViewingException;
		expectedProtocolDealerAccessDataModificationException = aExpectedProtocolDealerAccessDataModificationException;
		expectedProtocolLeaserDataViewingException = aExpectedProtocolLeaserDataViewingException;
		expectedProtocolLeaserDataModificationException = aExpectedProtocolLeaserDataModificationException;
		expectedOverlappingFixConfigurationGettingException = aExpectedOverlappingFixConfigurationGettingException;
		expectedOverlappingProtocolsFixingException = aExpectedOverlappingProtocolsFixingException;
		expectedInvalidProtocolCarModelsFixingException = aExpectedInvalidProtocolCarModelsFixingException;
		expectedBulkScheduleExternalSystemProtocolDataExportingException = aExpectedBulkScheduleExternalSystemProtocolDataExportingException;
		expectedProtocolCarModelOverlappingReportGenerationException = aExpectedProtocolCarModelOverlappingReportGenerationException;
		expectedExternalSystemProtocolDataExportSchedulingException = aExpectedExternalSystemProtocolDataExportSchedulingException;
	}

	@Override
	public Class<?> getExpectedProtocolPortletViewingException() {
		return expectedProtocolPortletViewingException;
	}

	@Override
	public Class<?> getExpectedProtocolBaseDataViewingException() {
		return expectedProtocolBaseDataViewingException;
	}

	@Override
	public Class<?> getExpectedProtocolBaseDataModificationException() {
		return expectedProtocolBaseDataModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolStateModificationException() {
		return expectedProtocolStateModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolDealerAccessDataViewingException() {
		return expectedProtocolDealerAccessDataViewingException;
	}

	@Override
	public Class<?> getExpectedProtocolDealerAccessDataModificationException() {
		return expectedProtocolDealerAccessDataModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolLeaserDataViewingException() {
		return expectedProtocolLeaserDataViewingException;
	}

	@Override
	public Class<?> getExpectedProtocolLeaserDataModificationException() {
		return expectedProtocolLeaserDataModificationException;
	}

	@Override
	public Class<?> getExpectedOverlappingFixConfigurationGettingException() {
		return expectedOverlappingFixConfigurationGettingException;
	}

	@Override
	public Class<?> getExpectedOverlappingProtocolsFixingException() {
		return expectedOverlappingProtocolsFixingException;
	}

	@Override
	public Class<?> getExpectedInvalidProtocolCarModelsFixingException() {
		return expectedInvalidProtocolCarModelsFixingException;
	}

	@Override
	public Class<?> getExpectedBulkScheduleExternalSystemProtocolDataExportingException() {
		return expectedBulkScheduleExternalSystemProtocolDataExportingException;
	}

	@Override
	public Class<?> getExpectedProtocolCarModelOverlappingReportGenerationException() {
		return expectedProtocolCarModelOverlappingReportGenerationException;
	}

	@Override
	public Class<?> getExpectedExternalSystemProtocolDataExportSchedulingException() {
		return expectedExternalSystemProtocolDataExportSchedulingException;
	}
}
