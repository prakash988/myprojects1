package com.bcpraha.prj.sdbp.bl.common.planning;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnPlanningSheetType}
 * </p>
 * <p>
 * Description: Planning sheet type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/30/2019 5:20 PM
 */
@PlEnum(generateConstants = true)
public enum BCnPlanningSheetType {

	VOLUME,
	POTENTIAL_VOLUME,
	STOCK_BALANCING,
	SALES_SUPPORT

}
