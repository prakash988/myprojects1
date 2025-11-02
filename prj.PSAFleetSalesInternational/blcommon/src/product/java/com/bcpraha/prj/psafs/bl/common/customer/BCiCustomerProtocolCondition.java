package com.bcpraha.prj.psafs.bl.common.customer;

import java.util.Collection;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;

/**
 * <p>
 * Title: {@link BCiCustomerProtocolCondition}
 * </p>
 * <p>
 * Description: The customer protocol condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 06.12.2023 18:59
 */
public interface BCiCustomerProtocolCondition {

	/**
	 * @return the market mandant condition which is applied to this protocol condition
	 */
	BCiMarketMandantCondition getMarketMandantCondition();

	/**
	 * @return the "confidential" flag
	 */
	Boolean getIsConfidential();

	/**
	 * @return customer relation type collection. It defines if the protocol conditions should be applied only on customers own protocols or its related customers
	 */
	Collection<BCnCustomerRelationType> getCustomerRelationTypeCollection();

	/**
	 * @return protocol state collection
	 */
	Collection<BCnProtocolState> getProtocolStateCollection();

	/**
	 * @return protocol financing type list
	 */
	Collection<BCnProtocolFinancingType> getProtocolFinancingTypeCollection();

	/**
	 * Gets dealer id collection.
	 *
	 * @return the dealer id collection
	 */
	Collection<BCcDataId> getDealerIdCollection();

	/**
	 * @return leaser type collection
	 */
	Collection<BCnCustomerLeaserType> getLeaserTypeCollection();

}
