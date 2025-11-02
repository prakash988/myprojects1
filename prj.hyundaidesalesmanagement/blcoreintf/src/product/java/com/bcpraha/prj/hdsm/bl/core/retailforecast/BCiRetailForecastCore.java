package com.bcpraha.prj.hdsm.bl.core.retailforecast;

import java.util.List;
import java.util.Optional;

import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.retailforecast.BCcRFHaendlerDistriktZielEO;
import com.bcpraha.prj.hdsm.dal.eo.retailforecast.BCcRFStichtagDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.retailforecast.BCcRFStichtagEO;

import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.*;

/**
 * <p>
 * Title: {@link BCiRetailForecastCore}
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
public interface BCiRetailForecastCore {

	List<BCcRFStichtagDistriktEO> getRFStichtagDistriktList(Long aIdStichtag);

	Long postProcessRhdzValue(
			List<BCcRFHaendlerDistriktZielEO> aRhdzList,
			BCcHaendlerEO aHaendler,
			Long aValue);

	List<BCcRFHaendlerDistriktZielEO> postProcessHaendlerEOList(
			List<BCcHaendlerEO> haendlerEOList,
			boolean aAllDealersInHaendlerEOList,
			List<BCcDistriktEO> distriktEOList,
			Integer aJahr,
			Long aIdDistrikt);

	/**
	 * @param aJahr
	 * @return list of stichtag for year
	 */
	List<BCiCommonLongAndStringOTO> getStichtagForYearList4Combo(int aJahr);

	/**
	 * @return default data for year and stichtag for filters in mask forecast (uebersicht, erfassung)
	 */
	BCiForecastFilterDataOTO getForecastFilterData(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * @param aAddPlusMonth add plus month
	 * @return list of year for erfassung mask for filter years
	 */
	List<Integer> getFilterDataYearList4Combo(Boolean aAddPlusMonth);

	/**
	 * @param aAddPlusMonth add plus month
	 * @param aJahr year
	 * @return list of months for erfassung mask for filter month
	 */
	List<BCnMonat> getFilterDataMonthList4Combo(Boolean aAddPlusMonth, int aJahr);

	/**
	 * @param stichtag
	 */
	void createStichtag(BCiCreateStichtagITO stichtag);

	/**
	 * @param aParams - stichtag id
	 * @return forecas data for stichtag
	 */
	BCiForecastOTO getForecastUebersicht(BCiForecastUebersichtParamsITO aParams);

	/**
	 * @param aIdStichtag - stichtag id
	 * @return list of distrikt for stichtag
	 */
	List<BCiCommonLongAndStringOTO> getDistriktForStichtagList4Combo(Long aIdStichtag);

	/**
	 * @param aParams - params for getting forecast distrikt data (stichtag id, disktrikt id)
	 * @return forecas data for distrikt
	 */
	BCiForecastErfassungOTO getForecastErfassung(BCiForecastErfassungParamsITO aParams, BCiSessionBenutzer aSessionBenutzer);

	/**
	 * @param aData - forecast distrikt data for save
	 */
	void modifyForecastErfassung(BCiForecastErfassungITO aData);

	/**
	 * @param aParams id stichtag and id distrikt. The district leiter transmits forecast data to the region.
	 */
	void abgabeDLV(BCiForecastChangeStatusParamsITO aParams);

	/**
	 * @param aParams id stichtag and id distrikt. Forecast data is returned to distrikt leiter.
	 */
	void zurueckDLV(BCiForecastChangeStatusParamsITO aParams);

	/**
	 * @param aParams id stichtag and id distrikt. The region leiter transmits forecast data to admin.
	 */
	void abgabeRL(BCiForecastChangeStatusParamsITO aParams);

	/**
	 * @param aParams id stichtag and id distrikt. The region leiter transmits forecast data to admin.
	 */
	void abgabeRLRegion(BCiForecastChangeStatusParamsITO aParams);

	/**
	 * @param aParams id stichtag and id distrikt. Forecast data is returned to region leiter.
	 */
	void zurueckRL(BCiForecastChangeStatusParamsITO aParams);

	/**
	 * @param aParams id stichtag and id distrikt. Forecast data will be closed
	 */
	void abschliessenDistrikt(BCiForecastChangeStatusParamsITO aParams);

	/**
	 * @param aParams id stichtag and id distrikt. Forecast data will be closed
	 */
	void abschliessenAll(Long aParams);

	/**
	 * @param aId
	 * @return stichtag by Id
	 */
	BCcRFStichtagEO getStichtagById(Long aId);

	/**
	 * @param aId
	 * @return stichtag by Id
	 */
	BCcDistriktEO getDistriktById(Long aId);
}
