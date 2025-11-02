package com.bcpraha.prj.sdsc.bl.core.competition.provider;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;

/**
 * <p>
 * Title: {@link BCcSalesmanCompetitionProvider}
 * </p>
 * <p>
 * Description: Sales competition provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 15.1.2011 23:52:25
 * @version $Rev: 2358 $
 */
public abstract class BCcSalesmanCompetitionProvider<CompetitionEO extends BCcCompetitionEO> extends BCcCompetitionProvider<CompetitionEO> implements
		BCiSalesmanCompetitionProvider {

	/**
	 * Constructs {@link BCcSalesmanCompetitionProvider}
	 * 
	 * @param aCompetitionId Identifier of the competition
	 */
	public BCcSalesmanCompetitionProvider(BCcDataId aCompetitionId) {
		super(aCompetitionId);
	}

}
