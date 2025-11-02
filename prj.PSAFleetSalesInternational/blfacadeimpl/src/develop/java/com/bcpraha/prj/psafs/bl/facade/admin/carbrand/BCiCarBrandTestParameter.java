package com.bcpraha.prj.psafs.bl.facade.admin.carbrand;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiCarBrandTestParameter}
 * </p>
 * <p>
 * Description: Car brand test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 28/02/2021 18:37
 */
public interface BCiCarBrandTestParameter extends BCiExpectedExceptionsProvider<BCiCarBrandExpectedExceptions> {
	/**
	 * @return Car brand id
	 */
	BCcDataId getCarBrandId();

	/**
	 * @return Car brand name
	 */
	String getCarBrandName();

	/**
	 * @return Car brand name
	 */
	String getCarBrandNewName();

	/**
	 * @return Car brand code
	 */
	String getCarBrandCode();

	/**
	 * @return Car brand code
	 */
	String getCarBrandNewCode();

	/**
	 * @return Expected number of found available car brands
	 */
	int getExpectedAvailableCarBrandCount();
}
