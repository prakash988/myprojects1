package com.bcpraha.prj.sdsc.bl.facade.to.prize;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiRefusedPrizeItemOTO;

/**
 * <p>
 * Title: {@link BCiRefusedPrizeBrowseViewOTO}
 * </p>
 * <p>
 * Description: The refused prize browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 30.04.2019 10:39
 */
@PlTO
public interface BCiRefusedPrizeBrowseViewOTO extends BCiBaseDataListOTO<BCiRefusedPrizeItemOTO> {

	/**
	 * @return the selected year
	 */
	Integer getSelectedYear();


	/* Action permissions */

	/**
	 * Indicates whether the refused prize list can be exported
	 *
	 * @return permission level for the refused prize list export
	 */
	BCnPermissionLevel getRefusedPrizeListExportPermissionLevel();

}
