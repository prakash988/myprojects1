package com.bcpraha.prj.sdsc.bl.facade.to.prize;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiPrizeItemOTO;

/**
 * <p>
 * Title: {@link BCiPrizeBrowseViewOTO}
 * </p>
 * <p>
 * Description: The prize browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 30.04.2019 13:05
 */
@PlTO
public interface BCiPrizeBrowseViewOTO extends BCiBaseDataListOTO<BCiPrizeItemOTO> {


	/* Action permissions */

	/**
	 * Indicates whether the prize list can be exported
	 *
	 * @return permission level for the prize list export
	 */
	BCnPermissionLevel getPrizeListExportPermissionLevel();

	/**
	 * Indicate whether the prize can be modified
	 *
	 * @return permission level for the prize modification
	 */
	BCnPermissionLevel getPrizeModificationPermissionLevel();

	/**
	 * Indicate whether the prize can be imported or not
	 *
	 * @return permission level for the prize import
	 */
	BCnPermissionLevel getPrizeImportPermissionLevel();

}
