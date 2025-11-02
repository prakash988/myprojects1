package com.bcpraha.prj.psafs.bl.facade.dealer;

import java.util.List;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerInfoOTO;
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
 * @version $Rev: 163 $
 * @date 19.3.2013 22:05:41
 */
public interface BCiDealerTOResolver {

	/**
	 * Finds dealers data according to specified search pattern
	 *
	 * @param aSessionUser Session user
	 * @param aMarketMandantId Identifier of the market/mandant context
	 * @param aExcludedDealerIdList excluded dealers
	 * @param aMainDealerId Resolves the dealers only for this main dealer
	 * @param aIncludeMainDealer If the main dealer is specified then this flag indicates whether also
	 * 		the main dealer is part of this list
	 * @param aOnlyMainDealer Indicates whether only main dealers are considered
	 * @param aActive the activity flag
	 * @param aSearchPattern Search pattern
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return List of found dealers
	 */
	List<BCiKeyValueOTO<BCcDataId, String>> findDealers(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			List<BCcDataId> aExcludedDealerIdList,
			BCcDataId aMainDealerId,
			Boolean aIncludeMainDealer,
			Boolean aOnlyMainDealer,
			Boolean aActive,
			String aSearchPattern,
			boolean aWriteableAccess);

	/**
	 * Gets the dealer info OTO
	 *
	 * @param aSessionUser the session user
	 * @param aDealerEO the dealer data
	 * @return the dealer info OTO
	 */
	BCiDealerInfoOTO getDealerInfo(BCiSessionUser aSessionUser, BCcDealerEO aDealerEO);

	/**
	 * Gets dealer info
	 *
	 * @param <T> dealer info class
	 * @param aSessionUser the session user
	 * @param aDealerEO dealer EO
	 * @param aDealerInfoOTO dealer info supplier
	 * @return dealer info
	 */
	<T extends BCiDealerInfoOTO> T getDealerInfo(BCiSessionUser aSessionUser, BCcDealerEO aDealerEO, T aDealerInfoOTO);

	/**
	 * Finds the responsible Zone Manager user for given dealer
	 *
	 * @param aDealerEO the dealer EO
	 * @return the responsible zone manager user or <code>null</code>
	 */
	BCcUserEO findResponsibleZoneManagerUser(BCcDealerEO aDealerEO);

}
