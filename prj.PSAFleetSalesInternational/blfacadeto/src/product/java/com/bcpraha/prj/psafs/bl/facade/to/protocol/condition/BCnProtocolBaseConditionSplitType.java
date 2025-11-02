package com.bcpraha.prj.psafs.bl.facade.to.protocol.condition;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnProtocolBaseConditionSplitType}
 * </p>
 * <p>
 * Description: Protocol base condition split type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.12.2022 9:27
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolBaseConditionSplitType {

	BASE_DATA_ONLY,
	COPY_PROTOCOL_BASE_CAR_MODEL_CONDITIONS,
	COPY_ALL_CONDITIONS

}
