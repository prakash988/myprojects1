package com.bcpraha.prj.hdsm.bl.core.haendler;

import java.util.List;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerShortInfoOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCigdHaendlerBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCigdHaendlerShortInfoOTO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;

/**
 * <p>
 * Title: {@link BCiHaendlerTOHelper}
 * </p>
 * <p>
 * Description: Haendler TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 03.12.2019 14:58:16
 */
public interface BCiHaendlerTOHelper {

	/**
	 * Fill {@link BCiHaendlerShortInfoOTO}
	 *
	 * @param aHaendlerShortInfo object to fill
	 * @param aHaendlerEO haendler EO
	 * @return filled object
	 */
	BCiHaendlerShortInfoOTO fillHaendlerShortList(BCigdHaendlerShortInfoOTO aHaendlerShortInfo, BCcHaendlerEO aHaendlerEO);

	/**
	 * @param aHaendlerBrowseViewOTO objet to fill
	 * @param aHaendlerDataList list of haendlers
	 * @param aHaendlerItemCount count of haendlers
	 * @param aHaendlerListExportPermissionLevel permission
	 * @return filled object
	 */
	BCigdHaendlerBrowseViewOTO fillHaendlerBrowseViewOTO(
			BCigdHaendlerBrowseViewOTO aHaendlerBrowseViewOTO,
			List<BCiHaendlerBrowseViewItemOTO> aHaendlerDataList,
			Long aHaendlerItemCount,
			//BCnPermissionLevel aHaendlerCreationPermissionLevel,
			BCnPermissionLevel aHaendlerListExportPermissionLevel);
}
