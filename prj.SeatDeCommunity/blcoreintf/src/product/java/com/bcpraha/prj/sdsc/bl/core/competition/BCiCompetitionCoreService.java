package com.bcpraha.prj.sdsc.bl.core.competition;

import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiCompetitionCoreService}
 * </p>
 * <p>
 * Description: Competition core serivce
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.01.2019 11:47
 */
public interface BCiCompetitionCoreService {

	/**
	 * Resolves whether the dealer is in the group of the salesman dealer
	 *
	 * @param aSalesmanDealerId Identifier of the salesman dealer
	 * @param aDealerId Identifier of the dealer
	 * @param aYear the year
	 * @return <code>true</code> if the dealers are in the group
	 */
	boolean resolveIsDealerGroup(BCcDataId aSalesmanDealerId, BCcDataId aDealerId, Integer aYear);

	/**
	 * Resolves grouped dealer ids set
	 *
	 * @param aDealerId the identifier of the deealer
	 * @param aYear the year
	 * @return grouped dealer id set
	 */
	Set<String> resolveGroupedDealerNumberSet(BCcDataId aDealerId, Integer aYear);

}
