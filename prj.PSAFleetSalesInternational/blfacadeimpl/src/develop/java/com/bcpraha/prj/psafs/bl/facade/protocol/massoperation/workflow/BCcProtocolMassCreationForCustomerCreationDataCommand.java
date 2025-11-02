package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import java.util.Collections;
import java.util.Date;
import java.util.List;

import org.junit.Assert;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassCreationForCustomerCreationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerCreationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerMandantItemITO;

/**
 * <p>
 * Title: {@link BCcProtocolMassCreationForCustomerCreationDataCommand}
 * </p>
 * <p>
 * Description: Protocol mass creation fro customer get creation data command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.09.2024 9:55
 */
public class BCcProtocolMassCreationForCustomerCreationDataCommand
		extends BCcWorkflowStepCommand<Void, BCiCommonTransactionalProtocolMassOperationCommandResult> {

	private final BCcDataId customerId;

	/**
	 * @param aCustomerId customer id
	 */
	public BCcProtocolMassCreationForCustomerCreationDataCommand(BCcDataId aCustomerId) {
		customerId = aCustomerId;
	}

	@Override
	public final BCiCommonTransactionalProtocolMassOperationCommandResult execute(Void aParam) {
		BCiProtocolMassOperationFacade protocolMassOperationFacade = BCsProtocolMassOperationWorkflowHelper.getProtocolMassOperationFacade();

		BCiProtocolMassCreationForCustomerCreationDataOTO protocolMassCreationForCustomerCreationDataOTO = protocolMassOperationFacade.getProtocolMassCreationForCustomerCreationData(
				customerId);

		Assert.assertNotNull(protocolMassCreationForCustomerCreationDataOTO);

		BCcgdProtocolMassCreationForCustomerCreationDataITO protocolMassCreationForCustomerCreationDataITO = new BCcgdProtocolMassCreationForCustomerCreationDataITO();
		protocolMassCreationForCustomerCreationDataITO.setCustomerId(protocolMassCreationForCustomerCreationDataOTO.getCustomerId());
		protocolMassCreationForCustomerCreationDataITO.setValidSince(resolveValidSince(protocolMassCreationForCustomerCreationDataOTO));
		protocolMassCreationForCustomerCreationDataITO.setValidUntil(resolveValidUntil(protocolMassCreationForCustomerCreationDataOTO));

		List<BCiProtocolMassCreationForCustomerMandantItemITO> mandantList = resolveMandantList(protocolMassCreationForCustomerCreationDataOTO);
		protocolMassCreationForCustomerCreationDataITO.setMandantList(mandantList);

		protocolMassOperationFacade.validateProtocolMassCreationForCustomerDefinition(
				customerId,
				null,
				protocolMassCreationForCustomerCreationDataITO);

		BCcDataId protocolMassOperationId = protocolMassOperationFacade.createProtocolMassCreationForCustomer(
				protocolMassCreationForCustomerCreationDataITO);

		return new BCcCommonTransactionalProtocolMassOperationCommandResult(protocolMassOperationId, null);
	}

	/**
	 * @return resolve mandant list
	 */
	public List<BCiProtocolMassCreationForCustomerMandantItemITO> resolveMandantList(BCiProtocolMassCreationForCustomerDefinitionOTO aProtocolMassCreationForCustomerDefinitionOTO) {
		return Collections.emptyList();
	}

	public Date resolveValidSince(BCiProtocolMassCreationForCustomerDefinitionOTO aProtocolMassCreationForCustomerDefinitionOTO) {
		return aProtocolMassCreationForCustomerDefinitionOTO.getValidSince();
	}

	public Date resolveValidUntil(BCiProtocolMassCreationForCustomerDefinitionOTO aProtocolMassCreationForCustomerDefinitionOTO) {
		return aProtocolMassCreationForCustomerDefinitionOTO.getValidUntil();
	}
}
