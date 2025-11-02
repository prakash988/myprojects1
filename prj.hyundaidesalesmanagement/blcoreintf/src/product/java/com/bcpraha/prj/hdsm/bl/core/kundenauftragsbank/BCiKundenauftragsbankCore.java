package com.bcpraha.prj.hdsm.bl.core.kundenauftragsbank;

import java.util.Date;
import java.util.List;

import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCiKundenauftragsbankBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCiKundenauftragsbankFahrzeugeItemOTO;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCiKundenauftragsbankItemOTO;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCiKundenauftragsbankOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiForecastOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiForecastUebersichtParamsITO;

/**
 * <p>
 * Title: {@link BCiKundenauftragsbankCore}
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
 * @date 27.10.2022 8:43
 */
public interface BCiKundenauftragsbankCore {

	/**
	 * return basic info
	 * @return
	 */
	BCiKundenauftragsbankBasicInfoOTO getBasicInfo(Boolean aViewLastColumns);

	/**
	 * returns main data for Kundenauftragsbank tree grid
	 * @param aDate
	 * @return
	 */
	BCiKundenauftragsbankOTO getData(Date aDate, Long aIdHaendler, Long aIdRegion, Long aIdDistrikt, boolean aIsHaendlernetzGesamt, boolean isExport);

	/**
	 * return data for export
	 * @param aDate
	 * @param aSessionBenutzer
	 * @return
	 */
	BCiKundenauftragsbankOTO getDataForExport(Date aDate, BCiSessionBenutzer aSessionBenutzer);

	/**
	 * return data for fahrzeug export
	 * @return
	 */
	List<BCiKundenauftragsbankFahrzeugeItemOTO> getDataForFahrzeugeExport();

	/**
	 * Get last datenverarbeitung for import
	 *
	 * @return Date
	 */
	Date getLastDatenverarbeitungForExportKABFahrzeugePrgCode();

}
