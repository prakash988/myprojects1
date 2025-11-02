package com.bcpraha.prj.psafs.bl.facade.extsys.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.psafs.bl.facade.sales.BCiSalesFacade;

/**
 * <p>
 * Title: {@link BCcCompleteSalesDataUpdateJob}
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
public class BCcCompleteSalesDataUpdateJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiSalesFacade salesFacade;

	@Override
	protected void executeJob() {
		salesFacade.updateSales(true);
	}

	@Override
	protected String getJobName() {
		return "Complete sales data update job";
	}

}