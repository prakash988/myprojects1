package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassOperationITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationAddLeasersDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationProtocolUpdateDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationProtocolValidityUpdateDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassOperationITO;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationModificationCommand}
 * </p>
 * <p>
 * Description: BCcProtocolMassModificationModificationCommand
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 12.06.2024 12:45
 */
public class BCcProtocolMassModificationModificationCommand
		extends BCcWorkflowStepCommand<BCiProtocolMassOperationDetailOTO, BCiCommonTransactionalProtocolMassOperationCommandResult> {

	@Override
	public BCiCommonTransactionalProtocolMassOperationCommandResult execute(BCiProtocolMassOperationDetailOTO aParam) {

		BCiProtocolMassOperationITO modificationITO = resolveModificationITO(aParam);

		BCiProtocolMassOperationFacade protocolMassOperationFacade = BCsProtocolMassOperationWorkflowHelper.getProtocolMassOperationFacade();

		BCiProtocolMassOperationModificationResultOTO result = protocolMassOperationFacade.modifyProtocolMassOperation(modificationITO);

		return new BCcCommonTransactionalProtocolMassOperationCommandResult(
				result.getDetail().getProtocolMassOperationId(),
				null);
	}

	private BCiProtocolMassOperationITO resolveModificationITO(BCiProtocolMassOperationDetailOTO aProtocolMassModificationDetailOTO) {
		BCigdProtocolMassOperationITO resultITO = new BCcgdProtocolMassOperationITO();
		resultITO.setProtocolMassOperationId(aProtocolMassModificationDetailOTO.getProtocolMassOperationId());
		resultITO.setChangeTimestamp(aProtocolMassModificationDetailOTO.getChangeTimestamp());
		resultITO.setOperationName(aProtocolMassModificationDetailOTO.getOperationName());
		resultITO.setProtocolUpdateData(BCsCommonUtils.coalesce(getProtocolMassModificationProtocolUpdateDataITO(aProtocolMassModificationDetailOTO), BCsProtocolMassOperationWorkflowHelper.convertToITO(aProtocolMassModificationDetailOTO.getProtocolUpdateData())));
		resultITO.setProtocolValidityUpdateData(BCsCommonUtils.coalesce(getProtocolMassModificationProtocolValidityUpdateDataITO(aProtocolMassModificationDetailOTO), BCsProtocolMassOperationWorkflowHelper.convertToITO(aProtocolMassModificationDetailOTO.getProtocolValidityUpdateData())));
		resultITO.setAddLeasersData(BCsCommonUtils.coalesce(getProtocolMassModificationAddLeasersDataITO(aProtocolMassModificationDetailOTO), BCsProtocolMassOperationWorkflowHelper.convertToITO(aProtocolMassModificationDetailOTO.getAddLeasersData())));

		return resultITO;
	}

	/**
	 * Return changed ITO, or null for no change
	 * @param aParam ...
	 * @return changed ITO, or null for no change
	 */
	public BCiProtocolMassModificationProtocolUpdateDataITO getProtocolMassModificationProtocolUpdateDataITO(BCiProtocolMassOperationDetailOTO aParam) {
		return null;
	}

	/**
	 * Return changed ITO, or null for no change
	 * @param aParam ...
	 * @return changed ITO, or null for no change
	 */
	public BCiProtocolMassModificationProtocolValidityUpdateDataITO getProtocolMassModificationProtocolValidityUpdateDataITO(
			BCiProtocolMassOperationDetailOTO aParam) {
		return null;
	}

	/**
	 * Return changed ITO, or null for no change
	 * @param aParam ...
	 * @return changed ITO, or null for no change
	 */
	public BCiProtocolMassModificationAddLeasersDataITO getProtocolMassModificationAddLeasersDataITO(BCiProtocolMassOperationDetailOTO aParam) {
		return null;
	}

}
