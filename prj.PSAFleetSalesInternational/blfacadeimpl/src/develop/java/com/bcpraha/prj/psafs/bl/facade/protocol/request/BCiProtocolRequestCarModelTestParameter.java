package com.bcpraha.prj.psafs.bl.facade.protocol.request;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCiProtocolRequestCarModelTestParameter}
 * </p>
 * <p>
 * Description: protocol request car model test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/20/2020 5:55 PM
 */
public interface BCiProtocolRequestCarModelTestParameter
		extends BCiExpectedExceptionsProvider<BCiProtocolRequestCarModelExpectedExceptions> {

	/**
	 * @return the protocol request identifier
	 */
	BCcDataId getProtocolRequestId();

	/**
	 * @return protocol request car model identifier
	 */
	BCcDataId getProtocolRequestCarModelId();

	/**
	 * @return protocol base condition car model identifier
	 */
	BCcDataId getProtocolBaseConditionCarModelId();

	/**
	 * Gets the protocol car model request filtering condition
	 *
	 * @return the protocol car model request filtering condition
	 */
	BCcFilterBinaryCondition<?> getProtocolRequestCarModelFilterCondition();

	/**
	 * Gets expected number of found protocol request car models
	 *
	 * @return expected number of found protocol request car models
	 */
	Integer getExpectedProtocolRequestCarModelCount();

	/**
	 * @return only open car models
	 */
	Boolean isOnlyOpenCarModels();

	/**
	 * @return is only significant car models
	 */
	Boolean isOnlySignificantCarModels();
}
