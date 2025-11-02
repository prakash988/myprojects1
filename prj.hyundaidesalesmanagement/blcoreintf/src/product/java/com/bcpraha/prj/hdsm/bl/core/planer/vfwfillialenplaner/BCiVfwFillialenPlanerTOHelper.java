package com.bcpraha.prj.hdsm.bl.core.planer.vfwfillialenplaner;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.planer.BCiPlanerToHelper;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdVfwFillialenPlanerReportOTO;

import com.bcpraha.prj.hdsm.common.to.planer.report.BCiLwPlanerReportOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiReportHaendlerOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiVfwFillialenPlanerReportOTO;

import com.bcpraha.prj.hdsm.common.to.planer.vfwfillialenplaner.browse.BCiVfwFillialenPlanerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.vfwfillialenplaner.browse.BCigdVfwFillialenPlanerBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCiVfwFillialenPlanerTOHelper}
 * </p>
 * <p>
 * Description: Vfw Fillialen Planer TO Helper interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 18-02-2022 09:58
 */
public interface BCiVfwFillialenPlanerTOHelper extends BCiPlanerToHelper {
	/**
	 * Fills {@link BCigdVfwFillialenPlanerBrowseViewOTO}
	 *
	 * @param aVfwFillialenPlanerBrowseViewOTO TO to fill
	 * @param aBrowseViewItemList List of haendler items
	 * @param aTotalCount total count
	 * @param aHaendlerListExportPermissionLevel permission level
	 * @param aPlanerManuallyRecalculationPermissionLevel report data recalculation permission level
	 * @return Filled TO
	 */
	/* LPTASK ladislav.nagy 22.06.2020 21:08  See comment of the last parameter - is it really report data recalculation ?? */
	BCigdVfwFillialenPlanerBrowseViewOTO fillPlanerBrowseViewOTO(
			BCigdVfwFillialenPlanerBrowseViewOTO aVfwFillialenPlanerBrowseViewOTO,
			List<BCiVfwFillialenPlanerBrowseViewItemOTO> aBrowseViewItemList,
			Long aTotalCount,
			BCnPermissionLevel aHaendlerListExportPermissionLevel,
			BCnPermissionLevel aPlanerManuallyRecalculationPermissionLevel);

	/**
	 * Fill VFW-Fillialen-Planer Report OTO
	 *
	 * @param aVfwFillialenPlanerReportOTO {@link BCiVfwFillialenPlanerReportOTO} to fill
	 * @param aJahr jahr for which is report calculated
	 * @param aCalculationDate date for which is calculation executed
	 * @param aReportHaendlerOTOList report haendler oto list
	 * @param aErstellt erstellt
	 * @param aDatenstand datestand
	 * @return Filled {@link BCiLwPlanerReportOTO}
	 */
	BCiVfwFillialenPlanerReportOTO fillVfwFillialenPlanerReportOTO(
			BCcgdVfwFillialenPlanerReportOTO aVfwFillialenPlanerReportOTO,
			Integer aJahr,
			Date aCalculationDate,
			List<BCiReportHaendlerOTO> aReportHaendlerOTOList,
			Date aErstellt,
			Date aDatenstand);
}
