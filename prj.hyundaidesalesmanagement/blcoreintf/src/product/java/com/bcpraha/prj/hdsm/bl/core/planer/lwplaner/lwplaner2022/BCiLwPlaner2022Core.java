package com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.lwplaner2022;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.scheduler.BCiResourceOTO;
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.BCiAbstractLwPlanerCore;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerAktuelleAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerMinAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerSubTabDataOTO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;

/**
 * <p>
 * Title: {@link BCiLwPlaner2022Core}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 06.01.2022 9:09
 */
public interface BCiLwPlaner2022Core  extends BCiAbstractLwPlanerCore {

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
