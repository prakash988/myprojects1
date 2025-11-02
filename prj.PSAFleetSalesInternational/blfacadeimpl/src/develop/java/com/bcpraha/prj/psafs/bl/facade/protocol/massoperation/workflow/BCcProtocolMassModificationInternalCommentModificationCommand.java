package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationInternalCommentITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationInternalCommentDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationInternalCommentITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassModificationInternalCommentITO;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationInternalCommentModificationCommand}
 * </p>
 * <p>
 * Description: BCcProtocolMassModificationInternalCommentModificationCommand
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 20.06.2024 12:04
 */
public class BCcProtocolMassModificationInternalCommentModificationCommand extends BCcWorkflowStepCommand<BCiCommonTransactionalProtocolMassOperationCommandResult, BCiCommonTransactionalProtocolMassOperationCommandResult> {

	private final String internalComment;

	/**
	 * Constructs {@link BCcProtocolMassModificationInternalCommentModificationCommand}
	 *
	 * @param aInternalComment value to change internal comment to, or null if no change is desired
	 */
	public BCcProtocolMassModificationInternalCommentModificationCommand(String aInternalComment) {
		internalComment = aInternalComment;
	}

	@Override
	public BCiCommonTransactionalProtocolMassOperationCommandResult execute(BCiCommonTransactionalProtocolMassOperationCommandResult aParam) {

		BCiProtocolMassOperationFacade facade = BCsProtocolMassOperationWorkflowHelper.getProtocolMassOperationFacade();

		BCiProtocolMassModificationInternalCommentDataOTO commentData = facade.getProtocolMassModificationInternalCommentData(aParam.getProtocolMassOperationId());

		facade.modifyProtocolMassModificationInternalComment(resolveCommentModificationITO(commentData));

		return aParam;
	}

	private BCiProtocolMassModificationInternalCommentITO resolveCommentModificationITO (BCiProtocolMassModificationInternalCommentDataOTO aData){

		BCigdProtocolMassModificationInternalCommentITO ito = new BCcgdProtocolMassModificationInternalCommentITO();

		ito.setInternalComment(BCsCommonUtils.coalesce(internalComment, aData.getInternalComment()));
		ito.setProtocolMassOperationId(aData.getProtocolMassOperationId());
		ito.setChangeTimestamp(aData.getChangeTimestamp());

		return ito;
	}

}
