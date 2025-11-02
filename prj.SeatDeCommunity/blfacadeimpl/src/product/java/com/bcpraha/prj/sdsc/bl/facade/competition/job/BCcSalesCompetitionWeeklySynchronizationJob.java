package com.bcpraha.prj.sdsc.bl.facade.competition.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.sdsc.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.sdsc.bl.facade.prize.BCiPrizeFacade;
import com.bcpraha.prj.sdsc.bl.facade.sales.BCiSaleRegistrationFacade;
import com.bcpraha.prj.sdsc.bl.facade.system.BCiSystemFacade;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionWeeklySynchronizationJob}
 * </p>
 * <p>
 * Description: Sales competition weekly synchronization job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 25.11.2019 12:07
 */
@Service
public class BCcSalesCompetitionWeeklySynchronizationJob extends BCcCommonSessionScheduledJob {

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
		saleRegistrationFacade.updateAllSaleRegistrations(false, null);
		prizeFacade.generateCompetitionPrizes();
		prizeFacade.updatePrizesTaxation();
	}

	@Override
	protected String getJobName() {
		return "Sales competition daily synchronization job";
	}
}
