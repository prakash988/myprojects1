package com.bcpraha.prj.psafs.bl.core.protocol;

import java.util.Collection;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerLeaserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.core.common.BCcGeneralMarketMandantSecurityCondition;

/**
 * <p>
 * Title: {@link BCcProtocolSecurityCondition}
 * </p>
 * <p>
 * Description: Protocol security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12/18/2020 4:44 PM
 */
public class BCcProtocolSecurityCondition extends BCcGeneralMarketMandantSecurityCondition
		implements BCiProtocolSecurityCondition {

	private final Boolean isConfidential;
	private final List<BCcDataId> dealerIdList;
	private final List<BCnProtocolState> protocolStateList;
	private final List<BCnProtocolFinancingType> protocolFinancingTypeList;
	private final Collection<BCnCustomerLeaserType> protocolLeaserTypeCollection;
	private final List<BCnSalesAreaType> salesAreaTypeList;

	/**
	 * Constructs {@link BCcProtocolSecurityCondition}
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aIsConfidential is confidential
	 * @param aDealerIdList dealer id
	 * @param aProtocolStateList the protocol state list
	 * @param aProtocolFinancingTypeList protocol financing type
	 * @param aProtocolLeaserTypeCollection the protocol leaser type collection
	 * @param aSalesAreaTypeList sales area type list
	 */
	public BCcProtocolSecurityCondition(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			List<BCcDataId> aDealerIdList,
			List<BCnProtocolState> aProtocolStateList,
			List<BCnProtocolFinancingType> aProtocolFinancingTypeList,
			Collection<BCnCustomerLeaserType> aProtocolLeaserTypeCollection,
			List<BCnSalesAreaType> aSalesAreaTypeList) {
		super(aMarketMandantCondition);
		isConfidential = aIsConfidential;
		dealerIdList = aDealerIdList;
		protocolStateList = aProtocolStateList;
		protocolFinancingTypeList = aProtocolFinancingTypeList;
		protocolLeaserTypeCollection = aProtocolLeaserTypeCollection;
		salesAreaTypeList = aSalesAreaTypeList;
	}

	@Override
	public Boolean getIsConfidential() {
		return isConfidential;
	}

	@Override
	public List<BCcDataId> getDealerIdList() {
		return dealerIdList;
	}

	@Override
	public List<BCnProtocolState> getProtocolStateList() {
		return protocolStateList;
	}

	@Override
	public List<BCnProtocolFinancingType> getProtocolFinancingTypeList() {
		return protocolFinancingTypeList;
	}

	@Override
	public Collection<BCnCustomerLeaserType> getProtocolLeaserTypeCollection() {
		return protocolLeaserTypeCollection;
	}

	@Override
	public List<BCnSalesAreaType> getSalesAreaTypeList() {
		return salesAreaTypeList;
	}

}
