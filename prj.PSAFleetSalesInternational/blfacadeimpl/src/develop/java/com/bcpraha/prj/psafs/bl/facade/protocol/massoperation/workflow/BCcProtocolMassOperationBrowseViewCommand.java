package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import org.testng.Assert;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationContext;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCcProtocolMassOperationBrowseViewCommand}
 * </p>
 * <p>
 * Description: BCcProtocolMassOperationBrowseViewCommand
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 12.06.2024 10:29
 */
public class BCcProtocolMassOperationBrowseViewCommand extends
		BCcWorkflowStepCommand<
				Void,
				BCiCommonTransactionalProtocolMassOperationCommandResult> {

	private final BCnProtocolMassOperationContext protocolMassOperationContext;
	private final BCcDataId protocolBaseConditionId;
	private final BCiDataFilterITO<?> dataFilter;

	/**
	 * Constructs {@link BCcProtocolMassOperationBrowseViewCommand}
	 *
	 * @param aProtocolMassOperationContext ...
	 * @param aProtocolBaseConditionId ...
	 * @param aDataFilter ...
	 */
	public BCcProtocolMassOperationBrowseViewCommand(
			BCnProtocolMassOperationContext aProtocolMassOperationContext,
			BCcDataId aProtocolBaseConditionId,
			BCiDataFilterITO<?> aDataFilter) {
		super();
		protocolMassOperationContext = aProtocolMassOperationContext;
		protocolBaseConditionId = aProtocolBaseConditionId;
		dataFilter = aDataFilter;
	}

	@Override
	public BCiCommonTransactionalProtocolMassOperationCommandResult execute(Void aParam) {

		BCiProtocolMassOperationFacade protocolMassOperationFacade = BCsProtocolMassOperationWorkflowHelper.getProtocolMassOperationFacade();

		BCiProtocolMassOperationBrowseViewOTO browseViewResult = protocolMassOperationFacade.getProtocolMassOperationBrowseView(
				protocolMassOperationContext,
				protocolBaseConditionId,
				dataFilter);

		Assert.assertNotNull(browseViewResult);

		return new BCcCommonTransactionalProtocolMassOperationCommandResult(
				null,
				null);
	}
}
