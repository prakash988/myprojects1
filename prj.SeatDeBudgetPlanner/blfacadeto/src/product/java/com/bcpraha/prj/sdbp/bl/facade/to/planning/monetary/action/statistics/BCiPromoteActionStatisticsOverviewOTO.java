package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPromoteActionStatisticsOverviewOTO}
 * </p>
 * <p>
 * Description: promote action statistics overview
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 03.04.2023 12:17
 */
@PlTO
public interface BCiPromoteActionStatisticsOverviewOTO extends BCiOutputDataObject {

	/**
	 * @return the overdraft amount data
	 */
	@Valid
	@NotNull
	BCiPromoteActionStatisticsOverviewGroupItemOTO getOverdraftAmount();

	/**
	 * @return the underdraft amount data
	 */
	@Valid
	@NotNull
	BCiPromoteActionStatisticsOverviewGroupItemOTO getUnderdraftAmount();

	/**
	 * @return the overdraft volume data
	 */
	@Valid
	@NotNull
	BCiPromoteActionStatisticsOverviewGroupItemOTO getOverdraftVolume();

	/**
	 * @return the underdraft volume data
	 */
	@Valid
	@NotNull
	BCiPromoteActionStatisticsOverviewGroupItemOTO getUnderdraftVolume();

}
