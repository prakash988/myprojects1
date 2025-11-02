package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import org.junit.Assert;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolCreationDescriptorBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCcProtocolCreationDescriptorBrowseViewCommand}
 * </p>
 * <p>
 * Description: BCcProtocolCreationDescriptorBrowseViewCommand
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 19.06.2024 12:10
 */
public class BCcProtocolCreationDescriptorBrowseViewCommand extends
		BCcWorkflowStepCommand<BCiCommonTransactionalProtocolMassOperationCommandResult, BCiCommonTransactionalProtocolMassOperationCommandResult> {

	private final Long expectedProtocolCreationDescriptorCount;

	/**
	 * @param aExpectedProtocolCreationDescriptorCount expected count
	 */
	public BCcProtocolCreationDescriptorBrowseViewCommand(Long aExpectedProtocolCreationDescriptorCount) {
		expectedProtocolCreationDescriptorCount = aExpectedProtocolCreationDescriptorCount;
	}

	@Override
	public BCiCommonTransactionalProtocolMassOperationCommandResult execute(BCiCommonTransactionalProtocolMassOperationCommandResult aParam) {
		BCiProtocolMassOperationFacade facade = BCsProtocolMassOperationWorkflowHelper.getProtocolMassOperationFacade();

		BCcDataId protocolMassOperationId = aParam.getProtocolMassOperationId();

		BCiProtocolCreationDescriptorBrowseViewOTO browseViewOTO = facade.getProtocolCreationDescriptorBrowseView(
				protocolMassOperationId,
				null,
				BCsFilterUtils.createFilter());

		Assert.assertNotNull(browseViewOTO);
		Assert.assertEquals(browseViewOTO.getTotalCount(), expectedProtocolCreationDescriptorCount);

		return new BCcCommonTransactionalProtocolMassOperationCommandResult(
				protocolMassOperationId,
				aParam.getTransactionId());
	}
}
