package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolRequestCarModelStateSwitchingResultOTO}
 * </p>
 * <p>
 * Description: Protocol request car model state switching result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.11.2022 15:55
 */
@PlTO
public interface BCiProtocolRequestCarModelStateSwitchingResultOTO extends BCiOutputDataObject {

	/**
	 * @return is success
	 */
	boolean isSuccess();

	/**
	 * @return modification result
	 */
	@Valid
	BCiProtocolRequestCarModelModificationResultOTO getModificationResult();

}
