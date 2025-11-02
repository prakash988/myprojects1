package com.bcpraha.prj.psafs.bl.facade.protocol.request.workflow;

import org.testng.Assert;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolRequestFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentItemOTO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelVersionAssignmentDetailGettingCommand}
 * </p>
 * <p>
 * Description: protocol request car model version assignment detail getting command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10.05.2022 10:56
 */
public abstract class BCcProtocolRequestCarModelVersionAssignmentDetailGettingCommand extends
		BCcWorkflowStepCommand<BCiProtocolRequestCarModelItemOTO, BCiProtocolRequestCarModelVersionWorkflowResult> {

	abstract BCcDataId getCarModelVersionId();

	@Override
	public BCiProtocolRequestCarModelVersionWorkflowResult execute(BCiProtocolRequestCarModelItemOTO aProtocolRequestCarModelItemOTO) {

		BCcDataId carModelVersionId = getCarModelVersionId();
		BCiProtocolRequestFacade protocolRequestFacade = BCsProtocolRequestWorkflowHelper.getProtocolRequestFacade();
		BCcDataId protocolRequestCarModelId = aProtocolRequestCarModelItemOTO.getProtocolRequestCarModelId();

		BCiCarModelVersionAssignmentDetailOTO protocolRequestCarModelVersionAssignmentDetail = protocolRequestFacade.getProtocolRequestCarModelVersionAssignmentDetail(
				protocolRequestCarModelId);

		Assert.assertNotNull(protocolRequestCarModelVersionAssignmentDetail);

		BCigdDataFilterITO<?> emptyFilter = BCsFilterUtils.createFilter();

		BCiCarModelVersionAssignmentBrowseViewOTO protocolRequestCarModelVersionBrowseView = protocolRequestFacade.getProtocolRequestCarModelVersionBrowseView(
				protocolRequestCarModelId,
				protocolRequestCarModelVersionAssignmentDetail.getCarModelVersionAssignmentTransactionId(),
				emptyFilter);

		Assert.assertFalse(protocolRequestCarModelVersionBrowseView.getData().isEmpty());

		BCiCarModelVersionAssignmentItemOTO carModelVersionAssignmentItemOTO = protocolRequestCarModelVersionBrowseView.getData().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(e.getCarModelVersionId(), carModelVersionId))
				.findFirst()
				.orElse(null);

		Assert.assertNotNull(carModelVersionAssignmentItemOTO);

		BCcProtocolRequestCarModelVersionWorkflowResult protocolRequestCarModelVersionWorkflowResult = new BCcProtocolRequestCarModelVersionWorkflowResult(
				aProtocolRequestCarModelItemOTO.getProtocolRequestId(),
				protocolRequestCarModelId,
				carModelVersionAssignmentItemOTO.getCarModelVersionId(),
				protocolRequestCarModelVersionAssignmentDetail.getCarModelVersionAssignmentTransactionId(),
				carModelVersionAssignmentItemOTO.getChangeTimestamp(),
				aProtocolRequestCarModelItemOTO.getChangeTimestamp());
		return protocolRequestCarModelVersionWorkflowResult;
	}
}