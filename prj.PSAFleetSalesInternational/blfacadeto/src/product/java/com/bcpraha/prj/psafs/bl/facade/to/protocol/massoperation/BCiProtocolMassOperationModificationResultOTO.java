package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolMassOperationModificationResultOTO}
 * </p>
 * <p>
 * Description: Protocol mass modification result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.05.2024 15:22
 */
@PlTO
public interface BCiProtocolMassOperationModificationResultOTO extends BCiOutputDataObject {

	/**
	 * @return detail
	 */
	@Valid
	BCiProtocolMassOperationDetailOTO getDetail();

	/**
	 * @return action permissions data
	 */
	@Valid
	BCiProtocolMassOperationActionPermissionsOTO getActionPermissions();

}
