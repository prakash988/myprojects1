package com.bcpraha.prj.psafs.bl.facade.protocol.type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;

/**
 * <p>
 * Title: {@link BCiProtocolTypeTestParameter}
 * </p>
 * <p>
 * Description: protocol type test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/19/2020 1:08 PM
 */
public interface BCiProtocolTypeTestParameter extends BCiExpectedExceptionsProvider<BCiProtocolTypeExpectedExceptions> {

	/**
	 * @return market id
	 */
	BCcDataId getMarketId();

	/**
	 * @return mandant id
	 */
	BCcDataId getMandantId();

	/**
	 * @return protocol type id
	 */
	BCcDataId getProtocolTypeId();

	/**
	 * @return protocol type name
	 */
	String getProtocolTypeName();

	/**
	 * @return protocol level
	 */
	BCnProtocolLevel getProtocolLevel();

	/**
	 * @return protocol sales type
	 */
	BCnProtocolSalesType getProtocolSalesType();

	/**
	 * Gets the protocol type filtering condition
	 *
	 * @return the protocol type filtering condition
	 */
	BCcFilterBinaryCondition<?> getProtocolTypeFilterCondition();

	/**
	 * Gets expected number of found protocol types
	 *
	 * @return expected number of found protocol types
	 */
	Integer getExpectedProtocolTypeCount();
}
