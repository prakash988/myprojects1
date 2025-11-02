package com.bcpraha.prj.psafs.bl.facade.protocol.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolSolicitationAnalysisFacade;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationAnalysisJob}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.11.2023 14:43
 */
@Service
public class BCcProtocolSolicitationAnalysisJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiProtocolSolicitationAnalysisFacade protocolSolicitationAnalysisFacade;

	@Override
	protected void executeJob() {
		protocolSolicitationAnalysisFacade.updateProtocolSolicitationAnalysisData();
	}

	@Override
	protected String getJobName() {
		return "Protocol solicitation analysis job";
	}
}
