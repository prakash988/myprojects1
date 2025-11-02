package com.bcpraha.prj.hdsm.bl.core.planer.fbcvfwplaner;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.planer.BCiPlanerToHelper;
import com.bcpraha.prj.hdsm.common.to.planer.fbcvfwplaner.browse.BCiFbcVfwPlanerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.fbcvfwplaner.browse.BCigdFbcVfwPlanerBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdFbcVfwPlanerReportOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiFbcVfwPlanerReportOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiLwPlanerReportOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiReportHaendlerOTO;

/**
 * <p>
 * Title: {@link BCiFbcVfwPlanerTOHelper}
 * </p>
 * <p>
 * Description: FBC planer TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 14.10.2021
 */
public interface BCiFbcVfwPlanerTOHelper extends BCiPlanerToHelper {
	/**
	 * Fills {@link BCigdFbcVfwPlanerBrowseViewOTO}
	 *
	 * @param aFbcPlanerBrowseViewOTO TO to fill
	 * @param aBrowseViewItemList List of haendler items
	 * @param aTotalCount total count
	 * @param aHaendlerListExportPermissionLevel permission level
	 * @param aPlanerManuallyRecalculationPermissionLevel report data recalculation permission level
	 * @return Filled TO
	 */
	/* LPTASK ladislav.nagy 22.06.2020 21:08  See comment of the last parameter - is it really report data recalculation ?? */
	BCigdFbcVfwPlanerBrowseViewOTO fillPlanerBrowseViewOTO(
			BCigdFbcVfwPlanerBrowseViewOTO aFbcPlanerBrowseViewOTO,
			List<BCiFbcVfwPlanerBrowseViewItemOTO> aBrowseViewItemList,
			Long aTotalCount,
			BCnPermissionLevel aHaendlerListExportPermissionLevel,
			BCnPermissionLevel aPlanerManuallyRecalculationPermissionLevel);

	/**
	 * Fill VFW-Planer Report OTO
	 *
	 * @param aFbcPlanerReportOTO {@link BCiFbcVfwPlanerReportOTO} to fill
	 * @param aJahr jahr for which is report calculated
	 * @param aCalculationDate date for which is calculation executed
	 * @param aReportHaendlerOTOList report haendler oto list
	 * @param aErstellt erstellt
	 * @param aDatenstand datestand
	 * @return Filled {@link BCiLwPlanerReportOTO}
	 */
	BCiFbcVfwPlanerReportOTO fillFbcPlanerReportOTO(
			BCcgdFbcVfwPlanerReportOTO aFbcPlanerReportOTO,
			Integer aJahr,
			Date aCalculationDate,
			List<BCiReportHaendlerOTO> aReportHaendlerOTOList,
			Date aErstellt,
			Date aDatenstand);
}
