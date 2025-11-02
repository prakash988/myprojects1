package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.statistics;

import com.bcpraha.prj.sdbp.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcPromoteActionStatisticsFacadeTestParameter}
 * </p>
 * <p>
 * Description: Promote action statistics facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/10/2020 10:03 AM
 */
public class BCcPromoteActionStatisticsFacadeTestParameter extends BCcCommonTestParameter
		implements BCiPromoteActionStatisticsFacadeTestParameter {

	private final BCiPromoteActionStatisticsTestParameter promoteActionStatisticsTestParameter;
	/**
	 * Constructs {@link BCcCommonTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aPromoteActionStatisticsTestParameter promote action statistics test parameter
	 */
	public BCcPromoteActionStatisticsFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiPromoteActionStatisticsTestParameter aPromoteActionStatisticsTestParameter) {
		super(aUserTestParameter);
		promoteActionStatisticsTestParameter = aPromoteActionStatisticsTestParameter;
	}

	@Override
	public BCiPromoteActionStatisticsTestParameter getPromoteActionStatisticsTestParameter() {
		return promoteActionStatisticsTestParameter;
	}

}
