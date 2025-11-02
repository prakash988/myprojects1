package com.bcpraha.prj.psafs.bl.facade.protocol.workflow;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCcgdChangedProtocolBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiAreaAssigmentOTO;

/**
 * <p>
 * Title: {@link BCcProtocolModificationCommand}
 * </p>
 * <p>
 * Description: Protocol state modification workflow command implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/18/2020 5:39 PM
 */
public abstract class BCcProtocolModificationCommand extends BCcWorkflowStepCommand<BCcDataId, BCcDataId> {

	/**
	 * Constructs {@link BCcProtocolModificationCommand}
	 */
	public BCcProtocolModificationCommand() {
	}

	/**
	 * @param aChangedProtocolBaseDataITO ITO to change
	 * @return changed ITO
	 */
	public abstract BCcgdChangedProtocolBaseDataITO modifyProtocol(BCcgdChangedProtocolBaseDataITO aChangedProtocolBaseDataITO);

	@Override
	public BCcDataId execute(BCcDataId aProtocolId) {

		BCiProtocolFacade protocolFacade = BCsProtocolWorkflowHelper.getProtocolFacade();

		BCiProtocolBaseDataOTO protocolBaseDataOTO = protocolFacade.getProtocolBaseData(aProtocolId);

		BCiAreaAssigmentOTO protocolOwnerAreaOTO = protocolBaseDataOTO.getProtocolOwnerArea();

		List<BCcDataId> promoCodeIdList = protocolBaseDataOTO.getPromoCodeList().stream().map(BCiKeyValueOTO::getId).collect(Collectors.toList());

		BCcgdChangedProtocolBaseDataITO changedProtocolBaseDataITO = new BCcgdChangedProtocolBaseDataITO();
		changedProtocolBaseDataITO.setChangeTimestamp(protocolBaseDataOTO.getChangeTimestamp());
		changedProtocolBaseDataITO.setProtocolId(protocolBaseDataOTO.getProtocolId());
		changedProtocolBaseDataITO.setProtocolOwnerAreaId(protocolOwnerAreaOTO == null ? null : protocolOwnerAreaOTO.getId());
		changedProtocolBaseDataITO.setValidSince(protocolBaseDataOTO.getValidSince());
		changedProtocolBaseDataITO.setValidUntil(protocolBaseDataOTO.getValidUntil());
		changedProtocolBaseDataITO.setProtocolTypeId(protocolBaseDataOTO.getProtocolType().getId());
		changedProtocolBaseDataITO.setPromoCodeList(promoCodeIdList);
		changedProtocolBaseDataITO.setProtocolFinancingType(protocolBaseDataOTO.getProtocolFinancingType());
		changedProtocolBaseDataITO.setProtocolState(protocolBaseDataOTO.getProtocolState());
		changedProtocolBaseDataITO.setResponsibleUserGroup(protocolBaseDataOTO.getResponsibleUserGroup());
		changedProtocolBaseDataITO.setSentToCustomer(protocolBaseDataOTO.isSentToCustomer());
		changedProtocolBaseDataITO.setTcoCode(null);
		changedProtocolBaseDataITO.setCashCcbCode(null);
		changedProtocolBaseDataITO.setLeaserCcbCode(null);
		changedProtocolBaseDataITO.setSigned(protocolBaseDataOTO.isSigned());
		changedProtocolBaseDataITO.setComment(protocolBaseDataOTO.getComment());
		changedProtocolBaseDataITO.setInternalComment(protocolBaseDataOTO.getInternalComment());
		changedProtocolBaseDataITO.setConfidential(protocolBaseDataOTO.isConfidential());
		changedProtocolBaseDataITO.setProtocolBenefitList(Collections.emptyList());
		changedProtocolBaseDataITO.setOpportunityId(null);

		changedProtocolBaseDataITO = modifyProtocol(changedProtocolBaseDataITO);

		protocolFacade.modifyProtocolBaseData(changedProtocolBaseDataITO, null);

		return protocolBaseDataOTO.getProtocolId();
	}
}
