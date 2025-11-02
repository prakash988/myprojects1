package com.bcpraha.prj.psafs.bl.facade.protocol;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiProtocolExpectedExceptions}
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
 * @date 8/26/2020 9:09 AM
 */
public interface BCiProtocolExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected protocol request view portlet exception
	 */
	Class<?> getExpectedProtocolPortletViewingException();

	/**
	 * @return expected protocol base data viewing exception
	 */
	Class<?> getExpectedProtocolBaseDataViewingException();

	/**
	 * @return expected protocol base data modification exception
	 */
	Class<?> getExpectedProtocolBaseDataModificationException();

	/**
	 * @return expected protocol state modification exception
	 */
	Class<?> getExpectedProtocolStateModificationException();

	/**
	 * @return expected protocol dealer access data viewing exception
	 */
	Class<?> getExpectedProtocolDealerAccessDataViewingException();

	/**
	 * @return expected protocol dealer access data modification exception
	 */
	Class<?> getExpectedProtocolDealerAccessDataModificationException();

	/**
	 * @return expected protocol leaser data viewing exception
	 */
	Class<?> getExpectedProtocolLeaserDataViewingException();

	/**
	 * @return expected protocol leaser data modification exception
	 */
	Class<?> getExpectedProtocolLeaserDataModificationException();

	/**
	 * @return expected overlapping fix configuration getting exception
	 */
	Class<?> getExpectedOverlappingFixConfigurationGettingException();

	/**
	 * @return expected overlapping protocols fixing exception
	 */
	Class<?> getExpectedOverlappingProtocolsFixingException();

	/**
	 * @return expected overlapping protocols fixing exception
	 */
	Class<?> getExpectedInvalidProtocolCarModelsFixingException();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedProtocolCarModelOverlappingReportGenerationException();

	/**
	 * @return expected bulk schedule external system protocol data exporting exception
	 */
	Class<?> getExpectedBulkScheduleExternalSystemProtocolDataExportingException();

	/**
	 * @return expected external system protocol data export scheduling exception
	 */
	Class<?> getExpectedExternalSystemProtocolDataExportSchedulingException();
}
