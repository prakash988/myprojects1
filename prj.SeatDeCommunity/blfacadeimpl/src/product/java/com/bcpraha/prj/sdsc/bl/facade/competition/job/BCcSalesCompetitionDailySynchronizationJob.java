package com.bcpraha.prj.sdsc.bl.facade.competition.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.sdsc.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.sdsc.bl.facade.prize.BCiPrizeFacade;
import com.bcpraha.prj.sdsc.bl.facade.sales.BCiSaleRegistrationFacade;
import com.bcpraha.prj.sdsc.bl.facade.system.BCiSystemFacade;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionDailySynchronizationJob}
 * </p>
 * <p>
 * Description: Sales competition daily synchronization job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.12.2018 14:05
 */
@Service
public class BCcSalesCompetitionDailySynchronizationJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiSystemFacade systemFacade;

	@Autowired
	private BCiSaleRegistrationFacade saleRegistrationFacade;

	@Autowired
	private BCiPrizeFacade prizeFacade;

	@Override
	protected void executeJob() {

		systemFacade.importDealerData();
		systemFacade.updateSalesmanData();
		saleRegistrationFacade.updateAllSaleRegistrations(false, true);
		prizeFacade.generateCompetitionPrizes();
		prizeFacade.updatePrizesTaxation();
	}

	@Override
	protected String getJobName() {
		return "Sales competition daily synchronization job";
	}
}
