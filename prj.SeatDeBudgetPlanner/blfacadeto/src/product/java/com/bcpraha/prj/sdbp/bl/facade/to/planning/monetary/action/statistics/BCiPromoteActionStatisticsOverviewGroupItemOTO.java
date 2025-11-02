package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPromoteActionStatisticsOverviewGroupItemOTO}
 * </p>
 * <p>
 * Description: The promote action statistics overview group item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 7.2.2013 13:50:25
 * @version $Rev$
 */
@PlTO
public interface BCiPromoteActionStatisticsOverviewGroupItemOTO extends BCiOutputDataObject {

	/**
	 * @return the data related to the "yellow" traffic light warning
	 */
	@Valid
	@NotNull
	BCiPromoteActionStatisticsOverviewItemOTO getYellowWarningItem();

	/**
	 * @return the data related to the "red" traffic light warning
	 */
	@Valid
	@NotNull
	BCiPromoteActionStatisticsOverviewItemOTO getRedWarningItem();

}
