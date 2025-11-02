package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import java.math.BigDecimal;

import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelItemOTO;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationCarModelDiscountModificationCommand}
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
public class BCcProtocolMassModificationCarModelDiscountModificationCommand
		extends BCcProtocolMassModificationCarModelCommonModificationCommand {

	private final BigDecimal newDiscount;

	/**
	 * Constructs {@link BCcProtocolMassModificationCarModelDiscountModificationCommand}
	 *
	 * @param aCarModelCode ...
	 * @param aNewDiscount ...
	 */
	public BCcProtocolMassModificationCarModelDiscountModificationCommand(String aCarModelCode, BigDecimal aNewDiscount) {
		super(aCarModelCode);
		newDiscount = aNewDiscount;
	}

	@Override
	protected BCcCommonTransactionalProtocolMassOperationCommandResult execute(
			BCcCommonTransactionalProtocolMassOperationCommandResult aParam,
			BCiProtocolMassModificationCarModelItemOTO aProtocolMassModificationCarModelItemOTO) {
		BCiProtocolMassOperationFacade facade = BCsProtocolMassOperationWorkflowHelper.getProtocolMassOperationFacade();

		facade.modifyProtocolMassModificationCarModelDiscount(
				aParam.getProtocolMassOperationId(),
				aProtocolMassModificationCarModelItemOTO.getProtocolMassModificationCarModelId(),
				aParam.getTransactionId(),
				newDiscount);

		return new BCcCommonTransactionalProtocolMassOperationCommandResult(aParam.getProtocolMassOperationId(), aParam.getTransactionId());
	}
}
