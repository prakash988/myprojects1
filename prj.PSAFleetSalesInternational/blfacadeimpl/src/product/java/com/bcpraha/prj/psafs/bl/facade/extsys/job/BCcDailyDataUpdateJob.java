package com.bcpraha.prj.psafs.bl.facade.extsys.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.psafs.bl.facade.dealer.BCiDealerFacade;
import com.bcpraha.prj.psafs.bl.facade.extsys.BCiExternalSystemFacade;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolBaseConditionFacade;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolFacade;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiScoringGroupFacade;

/**
 * <p>
 * Title: {@link BCcDailyDataUpdateJob}
 * </p>
 * <p>
 * Description: daily data update job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 1/29/2021 2:07 PM
 */
@Service
public class BCcDailyDataUpdateJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiExternalSystemFacade externalSystemFacade;

	@Autowired
	private BCiDealerFacade dealerFacade;

	@Autowired
	private BCiProtocolBaseConditionFacade protocolBaseConditionFacade;

	@Autowired
	private BCiScoringGroupFacade scoringGroupFacade;

	@Autowired
	private BCiProtocolFacade protocolFacade;

	@Override
	protected void executeJob() {
		protocolBaseConditionFacade.updateProtocolBaseConditions();
		scoringGroupFacade.updateScoringGroups();
		externalSystemFacade.updateExternalArcadData();
		dealerFacade.updateDealers();
		protocolFacade.fixInvalidProtocolCarModels();
	}

	@Override
	protected String getJobName() {
		return "Daily data update";
	}

}
