package com.bcpraha.prj.hdsm.bl.core.planer.vfwfillialenplaner;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.planer.BCcPlanerToHelper;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdVfwFillialenPlanerReportOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiReportHaendlerOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiVfwFillialenPlanerReportOTO;
import com.bcpraha.prj.hdsm.common.to.planer.vfwfillialenplaner.browse.BCiVfwFillialenPlanerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.vfwfillialenplaner.browse.BCigdVfwFillialenPlanerBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCcVfwFillialenPlanerTOHelper}
 * </p>
 * <p>
 * Description: Vfw Fillialen Planer TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 18-02-2022 17:02
 */
@Service
public class BCcVfwFillialenPlanerTOHelper extends BCcPlanerToHelper implements BCiVfwFillialenPlanerTOHelper {

	@Override
	public BCigdVfwFillialenPlanerBrowseViewOTO fillPlanerBrowseViewOTO(
			BCigdVfwFillialenPlanerBrowseViewOTO aVfwFillialenPlanerBrowseViewOTO,
			List<BCiVfwFillialenPlanerBrowseViewItemOTO> aBrowseViewItemList,
			Long aTotalCount,
			BCnPermissionLevel aPlanerManuallyRecalculationPermissionLevel,
			BCnPermissionLevel aHaendlerListExportPermissionLevel) {

		fillBaseDataList(aVfwFillialenPlanerBrowseViewOTO, aBrowseViewItemList, aTotalCount);
		aVfwFillialenPlanerBrowseViewOTO.setPlanerListExportPermissionLevel(aHaendlerListExportPermissionLevel);
		aVfwFillialenPlanerBrowseViewOTO.setVfwFillialenPlanerManualReportPermissionLevel(aPlanerManuallyRecalculationPermissionLevel);

		return aVfwFillialenPlanerBrowseViewOTO;
	}

	@Override
	public BCiVfwFillialenPlanerReportOTO fillVfwFillialenPlanerReportOTO(
			BCcgdVfwFillialenPlanerReportOTO aVfwFillialenPlanerReportOTO,
			Integer aJahr,
			Date aCalculationDate,
			List<BCiReportHaendlerOTO> aReportHaendlerOTOList,
			Date aErstellt,
			Date aDatenstand) {
		aVfwFillialenPlanerReportOTO.setJahr(aJahr);
		aVfwFillialenPlanerReportOTO.setCalculationDate(aCalculationDate);
		aVfwFillialenPlanerReportOTO.setDatenstand(aDatenstand);
		aVfwFillialenPlanerReportOTO.setReportErstellt(aErstellt);
		aVfwFillialenPlanerReportOTO.setReportHaendlerList(aReportHaendlerOTOList);
		return aVfwFillialenPlanerReportOTO;
	}

}
