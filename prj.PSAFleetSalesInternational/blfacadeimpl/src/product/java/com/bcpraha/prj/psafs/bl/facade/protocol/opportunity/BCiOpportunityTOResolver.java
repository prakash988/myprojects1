package com.bcpraha.prj.psafs.bl.facade.protocol.opportunity;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.opportunity.BCiOpportunityDataOTO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCiOpportunityTOResolver}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.09.2022 11:45
 */
public interface BCiOpportunityTOResolver {

	/**
	 * Resolves opportunity data
	 *
	 * @param aCustomerEO customer EO
	 * @param aMarketMandantEO market mandant EO
	 * @return opportunity relevant data OTO
	 */
	BCiOpportunityDataOTO resolveOpportunityDataForNewProtocol(
			BCcCustomerEO aCustomerEO,
			BCcMarketMandantEO aMarketMandantEO);

	/**
	 * Resolves opportunity data
	 *
	 * @param aProtocolEO protocol EO
	 * @return opportunity relevant data OTO
	 */
	BCiOpportunityDataOTO resolveOpportunityDataForProtocol(BCcProtocolEO aProtocolEO);

	/**
	 * Resolves opportunity data
	 *
	 * @param aProtocolEO protocol
	 * @param aProtocolRequestEO protocol EO
	 * @return opportunity relevant data OTO
	 */
	BCiOpportunityDataOTO resolveOpportunityDataForProtocolRequest(
			BCcProtocolEO aProtocolEO,
			BCcProtocolRequestEO aProtocolRequestEO);

	/**
	 * @param aSessionUser sesssion user
	 * @param aProtocolEO protocol EO
	 * @param aProtocolRequestEO protocol request EO
	 * @param aOpportunityId opportunity id
	 */
	void updateOpportunityData(
			BCiSessionUser aSessionUser,
			BCcProtocolEO aProtocolEO,
			BCcProtocolRequestEO aProtocolRequestEO,
			BCcDataId aOpportunityId);

}
