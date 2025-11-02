package com.bcpraha.prj.psafs.bl.common.protocol;

import java.util.Collection;

import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerLeaserType;

/**
 * <p>
 * Title: {@link BCiProtocolLeaserCondition}
 * </p>
 * <p>
 * Description: Protocol leaser condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 05.12.2023 17:38
 */
public interface BCiProtocolLeaserCondition {

	/**
	 * @return leaser type collection
	 */
	Collection<BCnCustomerLeaserType> getLeaserTypeCollection();

	/**
	 * @return protocol state collection
	 */
	Collection<BCnProtocolState> getProtocolStateCollection();

}
