package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnProtocolRequestModifiedDataType}
 * </p>
 * <p>
 * Description: Protocol request modified data type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.11.2022 14:44
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolRequestModifiedDataType {

	PROTOCOL_DATA,
	PROTOCOL_CAR_MODEL_DATA,
	PROFITABILITY_STUDY_DATA

}
