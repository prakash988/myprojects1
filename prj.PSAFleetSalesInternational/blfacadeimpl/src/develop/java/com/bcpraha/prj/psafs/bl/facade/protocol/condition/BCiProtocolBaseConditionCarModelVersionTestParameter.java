package com.bcpraha.prj.psafs.bl.facade.protocol.condition;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionCarModelVersionTestParameter}
 * </p>
 * <p>
 * Description: Protocol base condition car model version test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 22.04.2022 12:30
 */
public interface BCiProtocolBaseConditionCarModelVersionTestParameter extends BCiExpectedExceptionsProvider<BCiExpectedExceptions> {

	/**
	 * @return protocol base condition car model ID
	 */
	BCcDataId getProtocolBaseConditionCarModelId();

	/**
	 * @return car model version id
	 */
	BCcDataId getCarModelVersionId();

	/**
	 * @return expected car model count
	 */
	Integer getExpectedCarModelVersionCount();

}
