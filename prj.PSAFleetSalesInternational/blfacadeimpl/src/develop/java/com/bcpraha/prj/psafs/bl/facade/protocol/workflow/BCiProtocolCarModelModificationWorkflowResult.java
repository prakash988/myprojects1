package com.bcpraha.prj.psafs.bl.facade.protocol.workflow;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelModificationResultOTO;

/**
 * <p>
 * Title: {@link BCiProtocolCarModelModificationWorkflowResult}
 * </p>
 * <p>
 * Description: protocol car model modification workflow result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/18/2020 4:00 PM
 */
public interface BCiProtocolCarModelModificationWorkflowResult {

	/**
	 * @return protocol car model modification result OTO
	 */
	BCiProtocolCarModelModificationResultOTO getProtocolCarModelModificationResultOTO();

	/**
	 * @return transaction id
	 */
	BCcDataId getTransactionId();
}
