package com.bcpraha.prj.psafs.bl.facade.admin.carbrand;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiExternalCarBrandTestParameter}
 * </p>
 * <p>
 * Description:  External Car brand test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 26-10-2023 07:50
 */
public interface BCiExternalCarBrandTestParameter {

	/**
	 * @return Car brand id
	 */
	BCcDataId getCarBrandId();

	/**
	 * @return Market Id
	 */
	BCcDataId getMarketId();

	/**
	 * @return External Car brand code
	 */
	String getExternalCarPoolCarBrandCode();

	/**
	 * @return expected exceptions
	 */
	BCiExternalCarBrandExpectedExceptions getExpectedExceptions();
}
