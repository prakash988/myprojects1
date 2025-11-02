package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import java.util.List;
import java.util.stream.Collectors;

import org.junit.Assert;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassCreationForCustomerDefinitionDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassCreationForCustomerMandantItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerDefinitionDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerMandantItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationModificationResultOTO;

/**
 * <p>
 * Title: {@link BCcProtocolMassCreationForCustomerDefinitionModificationCommand}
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
public class BCcProtocolMassCreationForCustomerDefinitionModificationCommand
		extends BCcWorkflowStepCommand<BCiProtocolMassOperationDetailOTO, BCiCommonTransactionalProtocolMassOperationCommandResult> {

	@Override
	public final BCiCommonTransactionalProtocolMassOperationCommandResult execute(BCiProtocolMassOperationDetailOTO aProtocolMassOperationDetailOTO) {
		BCiProtocolMassOperationFacade protocolMassOperationFacade = BCsProtocolMassOperationWorkflowHelper.getProtocolMassOperationFacade();

		BCcDataId protocolMassOperationId = aProtocolMassOperationDetailOTO.getProtocolMassOperationId();

		BCiProtocolMassCreationForCustomerDefinitionDataOTO protocolMassCreationForCustomerDefinitionDataOTO = protocolMassOperationFacade.getProtocolMassCreationForCustomerDefinitionData(
				protocolMassOperationId);

		Assert.assertNotNull(protocolMassCreationForCustomerDefinitionDataOTO);

		BCcgdProtocolMassCreationForCustomerDefinitionDataITO protocolMassCreationForCustomerDefinitionDataITO = new BCcgdProtocolMassCreationForCustomerDefinitionDataITO();

		protocolMassCreationForCustomerDefinitionDataITO.setProtocolMassOperationId(protocolMassCreationForCustomerDefinitionDataOTO.getProtocolMassOperationId());
		protocolMassCreationForCustomerDefinitionDataITO.setValidSince(protocolMassCreationForCustomerDefinitionDataOTO.getValidSince());
		protocolMassCreationForCustomerDefinitionDataITO.setValidUntil(protocolMassCreationForCustomerDefinitionDataOTO.getValidUntil());

		List<BCiProtocolMassCreationForCustomerMandantItemITO> mandantList = resolveMandantList(protocolMassCreationForCustomerDefinitionDataOTO);
		protocolMassCreationForCustomerDefinitionDataITO.setMandantList(mandantList);

		protocolMassOperationFacade.validateProtocolMassCreationForCustomerDefinition(
				null,
				protocolMassOperationId,
				protocolMassCreationForCustomerDefinitionDataITO);

		BCiProtocolMassOperationModificationResultOTO protocolMassOperationModificationResultOTO = protocolMassOperationFacade.modifyProtocolMassCreationForCustomerDefinition(
				protocolMassCreationForCustomerDefinitionDataITO);
		Assert.assertNotNull(protocolMassOperationModificationResultOTO);

		/* This is needed to start the recalculation process */
		BCiProtocolMassOperationDetailOTO protocolMassOperationDetailOTO = protocolMassOperationFacade.getProtocolMassOperationDetail(
				protocolMassOperationId);

		return new BCcCommonTransactionalProtocolMassOperationCommandResult(protocolMassOperationDetailOTO.getProtocolMassOperationId(), null);
	}

	/**
	 * @return resolve mandant list
	 */
	public List<BCiProtocolMassCreationForCustomerMandantItemITO> resolveMandantList(BCiProtocolMassCreationForCustomerDefinitionOTO aProtocolMassCreationForCustomerDefinitionOTO) {
		List<BCiProtocolMassCreationForCustomerMandantItemITO> mandantList = aProtocolMassCreationForCustomerDefinitionOTO.getMandantList().stream()
				.filter(e -> e.getProtocolType() != null)
				.map(e -> {
					BCcgdProtocolMassCreationForCustomerMandantItemITO protocolMassCreationForCustomerMandantItemITO = new BCcgdProtocolMassCreationForCustomerMandantItemITO();
					protocolMassCreationForCustomerMandantItemITO.setMandantId(e.getMandantId());
					protocolMassCreationForCustomerMandantItemITO.setProtocolTypeId(e.getProtocolType().getId());
					protocolMassCreationForCustomerMandantItemITO.setPromoCodeIdList(e.getPromoCodeList().stream().map(BCiKeyValueOTO::getId).collect(
							Collectors.toList()));
					return protocolMassCreationForCustomerMandantItemITO;
				}).collect(Collectors.toList());

		return mandantList;
	}

}
