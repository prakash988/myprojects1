package com.bcpraha.prj.psafs.bl.facade.admin.system;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiMarketMandantSystemConfigurationExpectedExceptions}
 * </p>
 * <p>
 * Description: market mandant system configuration expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 02.11.2022 11:14
 */
public interface BCiMarketMandantSystemConfigurationExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected exception for validate market mandant system configuration attributes
	 */
	Class<?> getExpectedValidateMarketMandantSystemConfigurationAttributesException();
}
