package com.bcpraha.prj.hdsm.bl.core.planer.vfwplaner;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.planer.BCiPlanerToHelper;
import com.bcpraha.prj.hdsm.common.to.planer.lwplaner.browse.BCigdLwPlanerBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdVfwPlanerReportOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiLwPlanerReportOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiReportHaendlerOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiVfwPlanerReportOTO;
import com.bcpraha.prj.hdsm.common.to.planer.vfwplaner.browse.BCiVfwPlanerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.vfwplaner.browse.BCigdVfwPlanerBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCiVfwPlanerTOHelper}
 * </p>
 * <p>
 * Description: VFW planer TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 03.12.2019 16:35:34
 */
public interface BCiVfwPlanerTOHelper  extends BCiPlanerToHelper {
	/**
	 * Fills {@link BCigdLwPlanerBrowseViewOTO}
	 *
	 * @param aVfwPlanerBrowseViewOTO TO to fill
	 * @param aBrowseViewItemList List of haendler items
	 * @param aTotalCount total count
	 * @param aHaendlerListExportPermissionLevel permission level
	 * @param aPlanerManuallyRecalculationPermissionLevel report data recalculation permission level
	 * @return Filled TO
	 */
	/* LPTASK ladislav.nagy 22.06.2020 21:08  See comment of the last parameter - is it really report data recalculation ?? */
	BCigdVfwPlanerBrowseViewOTO fillPlanerBrowseViewOTO(
			BCigdVfwPlanerBrowseViewOTO aVfwPlanerBrowseViewOTO,
			List<BCiVfwPlanerBrowseViewItemOTO> aBrowseViewItemList,
			Long aTotalCount,
			BCnPermissionLevel aHaendlerListExportPermissionLevel,
			BCnPermissionLevel aPlanerManuallyRecalculationPermissionLevel);

	/**
	 * Fill VFW-Planer Report OTO
	 *
	 * @param aVfwPlanerReportOTO {@link BCiVfwPlanerReportOTO} to fill
	 * @param aJahr jahr for which is report calculated
	 * @param aCalculationDate date for which is calculation executed
	 * @param aReportHaendlerOTOList report haendler oto list
	 * @param aErstellt erstellt
	 * @param aDatenstand datestand
	 * @return Filled {@link BCiLwPlanerReportOTO}
	 */
	BCiVfwPlanerReportOTO fillVfwPlanerReportOTO(
			BCcgdVfwPlanerReportOTO aVfwPlanerReportOTO,
			Integer aJahr,
			Date aCalculationDate,
			List<BCiReportHaendlerOTO> aReportHaendlerOTOList,
			Date aErstellt,
			Date aDatenstand);
}
