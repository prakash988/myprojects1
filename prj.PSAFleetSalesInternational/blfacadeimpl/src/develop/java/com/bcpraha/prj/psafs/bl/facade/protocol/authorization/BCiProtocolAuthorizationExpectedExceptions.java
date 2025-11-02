package com.bcpraha.prj.psafs.bl.facade.protocol.authorization;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationExpectedExceptions}
 * </p>
 * <p>
 * Description: Protocol authorization expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/11/2021 10:06 AM
 */
public interface BCiProtocolAuthorizationExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected protocol authorization data viewing exception
	 */
	Class<?> getExpectedProtocolAuthorizationDefaultDataViewingException();

	/**
	 * @return expected protocol authorization data viewing exception
	 */
	Class<?> getExpectedProtocolAuthorizationDataViewingException();

	/**
	 * @return expected protocol authorization data export exception
	 */
	Class<?> getExpectedProtocolAuthorizationDataExportException();

	/**
	 * @return expected protocol authorization data import exception
	 */
	Class<?> getExpectedProtocolAuthorizationDataImportException();

	/**
	 * @return expected protocol authorization car model list viewing exception
	 */
	Class<?> getExpectedProtocolAuthorizationCarModelListViewingException();

	/**
	 * @return expected protocol authorization car model list export exception
	 */
	Class<?> getExpectedProtocolAuthorizationCarModelListExportException();

	/**
	 * @return expected protocol authorization restriction viewing exception
	 */
	Class<?> getExpectedProtocolAuthorizationRestrictionViewingException();

	/**
	 * @return expected protocol authorization restriction modification exception
	 */
	Class<?> getExpectedProtocolAuthorizationRestrictionModificationException();

	/**
	 * @return expected protocol authorization restriction history list viewing exception
	 */
	Class<?> getExpectedProtocolAuthorizationRestrictionHistoryListViewingException();

	/**
	 * @return expected protocol authorization restriction history list export exception
	 */
	Class<?> getExpectedProtocolAuthorizationRestrictionHistoryListExportException();

	/**
	 * @return expected protocol authorization inconsistency list viewing exception
	 */
	Class<?> getExpectedProtocolAuthorizationInconsistencyListViewingException();

	/**
	 * @return expected protocol authorization inconsistency list export exception
	 */
	Class<?> getExpectedProtocolAuthorizationInconsistencyListExportException();

	/**
	 * @return expected protocol authorization restriction find exception
	 */
	Class<?> getExpectedProtocolAuthorizationRestrictionFindException();
}
