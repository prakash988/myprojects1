package com.bcpraha.prj.psafs.bl.facade.protocol.condition;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionExpectedExceptions}
 * </p>
 * <p>
 * Description: protocol base condition expected exceptions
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
public interface BCiProtocolBaseConditionExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected protocol base condition "for new" exception
	 */
	Class<?> getExpectedProtocolBaseConditionForNewException();

	/**
	 * @return expected protocol base condition data upload exception
	 */
	Class<?> getExpectedProtocolBaseConditionDataUploadException();

	/**
	 * @return expected protocol base condition template generation exception
	 */
	Class<?> getExpectedProtocolBaseConditionTemplateGenerationException();

	/**
	 * @return expected protocol base condition data export exception
	 */
	Class<?> getExpectedProtocolBaseConditionDataExportException();

	/**
	 * @return expected protocol base condition base data viewing exception
	 */
	Class<?> getExpectedProtocolBaseConditionBaseDataViewingException();

	/**
	 * @return expected available promo code list exception
	 */
	Class<?> getExpectedAvailablePromoCodeListException();

	/**
	 * @return expected available protocol type list exception
	 */
	Class<?> getExpectedAvailableProtocolTypeListException();

	/**
	 * @return expected available car model set list exception
	 */
	Class<?> getExpectedAvailableCarModelSetListException();

	/**
	 * @return expected protocol base condition attributes validation exception
	 */
	Class<?> getExpectedProtocolBaseConditionAttributesValidationException();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedProtocolBaseConditionStateModificationException();
}
