package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiProtocolMassCreationExpectedExceptions}
 * </p>
 * <p>
 * Description: Protocol mass creation expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.06.2023 12:35
 */
public interface BCiProtocolMassCreationExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected protocol mass creation data import template exception
	 */
	Class<?> getExpectedProtocolMassCreationDataImportTemplateException();

	/**
	 * @return expected protocol mass creation data importing exception
	 */
	Class<?> getExpectedProtocolMassCreationDataImportingException();

	/**
	 * @return expected protocol mass creation for customer creation exception
	 */
	Class<?> getExpectedProtocolMassCreationForCustomerCreationException();

	/**
	 * @return expected protocol mass creation for customer definition data viewing exception
	 */
	Class<?> getExpectedProtocolMassCreationForCustomerDefinitionDataViewingException();

	/**
	 * @return expected protocol mass creation for customer definition modification exception
	 */
	Class<?> getExpectedProtocolMassCreationForCustomerDefinitionModificationException();

}
