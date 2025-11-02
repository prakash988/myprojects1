package com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.lwplaner2020;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.scheduler.BCiResourceOTO;
import com.bcpraha.prj.hdsm.bl.core.planer.BCiAbstractPlanerCore;
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.BCiAbstractLwPlanerCore;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerAktuelleAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerMinAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerSubTabDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiLwPlanerReportOTO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;

/**
 * <p>
 * Title: {@link BCiLwPlaner2020Core}
 * </p>
 * <p>
 * Description: BCi LW-Planer core
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/28/2019 8:05 AM
 */
public interface BCiLwPlaner2020Core extends BCiAbstractLwPlanerCore {

	/**
	 * Gets planer Gesamt sub tab data
	 *
	 * @param aCalculationDate calculation date
	 * @param aJahr jahr
	 * @param aHaendlerEO haendler EO
	 * @param aModellSetLwEO modell set LW eo
	 * @param aResourceOTOS resources for sub tab data
	 * @param aModellSetMinAnzahl modell set min anzahl
	 * @param aAktuelleErgebnisPerModellSet for each Modell set contains actual number of cars calculated for the aCalculationForDate
	 * @return Gesamt sub tab data
	 */
	BCiPlanerSubTabDataOTO getPlanerModellSetDataGesamt(
			Date aCalculationDate,
			Integer aJahr,
			BCcHaendlerEO aHaendlerEO,
			BCcModellSetEO aModellSetLwEO,
			List<BCiResourceOTO> aResourceOTOS,
			BCiPlanerMinAnzahlOTO aModellSetMinAnzahl,
			Map<Long, BCiPlanerAktuelleAnzahlOTO> aAktuelleErgebnisPerModellSet);

//	/**
//	 * Calculate LW planer report data
//	 *
//	 * @param aJahr jahr for which data should be calculated
//	 * @param aCalculationDate time to which is calculation executed
//	 * @return filled {@link BCiLwPlanerReportOTO}
//	 */
//	BCiLwPlanerReportOTO calculateLwReportData(Integer aJahr, Date aCalculationDate);

}

