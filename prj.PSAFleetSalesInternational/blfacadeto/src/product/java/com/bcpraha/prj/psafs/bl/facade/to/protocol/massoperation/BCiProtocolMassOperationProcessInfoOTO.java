package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationProcessType;

/**
 * <p>
 * Title: {@link BCiProtocolMassOperationProcessInfoOTO}
 * </p>
 * <p>
 * Description: Protocol mass operation process info
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.05.2024 14:37
 */
@PlTO
public interface BCiProtocolMassOperationProcessInfoOTO extends BCiOutputDataObject {

	/**
	 * @return process type
	 */
	BCnProtocolMassOperationProcessType getProcessType();

	/**
	 * @return processed record count
	 */
	Integer getInProcessDescriptorCount();

	/**
	 * @return total record count
	 */
	Integer getTotalDescriptorCount();

}
