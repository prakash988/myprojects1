package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import java.util.List;
import java.util.stream.Collectors;

import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolModificationDescriptorItemOTO;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;

/**
 * <p>
 * Title: {@link BCcCalculateProtocolMassModificationDataConsistencyStateCommand}
 * </p>
 * <p>
 * Description: Calculate Protocol Mass Modification Data Consistency State Command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 24.06.2024 15:16
 */
public class BCcCalculateProtocolMassModificationDataConsistencyStateCommand extends
		BCcWorkflowStepCommand<BCiCommonTransactionalProtocolMassOperationCommandResult, BCiCommonTransactionalProtocolMassOperationCommandResult> {

	@Override
	public BCiCommonTransactionalProtocolMassOperationCommandResult execute(BCiCommonTransactionalProtocolMassOperationCommandResult aParam) {
		BCiProtocolMassOperationFacade facade = BCsProtocolMassOperationWorkflowHelper.getProtocolMassOperationFacade();

		BCiProtocolDAO protocolDAO = BCsProtocolMassOperationWorkflowHelper.getDaoManager().getProtocolDAO();
		List<BCiProtocolModificationDescriptorItemOTO> a = protocolDAO.getProtocolModificationDescriptorItemList(aParam.getProtocolMassOperationId(), null, BCsFilterUtils.createFilter());

		facade.calculateProtocolMassModificationDataConsistencyState(aParam.getProtocolMassOperationId(), a.stream().map(
				BCiProtocolModificationDescriptorItemOTO::getProtocolModificationDescriptorId).collect(
				Collectors.toList()));

		return aParam;
	}
}
