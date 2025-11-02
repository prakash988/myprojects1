package com.bcpraha.prj.psafs.bl.facade.extsys.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.facade.bonus.BCiBonusFacade;
import com.bcpraha.prj.psafs.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.psafs.bl.facade.sales.BCiSalesFacade;

/**
 * <p>
 * Title: {@link BCcSalesDataUpdateJob}
 * </p>
 * <p>
 * Description: Complete sales data update job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.06.2021 10:20
 */
@Service
public class BCcSalesDataUpdateJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiSalesFacade salesFacade;

	@Autowired
	private BCiBonusFacade bonusFacade;

	@Override
	protected void executeJob() {
		salesFacade.updateSales(false);
		bonusFacade.updateBonuses();
	}

	@Override
	protected String getJobName() {
		return "Daily sales data update job";
	}

}