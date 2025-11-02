package com.bcpraha.prj.psafs.bl.facade.admin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiCarModelVersionTestParameter}
 * </p>
 * <p>
 * Description: Car model version test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.04.2022 9:30
 */
public interface BCiCarModelVersionTestParameter extends BCiExpectedExceptionsProvider<BCiExpectedExceptions> {

	/**
	 * @return car model ID
	 */
	BCcDataId getCarModelId();

	/**
	 * @return car model version id
	 */
	BCcDataId getCarModelVersionId();

	/**
	 * @return expected car model count
	 */
	Integer getExpectedCarModelVersionCount();

}
