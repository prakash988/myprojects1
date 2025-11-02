package com.bcpraha.prj.psafs.bl.facade.protocol.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;

/**
 * <p>
 * Title: {@link BCcProtocolMassOperationExecutionJob}
 * </p>
 * <p>
 * Description: Protocol mass operation execution job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author dagmar.kalabova
 * @date 17.06.2024 15:59
 */
@Service
public class BCcProtocolMassOperationExecutionJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiProtocolMassOperationFacade protocolMassOperationFacade;

	@Override
	protected void executeJob() {
		protocolMassOperationFacade.executeProtocolMassOperations();
	}

	@Override
	protected String getJobName() {
		return "Protocol mass operation execution job";
	}
}
