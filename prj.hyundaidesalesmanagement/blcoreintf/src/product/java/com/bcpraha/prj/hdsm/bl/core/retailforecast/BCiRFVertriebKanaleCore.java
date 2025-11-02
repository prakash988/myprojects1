package com.bcpraha.prj.hdsm.bl.core.retailforecast;

import java.util.List;

import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalFilterDataOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiForecastFilterDataOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalCopyParamsITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalListParamsITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalOTO;

/**
 * <p>
 * Title: {@link BCiRFVertriebKanaleCore}
 * </p>
 * <p>
 * Description: BCiRetailForecastCore
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 01.10.2020 14:22
 */
public interface BCiRFVertriebKanaleCore {

	/**
	 * @param aParams (year and month)
	 * @param aSessionBenutzer session user
	 * @return list of defines verftriebkanal for jahr and monat
	 */
	BCiVertriebKanalOTO getVertriebKanalList(BCiVertriebKanalListParamsITO aParams, BCiSessionBenutzer aSessionBenutzer);

	/**
	 * @param aJahr
	 * @return list of defines modelset for jahr
	 */
	List<BCiCommonLongAndStringOTO> getModelSetList(int aJahr);

	/**
	 * @param aData list of defines modelset for jahr
	 */
	void modifyVertriebKanalList(BCiVertriebKanalITO aData);

	/**
	 * @param aSessionBenutzer session user
	 * @param aParams source and target monat,year for copying
	 */
	void copyVertriebKanalList(BCiVertriebKanalCopyParamsITO aParams, BCiSessionBenutzer aSessionBenutzer);

	/**
	 * @param aAddPlusMonth if add previous monat to the list of months
	 * @return list of years for filter vk list and default year and monat
	 */
	BCiVertriebKanalFilterDataOTO getVertriebKanalFilterData(Boolean aAddPlusMonth);

	/**
	 * @param aAddPlusMonth if add previous monat to the list of months
	 * @return list of years for forecast mask and vk mask
	 */
	List<Integer> getFilterDataYearList4Combo(Boolean aAddPlusMonth);

	/**
	 * @param aAddPlusMonth if add previous monat to the list of months
	 * @param aJahr year for getting mounth
	 * @return list of months for year
	 */
	List<BCnMonat> getFilterDataMonthList4Combo(Boolean aAddPlusMonth, int aJahr);

	/**
	 * @param aMonth
	 * @return list of months for year
	 */
	List<BCnMonat> getVertriebKanalCopyMonthList4Combo(BCnMonat aMonth);
}
