package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnPromoteActionGridViewType;

/**
 * <p>
 * Title: {@link BCiPromoteActionStatisticsOverviewItemOTO}
 * </p>
 * <p>
 * Description: The promote action statistics overview item OTO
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
public interface BCiPromoteActionStatisticsOverviewItemOTO extends BCiOutputDataObject {

	/**
	 * Gets number of promote actions
	 * 
	 * @return number of promote actions
	 */
	@NotNull
	Integer getPromoteActionCount();

	/**
	 * Gets type of the grid view
	 * 
	 * @return type of the grid view
	 */
	@NotNull
	BCnPromoteActionGridViewType getPromoteActionGridViewType();

	/**
	 * Gets view promote action list permission level
	 *
	 * @return view promote action list permission level
	 */
	BCnPermissionLevel getViewPromoteActionListPermissionLevel();

}
