package com.bcpraha.prj.psafs.bl.common.protocol;

import java.util.Collection;

import com.bcpraha.common.util.datatype.BCcDateRange;

/**
 * <p>
 * Title: {@link BCiProtocolStateCondition}
 * </p>
 * <p>
 * Description: Protocol state condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.03.2023 13:19
 */
public interface BCiProtocolStateCondition {

	/**
	 * @return valid since
	 */
	BCcDateRange getValidSince();

	/**
	 * @return valid until
	 */
	BCcDateRange getValidUntil();

	/**
	 * @return protocol state collection
	 */
	Collection<BCnProtocolState> getProtocolStateCollection();

}
