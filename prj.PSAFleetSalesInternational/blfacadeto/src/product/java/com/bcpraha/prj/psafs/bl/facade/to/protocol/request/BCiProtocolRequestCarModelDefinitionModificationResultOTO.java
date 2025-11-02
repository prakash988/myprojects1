package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolRequestCarModelDefinitionModificationResultOTO}
 * </p>
 * <p>
 * Description: Protocol request car model definition modification result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.03.2021 9:29
 */
@PlTO
public interface BCiProtocolRequestCarModelDefinitionModificationResultOTO extends BCiProtocolRequestCarModelModificationResultOTO {

	/**
	 * @return is success
	 */
	boolean isSuccess();

	/**
	 * @return is car model definition reduced
	 */
	boolean isCarModelDefinitionReduced();

}
