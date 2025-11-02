package com.bcpraha.prj.sdsc.bl.core.competition.provider.common;

import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiCompetitionScope}
 * </p>
 * <p>
 * Description: Salesman lottery scope
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.12.2019 13:39
 */
public interface BCiCompetitionScope {

	/**
	 * @return salesman id
	 */
	BCcDataId getSalesmanId();

	/**
	 * @return salesman id set
	 */
	Set<BCcDataId> getSalesmanIdSet();

}
