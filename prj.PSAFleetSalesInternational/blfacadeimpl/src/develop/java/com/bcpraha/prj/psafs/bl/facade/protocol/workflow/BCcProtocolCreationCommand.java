package com.bcpraha.prj.psafs.bl.facade.protocol.workflow;

import java.util.Collections;
import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCcgdNewProtocolITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCigdNewProtocolITO;

/**
 * <p>
 * Title: {@link BCcProtocolCreationCommand}
 * </p>
 * <p>
 * Description: Protocol creation workflow command implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/16/2020 12:01 AM
 */
public abstract class BCcProtocolCreationCommand extends BCcWorkflowStepCommand<Void, BCiProtocolCreationResultOTO> {

	/**
	 * Constructs {@link BCcProtocolCreationCommand}
	 */
	public BCcProtocolCreationCommand() {
	}

	/**
	 * @return customer id to cope with
	 */
	public abstract BCcDataId provideCustomerId();

	/**
	 * @return mandant id
	 */
	public abstract BCcDataId provideMandantId();

	/**
	 * @return protocol owner area id
	 */
	public abstract BCcDataId provideProtocolOwnerAreaId();

	/**
	 * @return valid since
	 */
	public abstract Date provideValidSince();

	/**
	 * @return valid until
	 */
	public abstract Date provideValidUntil();

	/**
	 * @return protocol type id
	 */
	public abstract BCcDataId provideProtocolTypeId();

	/**
	 * @return promo code list
	 */
	public abstract List<BCcDataId> providePromoCodeList();

	/**
	 * @return protocol state
	 */
	public abstract BCnProtocolState provideProtocolState();

	/**
	 * @return protocol responsible user group
	 */
	public abstract BCnProtocolResponsibleUserGroup provideProtocolResponsibleUserGroup();

	@Override
	public BCiProtocolCreationResultOTO execute(Void aParam) {

		BCiProtocolFacade protocolFacade = BCsProtocolWorkflowHelper.getProtocolFacade();

		BCcDataId customerId = provideCustomerId();
		BCcDataId mandantId = provideMandantId();
		BCcDataId protocolOwnerAreaId = provideProtocolOwnerAreaId();
		Date validSince = provideValidSince();
		Date validUntil = provideValidUntil();

		final BCigdNewProtocolITO newProtocolITO = new BCcgdNewProtocolITO();
		newProtocolITO.setCustomerId(customerId);
		newProtocolITO.setMandantId(mandantId);
		newProtocolITO.setProtocolOwnerAreaId(protocolOwnerAreaId);
		newProtocolITO.setValidSince(validSince);
		newProtocolITO.setValidUntil(validUntil);
		newProtocolITO.setProtocolTypeId(provideProtocolTypeId());
		newProtocolITO.setPromoCodeList(providePromoCodeList());
		newProtocolITO.setProtocolFinancingType(BCnProtocolFinancingType.CASH_PROTOCOL);
		newProtocolITO.setProtocolState(provideProtocolState());
		newProtocolITO.setResponsibleUserGroup(provideProtocolResponsibleUserGroup());
		newProtocolITO.setTcoCode(null);
		newProtocolITO.setCashCcbCode(null);
		newProtocolITO.setLeaserCcbCode(null);
		newProtocolITO.setSentToCustomer(false);
		newProtocolITO.setSigned(false);
		newProtocolITO.setComment(null);
		newProtocolITO.setInternalComment(null);
		newProtocolITO.setConfidential(false);
		newProtocolITO.setProtocolBenefitList(Collections.emptyList());
		newProtocolITO.setOpportunityId(null);

		BCiProtocolCreationResultOTO protocolCreationResultOTO = protocolFacade.createProtocol(newProtocolITO);
		return protocolCreationResultOTO;
	}

}
