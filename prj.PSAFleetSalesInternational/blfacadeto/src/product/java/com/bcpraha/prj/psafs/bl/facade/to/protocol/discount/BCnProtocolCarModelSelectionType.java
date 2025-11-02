package com.bcpraha.prj.psafs.bl.facade.to.protocol.discount;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnProtocolCarModelSelectionType}
 * </p>
 * <p>
 * Description: The protocol car model selection type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 08.11.2020 23:52
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolCarModelSelectionType {

	/* Specific car models: LCDV | car model name */
	SPECIFIC,

	/* Specific car models: car model name | default discount | valid since | valid until */
	MANUAL
}
