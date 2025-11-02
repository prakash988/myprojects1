package com.bcpraha.prj.sdsc.bl.facade.to.prize;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiNewPrizeItemOTO;

/**
 * <p>
 * Title: {@link BCiNewPrizeBrowseViewOTO}
 * </p>
 * <p>
 * Description: The new prize browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 30.04.2019 9:28
 */
@PlTO
public interface BCiNewPrizeBrowseViewOTO extends BCiBaseDataListOTO<BCiNewPrizeItemOTO> {

	/**
	 * @return the selected year
	 */
	Integer getSelectedYear();


	/* Action permissions */

	/**
	 * Indicates whether the new prize list can be exported
	 *
	 * @return permission level for the new prize list export
	 */
	BCnPermissionLevel getNewPrizeListExportPermissionLevel();

	/**
	 * Indicates whether the prize acceptance can be decided
	 *
	 * @return permission level for the prize acceptance can be decided
	 */
	BCnPermissionLevel getPrizeAcceptanceDecidingPermissionLevel();

}
