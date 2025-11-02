package com.bcpraha.prj.psafs.bl.facade.protocol.request.workflow;

import java.util.List;

import org.testng.Assert;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolRequestFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelItemGetCommand}
 * </p>
 * <p>
 * Description: Get item command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.01.2021 10:47
 */
public abstract class BCcProtocolRequestCarModelItemGetCommand
		extends BCcWorkflowStepCommand<BCcDataId, BCiProtocolRequestCarModelItemOTO> {

	abstract String getCarModelCode();

	@Override
	public BCiProtocolRequestCarModelItemOTO execute(BCcDataId aProtocolRequestId) {
		BCiProtocolRequestFacade protocolRequestFacade = BCsProtocolRequestWorkflowHelper.getProtocolRequestFacade();
		String carModelCode = getCarModelCode();

		BCiProtocolRequestCarModelBrowseViewOTO protocolRequestCarModelBrowseViewOTO = protocolRequestFacade.getProtocolRequestCarModelBrowseView(
				aProtocolRequestId,
				BCsFilterUtils.createFilter());

		List<BCiProtocolRequestCarModelItemOTO> protocolRequestCarModelList = protocolRequestCarModelBrowseViewOTO.getData();

		BCiProtocolRequestCarModelItemOTO protocolRequestCarModelItemOTO = protocolRequestCarModelList.stream()
				.filter(e -> BCsObjectUtils.objectsEqual(e.getCarModelCode(), carModelCode))
				.findFirst()
				.orElse(null);

		Assert.assertNotNull(protocolRequestCarModelItemOTO);

		return protocolRequestCarModelItemOTO;
	}

}
