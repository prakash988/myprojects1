package com.bcpraha.prj.psafs.bl.core.protocol;

import java.util.Collection;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerLeaserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;

/**
 * <p>
 * Title: {@link BCiProtocolSecurityCondition}
 * </p>
 * <p>
 * Description: Protocol security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.01.2021 18:23
 */
public interface BCiProtocolSecurityCondition extends BCiGeneralMarketMandantSecurityCondition {

	/**
	 * @return the "confidential" flag
	 */
	Boolean getIsConfidential();

	/**
	 * @return dealer id list
	 */
	List<BCcDataId> getDealerIdList();

	/**
	 * @return the protocol state list
	 */
	List<BCnProtocolState> getProtocolStateList();

	/**
	 * @return protocol financing type list
	 */
	List<BCnProtocolFinancingType> getProtocolFinancingTypeList();

	/**
	 * @return the protocol leaser type collection
	 */
	Collection<BCnCustomerLeaserType> getProtocolLeaserTypeCollection();

	/**
	 * @return sales area type
	 */
	List<BCnSalesAreaType> getSalesAreaTypeList();

}
