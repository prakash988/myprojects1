package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import java.util.List;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiSkippableMessageOTO;

/**
 * <p>
 * Title: {@link BCiProtocolMassOperationExecutionResultOTO}
 * </p>
 * <p>
 * Description: Protocol mass operation execution result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.06.2023 12:48
 */
@PlTO
public interface BCiProtocolMassOperationExecutionResultOTO extends BCiModificationResultOTO {

	/**
	 * @return is force execution possible
	 */
	@Deprecated
	boolean isForceExecutionPossible();

	/**
	 * @return skippable message list
	 */
	List<BCiSkippableMessageOTO> getSkippableMessageList();

}
