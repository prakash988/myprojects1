package com.bcpraha.prj.sdsc.bl.facade.competition.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.sdsc.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.sdsc.bl.facade.sales.BCiSaleRegistrationFacade;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionHourlySynchronizationJob}
 * </p>
 * <p>
 * Description: Sales competition hourly synchronization job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.12.2018 14:06
 */
@Service
public class BCcSalesCompetitionHourlySynchronizationJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiSaleRegistrationFacade saleRegistrationFacade;

	@Override
	protected void executeJob() {
		saleRegistrationFacade.updateAllSaleRegistrations(false, true);
	}

	@Override
	protected String getJobName() {
		return "Sales competition hourly synchronization job";
	}
}
