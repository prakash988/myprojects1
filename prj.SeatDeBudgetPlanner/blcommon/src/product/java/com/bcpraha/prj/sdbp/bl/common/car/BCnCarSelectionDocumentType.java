package com.bcpraha.prj.sdbp.bl.common.car;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnCarSelectionDocumentType}
 * </p>
 * <p>
 * Description: Car Selection Document Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 24.01.2022 11:31
 */
@PlEnum(generateConstants = true)
public enum BCnCarSelectionDocumentType {
	VIN,
	COMMISSION_NUMBER_AND_YEAR
}
