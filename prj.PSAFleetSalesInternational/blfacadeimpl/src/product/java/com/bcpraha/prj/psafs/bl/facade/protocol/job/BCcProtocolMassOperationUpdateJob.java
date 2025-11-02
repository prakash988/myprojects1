package com.bcpraha.prj.psafs.bl.facade.protocol.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;

/**
 * <p>
 * Title: {@link BCcProtocolMassOperationUpdateJob}
 * </p>
 * <p>
 * Description: Protocol Mass Operation Update Job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author dagmar.kalabova
 * @date 19.06.2024 16:38
 */
@Service
public class BCcProtocolMassOperationUpdateJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiProtocolMassOperationFacade protocolMassOperationFacade;

	@Override
	protected void executeJob() {
		protocolMassOperationFacade.updateProtocolMassOperations();
	}

	@Override
	protected String getJobName() {
		return "Protocol mass operation update job";
	}
}
