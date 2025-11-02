package com.bcpraha.prj.psafs.bl.facade.protocol.request.workflow;

import org.testng.Assert;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolRequestFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentItemOTO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelOptionAssignmentDetailGettingCommand}
 * </p>
 * <p>
 * Description: protocol request car model option assignment detail getting command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10.05.2022 10:52
 */
public abstract class BCcProtocolRequestCarModelOptionAssignmentDetailGettingCommand extends
		BCcWorkflowStepCommand<BCiProtocolRequestCarModelItemOTO, BCiProtocolRequestCarModelOptionWorkflowResult> {

	abstract BCcDataId getCarModelOptionId();

	@Override
	public BCiProtocolRequestCarModelOptionWorkflowResult execute(BCiProtocolRequestCarModelItemOTO aProtocolRequestCarModelItemOTO) {

		BCcDataId carModelOptionId = getCarModelOptionId();
		BCiProtocolRequestFacade protocolRequestFacade = BCsProtocolRequestWorkflowHelper.getProtocolRequestFacade();
		BCcDataId protocolRequestCarModelId = aProtocolRequestCarModelItemOTO.getProtocolRequestCarModelId();

		BCiCarModelOptionAssignmentDetailOTO protocolRequestCarModelOptionAssignmentDetail = protocolRequestFacade.getProtocolRequestCarModelOptionAssignmentDetail(
				protocolRequestCarModelId);

		Assert.assertNotNull(protocolRequestCarModelOptionAssignmentDetail);

		BCigdDataFilterITO<?> emptyFilter = BCsFilterUtils.createFilter();

		BCiCarModelOptionAssignmentBrowseViewOTO protocolRequestCarModelOptionBrowseView = protocolRequestFacade.getProtocolRequestCarModelOptionBrowseView(
				protocolRequestCarModelId,
				protocolRequestCarModelOptionAssignmentDetail.getCarModelOptionAssignmentTransactionId(),
				emptyFilter);

		Assert.assertFalse(protocolRequestCarModelOptionBrowseView.getData().isEmpty());

		BCiCarModelOptionAssignmentItemOTO carModelOptionAssignmentItemOTO = protocolRequestCarModelOptionBrowseView.getData().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(e.getCarModelOptionId(), carModelOptionId))
				.findFirst()
				.orElse(null);

		Assert.assertNotNull(carModelOptionAssignmentItemOTO);

		BCcProtocolRequestCarModelOptionWorkflowResult protocolRequestCarModelOptionWorkflowResult = new BCcProtocolRequestCarModelOptionWorkflowResult(
				aProtocolRequestCarModelItemOTO.getProtocolRequestId(),
				protocolRequestCarModelId,
				carModelOptionAssignmentItemOTO.getCarModelOptionId(),
				protocolRequestCarModelOptionAssignmentDetail.getCarModelOptionAssignmentTransactionId(),
				carModelOptionAssignmentItemOTO.getChangeTimestamp(),
				aProtocolRequestCarModelItemOTO.getChangeTimestamp());
		return protocolRequestCarModelOptionWorkflowResult;
	}
}