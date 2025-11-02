package com.bcpraha.prj.psafs.bl.facade.protocol.discount;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiProtocolCarModelVersionTestParameter}
 * </p>
 * <p>
 * Description: protocol car model version test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12/11/2021 3:10 AM
 */
public interface BCiProtocolCarModelVersionTestParameter extends BCiExpectedExceptionsProvider<BCiExpectedExceptions> {

	/**
	 * @return the protocol identifier
	 */
	BCcDataId getProtocolId();

	/**
	 * @return protocol car model id
	 */
	BCcDataId getProtocolCarModelId();

	/**
	 * @return the protocol base condition car model identifier
	 */
	BCcDataId getProtocolBaseConditionCarModelId();

	/**
	 * @return car model version id
	 */
	BCcDataId getCarModelVersionId();

	/**
	 * Gets is selected
	 *
	 * @return is selected
	 */
	Boolean getIsSelected();

	/**
	 * Gets car count
	 *
	 * @return car count
	 */
	Integer getCarCount();

	/**
	 * Gets expected number of found protocol car model versions
	 *
	 * @return expected number of found protocol car model versions
	 */
	Integer getExpectedProtocolCarModelVersionCount();
}
