package com.bcpraha.prj.hdsm.bl.core.planer.fbcvfwplaner;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.planer.BCcPlanerToHelper;
import com.bcpraha.prj.hdsm.common.to.planer.fbcvfwplaner.browse.BCiFbcVfwPlanerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.fbcvfwplaner.browse.BCigdFbcVfwPlanerBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdFbcVfwPlanerReportOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiFbcVfwPlanerReportOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiReportHaendlerOTO;

/**
 * <p>
 * Title: {@link BCcFbcVfwPlanerTOHelper}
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
@Service
public class BCcFbcVfwPlanerTOHelper extends BCcPlanerToHelper implements BCiFbcVfwPlanerTOHelper {

	@Override
	public BCigdFbcVfwPlanerBrowseViewOTO fillPlanerBrowseViewOTO(
			BCigdFbcVfwPlanerBrowseViewOTO aFbcPlanerBrowseViewOTO,
			List<BCiFbcVfwPlanerBrowseViewItemOTO> aBrowseViewItemList,
			Long aTotalCount,
			BCnPermissionLevel aPlanerManuallyRecalculationPermissionLevel,
			BCnPermissionLevel aHaendlerListExportPermissionLevel) {

		fillBaseDataList(aFbcPlanerBrowseViewOTO, aBrowseViewItemList, aTotalCount);
		aFbcPlanerBrowseViewOTO.setPlanerListExportPermissionLevel(aHaendlerListExportPermissionLevel);
		aFbcPlanerBrowseViewOTO.setFbcPlanerManualReportPermissionLevel(aPlanerManuallyRecalculationPermissionLevel);

		return aFbcPlanerBrowseViewOTO;
	}

	@Override
	public BCiFbcVfwPlanerReportOTO fillFbcPlanerReportOTO(
			BCcgdFbcVfwPlanerReportOTO aFbcPlanerReportOTO,
			Integer aJahr,
			Date aCalculationDate,
			List<BCiReportHaendlerOTO> aReportHaendlerOTOList,
			Date aErstellt,
			Date aDatenstand) {
		aFbcPlanerReportOTO.setJahr(aJahr);
		aFbcPlanerReportOTO.setCalculationDate(aCalculationDate);
		aFbcPlanerReportOTO.setDatenstand(aDatenstand);
		aFbcPlanerReportOTO.setReportErstellt(aErstellt);
		aFbcPlanerReportOTO.setReportHaendlerList(aReportHaendlerOTOList);
		return aFbcPlanerReportOTO;
	}

}
