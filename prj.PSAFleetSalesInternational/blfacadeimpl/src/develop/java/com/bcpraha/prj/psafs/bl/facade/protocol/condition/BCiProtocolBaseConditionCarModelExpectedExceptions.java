package com.bcpraha.prj.psafs.bl.facade.protocol.condition;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionCarModelExpectedExceptions}
 * </p>
 * <p>
 * Description: ProtocolBaseConditionCarModelExpectedExceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 04.04.2022 0:01
 */
public interface BCiProtocolBaseConditionCarModelExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return the expected protocol base condition car model data modification exception
	 */
	Class<?> getExpectedProtocolBaseConditionCarModelDataModificationException();

	/**
	 * @return the expected protocol base condition car model default discount modification exception
	 */
	Class<?> getExpectedProtocolBaseConditionCarModelDefaultDiscountModificationException();

	/**
	 * @return the expected protocol base condition car model default dealer rest margin modification exception
	 */
	Class<?> getExpectedProtocolBaseConditionCarModelDefaultDealerRestMarginModificationException();

	/**
	 * @return the expected protocol base condition car model default dealer rest margin amount modification exception
	 */
	Class<?> getExpectedProtocolBaseConditionCarModelDefaultDealerRestMarginAmountModificationException();

	/**
	 * @return the expected protocol base condition car model default version modification exception
	 */
	Class<?> getExpectedProtocolBaseConditionCarModelDefaultVersionModificationException();

	/**
	 * @return the expected protocol base condition car model addition exception
	 */
	Class<?> getExpectedProtocolBaseConditionCarModelAdditionException();

	/**
	 * @return the expected protocol base condition car model removal exception
	 */
	Class<?> getExpectedProtocolBaseConditionCarModelRemovalException();

}
