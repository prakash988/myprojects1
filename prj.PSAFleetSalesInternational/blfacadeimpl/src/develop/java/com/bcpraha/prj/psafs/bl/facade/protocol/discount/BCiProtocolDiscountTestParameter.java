package com.bcpraha.prj.psafs.bl.facade.protocol.discount;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiProtocolDiscountTestParameter}
 * </p>
 * <p>
 * Description: protocol discount test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/19/2020 3:10 AM
 */
public interface BCiProtocolDiscountTestParameter extends BCiExpectedExceptionsProvider<BCiProtocolDiscountExpectedExceptions> {

	/**
	 * @return the protocol identifier
	 */
	BCcDataId getProtocolId();

}
