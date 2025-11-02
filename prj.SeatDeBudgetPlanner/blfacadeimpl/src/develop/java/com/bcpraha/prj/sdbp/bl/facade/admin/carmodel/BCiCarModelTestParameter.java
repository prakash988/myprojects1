package com.bcpraha.prj.sdbp.bl.facade.admin.carmodel;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;

/**
 * <p>
 * Title: {@link BCiCarModelTestParameter}
 * </p>
 * <p>
 * Description: Car model test prameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 7/19/2023 3:52 PM
 */
public interface BCiCarModelTestParameter extends BCiExpectedExceptionsProvider<BCiExpectedExceptions> {

	/**
	 * Gets expected car model count
	 *
	 * @return expected car model count
	 */
	Integer getExpectedCarModelCount();

	/**
	 * Gets car model ID
	 *
	 * @return car model ID
	 */
	BCcDataId getCarModelId();

	/**
	 * Gets car brand
	 *
	 * @return car brand
	 */
	BCnCarBrand getCarBrand();

}
