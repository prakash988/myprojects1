package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiProtocolMassModificationCarModelExpectedExceptions}
 * </p>
 * <p>
 * Description: Protocol mass modification car model expected exceptions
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
public interface BCiProtocolMassModificationCarModelExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return the expected protocol mass modification car model data modification exception
	 */
	Class<?> getExpectedProtocolMassModificationCarModelDataModificationException();

	/**
	 * @return the expected protocol mass modification car model update rule modification exception
	 */
	Class<?> getExpectedProtocolMassModificationCarModelUpdateRuleModificationException();

	/**
	 * @return the expected protocol mass modification car model discount basis type modification exception
	 */
	Class<?> getExpectedProtocolMassModificationCarModelDiscountBasisTypeModificationException();

	/**
	 * @return the expected protocol mass modification car model discount modification exception
	 */
	Class<?> getExpectedProtocolMassModificationCarModelDiscountModificationException();

}
