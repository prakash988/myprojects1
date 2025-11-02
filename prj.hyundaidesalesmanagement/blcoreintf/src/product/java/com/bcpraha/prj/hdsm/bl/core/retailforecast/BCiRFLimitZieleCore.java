package com.bcpraha.prj.hdsm.bl.core.retailforecast;

import java.util.List;

import javax.validation.Valid;

import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnRFExportTyp;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonIntAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.*;
import com.bcpraha.prj.hdsm.dal.eo.retailforecast.BCcRFLimitEO;

/**
 * <p>
 * Title: {@link BCiRFLimitZieleCore}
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
public interface BCiRFLimitZieleCore {

	/**
	 * @param aParams
	 * @param SessionBenutzer
	 * @return list of defines RFLimitZiel for jahr and monat
	 */
	BCiRFLimitAndZielOTO getRFLimitAndZiel(BCiRFLimitAndZielParamsITO aParams, BCiSessionBenutzer SessionBenutzer);

	/**
	 * @param aJahr
	 * @param aMonat
	 * @return list of defines RFLimitZiel for jahr and monat
	 */
	List<BCcRFLimitEO> getRFLimitZielList(int aJahr, int aMonat);

	/**
	 * @param aItemToProcess list limit ziel to modify
	 */
	void modifyRFLimitZielList(BCiRFLimitAndZielITO aItemToProcess);

	/**
	 * @return default values for the filterData Limit and Ziel
	 */
	BCiRFLimitAndZielParamsOTO getDefaultRFLimitAndZielParams();
	/**
	 * @return list of years for limit ziel list
	 */
	List<Integer> getLimitZielFilterDataYearList4Combo();

	/**
	 * @return list of years for filter limitziel list and default year and monat
	 */
	BCiLimitZielFilterDataOTO getLimitZielFilterData();

	/**
	 * @param aJahr year for getting month
	 * @return list of months for year
	 */

	List<BCnMonat> getLimitZielFilterDataMonthList4Combo( int aJahr);

	/**
	 * @param aExportTyp BCnRFExportTyp  export type
	 * @param aStichTagId StichTagID
	 * @param aJahr Year
	 * @param aMonat Month
	 * @return report data
	 */


}
