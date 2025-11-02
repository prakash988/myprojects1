package com.bcpraha.prj.psafs.bl.facade.to.car;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarBonusApplicationGridViewType;

/**
 * <p>
 * Title: {@link BCiCarBonusApplicationOverviewItemOTO}
 * </p>
 * <p>
 * Description: The car bonus application state item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 22. 3. 2018 12:26:24
 * @version $Rev$
 */
@PlTO
public interface BCiCarBonusApplicationOverviewItemOTO extends BCiOutputDataObject {

	/**
	 * @return the number of car bonus applications
	 */
	Integer getCount();

	/**
	 * @return the type of the car grid view
	 */
	BCnCarBonusApplicationGridViewType getCarBonusApplicationGridViewType();

	/* Activity permissions */

	/**
	 * @return permission level for accessing the car bonus application list
	 */
	BCnPermissionLevel getViewCarBonusApplicationListPermissionLevel();

}
