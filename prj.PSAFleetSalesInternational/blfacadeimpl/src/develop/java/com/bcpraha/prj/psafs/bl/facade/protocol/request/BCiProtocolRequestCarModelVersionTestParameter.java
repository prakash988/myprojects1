package com.bcpraha.prj.psafs.bl.facade.protocol.request;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiProtocolRequestCarModelVersionTestParameter}
 * </p>
 * <p>
 * Description: protocol request car model version test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12/16/2021 11:10 AM
 */
public interface BCiProtocolRequestCarModelVersionTestParameter extends BCiExpectedExceptionsProvider<BCiExpectedExceptions> {

	/**
	 * @return protocol request id
	 */
	BCcDataId getProtocolRequestId();

	/**
	 * @return protocol request car model id
	 */
	BCcDataId getProtocolRequestCarModelId();

	/**
	 * @return the protocol base condition car model identifier
	 */
	BCcDataId getProtocolBaseConditionCarModelId();

	/**
	 * @return car model version id
	 */
	BCcDataId getCarModelVersionId();

	/**
	 * @return is selected
	 */
	Boolean getIsSelected();

	/**
	 * @return car count
	 */
	Integer getCarCount();

	/**
	 * @return expected protocol car model version count
	 */
	Integer getExpectedProtocolRequestCarModelVersionCount();
}
