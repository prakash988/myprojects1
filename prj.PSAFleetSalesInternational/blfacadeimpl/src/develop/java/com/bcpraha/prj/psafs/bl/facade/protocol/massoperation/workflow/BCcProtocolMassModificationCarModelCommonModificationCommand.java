package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import java.util.Collections;
import java.util.List;

import org.testng.Assert;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelItemOTO;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationCarModelCommonModificationCommand}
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
public abstract class BCcProtocolMassModificationCarModelCommonModificationCommand extends
		BCcWorkflowStepCommand<BCcCommonTransactionalProtocolMassOperationCommandResult, BCcCommonTransactionalProtocolMassOperationCommandResult> {

	private final String carModelCode;

	/**
	 * Constructs {@link BCcProtocolMassModificationCarModelCommonModificationCommand}
	 */
	public BCcProtocolMassModificationCarModelCommonModificationCommand(String aCarModelCode) {
		carModelCode = aCarModelCode;
	}

	@Override
	public final BCcCommonTransactionalProtocolMassOperationCommandResult execute(BCcCommonTransactionalProtocolMassOperationCommandResult aParam) {
		BCiProtocolMassOperationFacade facade = BCsProtocolMassOperationWorkflowHelper.getProtocolMassOperationFacade();

		BCcFilterLogicalNode filteCondition = BCsFilterUtils.createAnd();
		filteCondition.getChildList().add(BCsFilterUtils.createCondition(
				BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ITEM_OTO.CAR_MODEL_CODE,
				BCnComparisonOperator.EQUALS,
				carModelCode));
		BCiDataFilterITO<String> dataFilterITO = BCsFilterUtils.createFilter(filteCondition, Collections.emptyList());

		BCiProtocolMassModificationCarModelBrowseViewOTO protocolMassModificationCarModelBrowseViewOTO = facade.getProtocolMassModificationCarModelBrowseView(
				aParam.getProtocolMassOperationId(),
				aParam.getTransactionId(),
				dataFilterITO);
		List<BCiProtocolMassModificationCarModelItemOTO> data = protocolMassModificationCarModelBrowseViewOTO.getData();
		Assert.assertEquals(data.size(), 1);

		BCiProtocolMassModificationCarModelItemOTO protocolMassModificationCarModelItemOTO = data.get(0);
		Assert.assertNotNull(protocolMassModificationCarModelItemOTO);

		return execute(aParam, protocolMassModificationCarModelItemOTO);
	}

	protected abstract BCcCommonTransactionalProtocolMassOperationCommandResult execute(
			BCcCommonTransactionalProtocolMassOperationCommandResult aParam,
			BCiProtocolMassModificationCarModelItemOTO aProtocolMassModificationCarModelItemOTO);
}
