package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelDiscountBasisType;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelItemOTO;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationCarModelDiscountBasisTypeModificationCommand}
 * </p>
 * <p>
 * Description: BCc Common Protocol Mass Modification Car Model Modification Command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 17.06.2024 11:46
 */
public class BCcProtocolMassModificationCarModelDiscountBasisTypeModificationCommand extends
		BCcProtocolMassModificationCarModelCommonModificationCommand {

	private final BCnProtocolMassModificationCarModelDiscountBasisType newDiscountBasisType;

	/**
	 * Constructs {@link BCcProtocolMassModificationCarModelDiscountBasisTypeModificationCommand}
	 *
	 * @param aCarModelCode car model code
	 * @param aNewDiscountBasisType basis type
	 */
	public BCcProtocolMassModificationCarModelDiscountBasisTypeModificationCommand(
			String aCarModelCode,
			BCnProtocolMassModificationCarModelDiscountBasisType aNewDiscountBasisType) {
		super(aCarModelCode);
		newDiscountBasisType = aNewDiscountBasisType;
	}

	@Override
	protected BCcCommonTransactionalProtocolMassOperationCommandResult execute(
			BCcCommonTransactionalProtocolMassOperationCommandResult aParam,
			BCiProtocolMassModificationCarModelItemOTO aProtocolMassModificationCarModelItemOTO) {

		BCiProtocolMassOperationFacade facade = BCsProtocolMassOperationWorkflowHelper.getProtocolMassOperationFacade();

		facade.modifyProtocolMassModificationCarModelDiscountBasisType(
				aParam.getProtocolMassOperationId(),
				aProtocolMassModificationCarModelItemOTO.getProtocolMassModificationCarModelId(),
				aParam.getTransactionId(),
				newDiscountBasisType);
		return new BCcCommonTransactionalProtocolMassOperationCommandResult(aParam.getProtocolMassOperationId(), aParam.getTransactionId());
	}
}
