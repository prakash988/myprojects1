package com.bcpraha.prj.hdsm.bl.facade.retailforecast;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonIntAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.*;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;

/**
 * <p>
 * Title: {@link BCiRetailForecastFacade}
 * </p>
 * <p>
 * Description: Retail forecasting facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 05.05.2020 0:23
 */
@Validated
public interface BCiRetailForecastFacade {

	/**
	 * @param aJahr year
	 * @return list of stichtag for year
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	List<BCiCommonLongAndStringOTO> getStichtagForYearList4Combo(@NotNull int aJahr);


	/*****************************************
	 * Forecast Uebersicht *
	*******************************************/
	/**
	 * @return data for filtering in ubersich and erfassung mask - default year + default stichtag  + default distrikt
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	BCiForecastFilterDataOTO getDefaultForecastFilterData();

	/**
	 * @return list of year for forecast ubersicht
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	List<Integer> getStichtagYearsList4Combo();

	/**
	 * @param aParams - stichtag id
	 * @return forecas data for stichtag
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	BCiForecastOTO getForecastUebersicht(@NotNull @Valid	@ValidTO BCiForecastUebersichtParamsITO aParams);

	/**
	 * @param aStichTagId stichtag id
	 * @return Uebersicht report doc Id
	 */
	@Transactional
	String createRFUebersichtReportAsync(@NotNull Long aStichTagId);


	/*****************************************
	 * Create stichtag *
	 *******************************************/
	/**
	 * @param stichtag new datum of planet stichtag
	 */
	@Transactional
	void createStichtag(@NotNull @Valid	@ValidTO BCiCreateStichtagITO stichtag);



	/*****************************************
	 * Forecast Erfassung *
	 *******************************************/
	// for default year, month values use: BCiForecastFilterDataOTO getDefaultUebersichtFilterData();
	// for list of year use: List<BCiCommonIntAndStringOTO> getStichtagYears4Combo();

	/**
	 * @param aIdStichtag id stichtag
	 * @return list of distrikt for stichtag
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	List<BCiCommonLongAndStringOTO> getDistriktForStichtagList4Combo(@NotNull Long aIdStichtag);

	/**
	 * @param aParams - params for getting forecast distrikt data (stichtag id, disktrikt id)
	 * @return forecas data for distrikt
	 */
	@Valid
	@ValidTO
	@Transactional
	BCiForecastErfassungOTO getForecastErfassung(@NotNull @Valid	@ValidTO BCiForecastErfassungParamsITO aParams);

	/**
	 * @param aData forecast data for save
	 */
	@Transactional
	void modifyForecastErfassung(@NotNull @Valid	@ValidTO BCiForecastErfassungITO aData);

	/**
	 * @param aParams id stichtag and id distrikt. The district leiter transmits forecast data to the region.
	 */
	@Transactional
	void abgabeDLV(@NotNull @Valid	@ValidTO BCiForecastChangeStatusParamsITO aParams);

	/**
	 * @param aParams id stichtag and id distrikt. Forecast data is returned to distrikt leiter.
	 */
	@Transactional
  void zurueckDLV(@NotNull @Valid	@ValidTO BCiForecastChangeStatusParamsITO aParams);

	/**
	 * @param aParams id stichtag and id distrikt. The region leiter transmits forecast data to admin.
	 */
	@Transactional
	void abgabeRL(@NotNull @Valid	@ValidTO BCiForecastChangeStatusParamsITO aParams);

	/**
	 * @param aParams id stichtag and id distrikt. The region leiter transmits forecast data to admin.
	 */
	@Transactional
	void abgabeRLRegion(@NotNull @Valid	@ValidTO BCiForecastChangeStatusParamsITO aParams);


	/**
	 * @param aParams id stichtag and id distrikt. Forecast data is returned to region leiter.
	 */
	@Transactional
	void zurueckRL(@NotNull @Valid	@ValidTO BCiForecastChangeStatusParamsITO aParams);

	/**
	 * @param aParams id stichtag and id distrikt. Forecast data will be closed
	 */
	@Transactional
	void abschliessenDistrikt(@NotNull @Valid	@ValidTO BCiForecastChangeStatusParamsITO aParams);

	/**
	 * @param aStichTagId id stichtag. Forecast data will be closed
	 */
	@Transactional
	void abschliessenAll(@NotNull Long aStichTagId);

	/**

	 * @param aStichTag StichTag
	 * @param  aDistrikt Distrikt
	 * @return Erfassug report docid
	 */
	@Transactional
	String createRFErfasssungReportAsync(@NotNull Long aStichTag, @NotNull Long aDistrikt);

}
