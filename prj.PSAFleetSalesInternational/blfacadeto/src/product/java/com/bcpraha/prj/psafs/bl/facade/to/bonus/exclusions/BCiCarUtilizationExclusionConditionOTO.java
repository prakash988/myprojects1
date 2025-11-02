package com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;

/**
 * <p>
 * Title: {@link BCiCarUtilizationExclusionConditionOTO}
 * </p>
 * <p>
 * Description: Car utilization exclusion condition OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.08.2021 16:02
 */
@PlTO
public interface BCiCarUtilizationExclusionConditionOTO extends BCiBonusExclusionConditionOTO {

	/*
	 * There are no @Nullable annotations because of the client needs
	 */

	/**
	 * @return car utilization type
	 */
	BCnCarUtilizationType getCarUtilizationType();

}
