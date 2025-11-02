package com.bcpraha.prj.psafs.pl.to.exception;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnExceptionCustomMessageType}
 * </p>
 * <p>
 * Description: Exception custom message type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.03.2021 14:02
 */
@PlEnum(generateConstants = true)
public enum BCnExceptionCustomMessageType {
	CAR_MODEL_OVERLAPPING,
	CAR_MODEL_SET_OVERLAPPING,
	PROTOCOL_RELEASING
}
