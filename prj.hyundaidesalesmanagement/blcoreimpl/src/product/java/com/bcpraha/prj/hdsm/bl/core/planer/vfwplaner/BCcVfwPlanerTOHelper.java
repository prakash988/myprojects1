package com.bcpraha.prj.hdsm.bl.core.planer.vfwplaner;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.planer.BCcPlanerToHelper;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdVfwPlanerReportOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiReportHaendlerOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiVfwPlanerReportOTO;
import com.bcpraha.prj.hdsm.common.to.planer.vfwplaner.browse.BCiVfwPlanerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.vfwplaner.browse.BCigdVfwPlanerBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCcVfwPlanerTOHelper}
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
 * @author Richard Lipka
 * @date 2/26/2019 7:57 AM
 */
@Service
public class BCcVfwPlanerTOHelper extends BCcPlanerToHelper implements BCiVfwPlanerTOHelper {

	@Override
	public BCigdVfwPlanerBrowseViewOTO fillPlanerBrowseViewOTO(
			BCigdVfwPlanerBrowseViewOTO aVfwPlanerBrowseViewOTO,
			List<BCiVfwPlanerBrowseViewItemOTO> aBrowseViewItemList,
			Long aTotalCount,
			BCnPermissionLevel aPlanerManuallyRecalculationPermissionLevel,
			BCnPermissionLevel aHaendlerListExportPermissionLevel) {

		fillBaseDataList(aVfwPlanerBrowseViewOTO, aBrowseViewItemList, aTotalCount);
		aVfwPlanerBrowseViewOTO.setPlanerListExportPermissionLevel(aHaendlerListExportPermissionLevel);
		aVfwPlanerBrowseViewOTO.setVfwPlanerManualReportPermissionLevel(aPlanerManuallyRecalculationPermissionLevel);

		return aVfwPlanerBrowseViewOTO;
	}

	@Override
	public BCiVfwPlanerReportOTO fillVfwPlanerReportOTO(
			BCcgdVfwPlanerReportOTO aVfwPlanerReportOTO,
			Integer aJahr,
			Date aCalculationDate,
			List<BCiReportHaendlerOTO> aReportHaendlerOTOList,
			Date aErstellt,
			Date aDatenstand) {
		aVfwPlanerReportOTO.setJahr(aJahr);
		aVfwPlanerReportOTO.setCalculationDate(aCalculationDate);
		aVfwPlanerReportOTO.setDatenstand(aDatenstand);
		aVfwPlanerReportOTO.setReportErstellt(aErstellt);
		aVfwPlanerReportOTO.setReportHaendlerList(aReportHaendlerOTOList);
		return aVfwPlanerReportOTO;
	}

}
