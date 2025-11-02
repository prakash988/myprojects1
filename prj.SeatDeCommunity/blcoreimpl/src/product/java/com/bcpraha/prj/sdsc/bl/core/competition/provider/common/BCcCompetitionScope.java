package com.bcpraha.prj.sdsc.bl.core.competition.provider.common;

import java.util.Collections;
import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcCompetitionScope}
 * </p>
 * <p>
 * Description: Competition scope
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 03.02.2020 16:21
 */
public class BCcCompetitionScope implements BCiCompetitionScope {

	private final BCcDataId salesmanId;
	private final Set<BCcDataId> salesmanIdSet;

	/**
	 * @param aSalesmanId the salesman id
	 * @param aSalesmanIdSet the salesman id set
	 */
	public BCcCompetitionScope(
			BCcDataId aSalesmanId,
			Set<BCcDataId> aSalesmanIdSet) {
		salesmanId = aSalesmanId;
		salesmanIdSet = Collections.unmodifiableSet(aSalesmanIdSet);
	}

	/**
	 * @return the salesmanId
	 */
	public BCcDataId getSalesmanId() {
		return salesmanId;
	}

	/**
	 * @return the salesmanIdSet
	 */
	public Set<BCcDataId> getSalesmanIdSet() {
		return salesmanIdSet;
	}
}