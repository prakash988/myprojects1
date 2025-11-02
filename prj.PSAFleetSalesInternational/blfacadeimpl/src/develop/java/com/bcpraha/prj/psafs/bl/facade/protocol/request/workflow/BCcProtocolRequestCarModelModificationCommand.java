package com.bcpraha.prj.psafs.bl.facade.protocol.request.workflow;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolRequestFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelModificationResultOTO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelModificationCommand}
 * </p>
 * <p>
 * Description: protocol request car model modification command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12/1/2020 9:29 PM
 */
public abstract class BCcProtocolRequestCarModelModificationCommand
		extends BCcWorkflowStepCommand<BCiProtocolRequestCarModelItemOTO, BCiProtocolRequestCarModelItemOTO> {

	/**
	 * Constructs {@link BCcProtocolRequestCarModelModificationCommand}
	 */
	public BCcProtocolRequestCarModelModificationCommand() {
		super();
	}

	/**
	 * @param aCarModelITO car model ITO
	 */
	public abstract void modifyCarModel(BCigdCarModelITO aCarModelITO);

	@Override
	public BCiProtocolRequestCarModelItemOTO execute(BCiProtocolRequestCarModelItemOTO aProtocolRequestCarModelItemOTO) {

		BCiProtocolRequestFacade protocolRequestFacade = BCsProtocolRequestWorkflowHelper.getProtocolRequestFacade();

		BCcDataId protocolRequestCarModelId = aProtocolRequestCarModelItemOTO.getProtocolRequestCarModelId();
		Long changeTimestamp = aProtocolRequestCarModelItemOTO.getChangeTimestamp();

		BCiCarModelDetailOTO carModelDetailOTO = protocolRequestFacade.getCarModelDetail(protocolRequestCarModelId);

		BCigdCarModelITO carModelITO = BCsProtocolRequestWorkflowHelper.createCarModelITO(
				carModelDetailOTO,
				BCsFacadeTestUtils.createExternalCarLineId(2L),
				"test car model name",
				"VP");

		modifyCarModel(carModelITO);

		BCigdDataFilterITO<?> emptyFilter = BCsFilterUtils.createFilter();

		BCiProtocolRequestCarModelModificationResultOTO carModel = protocolRequestFacade.modifyCarModel(
				protocolRequestCarModelId,
				changeTimestamp,
				carModelITO,
				changeTimestamp,
				emptyFilter,
				true);

		return carModel.getCurrentProtocolRequestCarModelItem();
	}
}
