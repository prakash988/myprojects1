package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;

/**
 * <p>
 * Title: {@link BCiProtocolMassOperationExecutionITO}
 * </p>
 * <p>
 * Description: Protocol mass operation execution data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.06.2024 15:46
 */
@PlTO
public interface BCiProtocolMassOperationExecutionITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * @return protocol mass operation id
	 */
	@NotNull
	BCcDataId getProtocolMassOperationId();

	/**
	 * @return execution mode
	 */
	@NotNull
	BCnProtocolMassOperationExecutionMode getExecutionMode();

}
