package com.bcpraha.prj.psafs.bl.facade.dealer;

import java.util.List;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCiDealerTOResolver}
 * </p>
 * <p>
 * Description: Dealer TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 19.3.2013 22:05:41
 * @version $Rev: 163 $
 */
public interface BCiDealerTOResolver {

	/**
	 * Finds dealers data according to specified search pattern
	 * 
	 * @param aSessionUser Session user
	 * @param aMandant Mandant
	 * @param aMainDealerId Resolves the dealers only for this main dealer
	 * @param aIncludeMainDealer If the main dealer is specified then this flag indicates whether also
	 *        the main dealer is part of this list
	 * @param aIsMandantDealer Indicates whether the dealer is a mandant dealer
	 * @param aIsOwnedByMandant Indicates whether the dealer is owned by the mandant
	 * @param aOnlyMainDealer Indicates whether only main dealers are considered
	 * @param aSearchPattern Search pattern
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return List of found dealers
	 */
	List<BCiKeyValueOTO<BCcDataId, String>> findDealers(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			BCcDataId aMainDealerId,
			Boolean aIncludeMainDealer,
			Boolean aIsMandantDealer,
			Boolean aIsOwnedByMandant,
			Boolean aOnlyMainDealer,
			String aSearchPattern,
			boolean aWriteableAccess);

	/**
	 * Finds the responsible KAM user for given dealer
	 * 
	 * @param aDealerEO the dealer EO
	 * @return the responsible KAM user or <code>null</code>
	 */
	BCcUserEO findSalesAreaResponsibleKamUser(BCcDealerEO aDealerEO);

	/**
	 * Finds the responsible B2B user for given dealer
	 * 
	 * @param aDealerEO the dealer EO
	 * @return the responsible B2B user or <code>null</code>
	 */
	BCcUserEO findSalesAreaResponsibleB2bUser(BCcDealerEO aDealerEO);

}
