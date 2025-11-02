package com.bcpraha.prj.psafs.bl.facade.protocol.accounting;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiProtocolAccountingDefinitionExpectedExceptions}
 * </p>
 * <p>
 * Description: Protocol accounting definition expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 22.05.2023 10:17
 */
public interface BCiProtocolAccountingDefinitionExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected protocol accounting definition data import template exception
	 */
	Class<?> getExpectedProtocolAccountingDefinitionDataImportTemplateException();

	/**
	 * @return expected protocol accounting definition data importing exception
	 */
	Class<?> getExpectedProtocolAccountingDefinitionDataImportingException();

	/**
	 * @return expected protocol accounting definition data terminating exception
	 */
	Class<?> getExpectedProtocolAccountingDefinitionTerminatingException();
}
