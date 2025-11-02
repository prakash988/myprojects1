package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import java.util.List;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;

/**
 * <p>
 * Title: {@link BCiProtocolMassOperationExecutionDataOTO}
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
public interface BCiProtocolMassOperationExecutionDataOTO extends BCiOutputDataObject, BCiVersionable {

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

	/**
	 * @return available/enabled execution mode list
	 */
	List<BCnProtocolMassOperationExecutionMode> getAvailableExecutionModeList();

}
