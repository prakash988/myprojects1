package com.bcpraha.prj.psafs.bl.facade.protocol.discount;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCnProtocolCarModelRemovalType;

/**
 * <p>
 * Title: {@link BCiProtocolCarModelTestParameter}
 * </p>
 * <p>
 * Description: protocol car model test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 24.10.2020 22:26:00
 */
public interface BCiProtocolCarModelTestParameter extends BCiExpectedExceptionsProvider<BCiProtocolCarModelExpectedExceptions> {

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
	 * @return the protocol car model removal type
	 */
	BCnProtocolCarModelRemovalType getProtocolCarModelRemovalType();

	/**
	 * @return is only open car models
	 */
	Boolean isOnlyOpenCarModels();

	/**
	 * @return is only significant car models
	 */
	Boolean isOnlySignificantCarModels();

	/**
	 * @return the excluded protocol base condition car model identifiers
	 */
	List<BCcDataId> getExcludedProtocolBaseConditionCarModelIdList();

	/**
	 * Gets the protocol car model filtering condition
	 *
	 * @return the protocol car model filtering condition
	 */
	BCcFilterBinaryCondition<?> getProtocolCarModelFilterCondition();

	/**
	 * Gets expected number of found protocol car models
	 *
	 * @return expected number of found protocol car models
	 */
	Integer getExpectedProtocolCarModelCount();
}
