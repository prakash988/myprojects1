package com.bcpraha.prj.hdsm.bl.facade.retailforecast;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalFilterDataOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalCopyParamsITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalListParamsITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalOTO;

/**
 * <p>
 * Title: {@link BCiRFVertriebKanaleFacade}
 * </p>
 * <p>
 * Description: BCiRFVertriebKanaleFacade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 11/24/2020 1:41 PM
 */
@Validated
public interface BCiRFVertriebKanaleFacade {
	/******************************
	 * Vetrieb Kanale *
	 *****************************/
	/**
	 * @param aParams parameter for getting list (year and month)
	 * @return list of defines verftriebkanal for jahr and monat
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	BCiVertriebKanalOTO getVertriebKanalList(@NotNull @Valid	@ValidTO BCiVertriebKanalListParamsITO aParams);


	/**
	 * @param aJahr year
	 * @return list of modellset defined for year
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	List<BCiCommonLongAndStringOTO> getModelSetList4Combo(@NotNull int aJahr);

	/**
	 * @param aData
	 */
	@Transactional
	void modifyVertriebKanalList(@NotNull @Valid	@ValidTO BCiVertriebKanalITO aData);

	/**
	 * @param aParams sorce and target monat,year for copying
	 */
	@Transactional
	void copyVertriebKanalList(@NotNull @Valid	@ValidTO BCiVertriebKanalCopyParamsITO aParams);

	/**
	 * @return data for filtering vertriebkanale list
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	BCiVertriebKanalFilterDataOTO getDefaultVertriebKanalFilterData();

	/**
	 * @return data for year combo filtering vertriebkanale list - list of years
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	List<Integer> getFilterDataYearList4Combo();

	/**
	 * @param aJahr year
	 * @return data for month combo filtering vertriebkanale list - list of months
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	List<BCnMonat> getFilterDataMonthList4Combo(@NotNull int aJahr);

	/**
	 * @return data for dialog copying vertriebkanale list
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	BCiVertriebKanalFilterDataOTO getVertriebKanalCopyFilterData();

	/**
	 * @return data for years combo in copy dialog vk list
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	List<Integer> getCopyFilterDataYearList4Combo();

	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	List<BCnMonat> getVertriebKanalCopyMonthList4Combo(BCnMonat aMonth);
}
