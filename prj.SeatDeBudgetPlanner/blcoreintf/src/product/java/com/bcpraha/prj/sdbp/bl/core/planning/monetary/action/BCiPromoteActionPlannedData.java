package com.bcpraha.prj.sdbp.bl.core.planning.monetary.action;

import java.math.BigDecimal;

/**
 * <p>
 * Title: {@link BCiPromoteActionPlannedData}
 * </p>
 * <p>
 * Description: Promote Action Planned Data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 2/28/2020 12:52 PM
 */
public interface BCiPromoteActionPlannedData {

	/**
	 * @return planned volume value
	 */
	Integer getPlannedVolumeValue();

	/**
	 * @return planned budget
	 */
	BigDecimal getPlannedBudget();

	/**
	 * @return planned budget per car
	 */
	BigDecimal getPlannedBudgetPerCar();

}
