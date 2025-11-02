package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;

/**
 * <p>
 * Title: {@link BCiProtocolRequestAssignmentModificationResultOTO}
 * </p>
 * <p>
 * Description: Protocol request assignment modification result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.01.2021 11:46
 */
@PlTO
public interface BCiProtocolRequestAssignmentModificationResultOTO extends BCiModificationResultOTO {

	/**
	 * Gets protocol id.
	 *
	 * @return the protocol id
	 */
	BCcDataId getProtocolId();

	/**
	 * Gets protocol request id.
	 *
	 * @return the protocol request id
	 */
	BCcDataId getProtocolRequestId();

}
