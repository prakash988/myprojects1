package com.bcpraha.prj.hdsm.bl.facade.retailforecast;

/**
 * <p>
 * Title: {@link BCiRFLimitZielFacade}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 11/24/2020 12:20 PM
 */

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;
import com.bcpraha.prj.hdsm.common.to.retailforecast.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonIntAndStringOTO;

@Validated
public interface BCiRFLimitZielFacade {


	/*****************************************
	 * Limits and ziels *
	 *******************************************/


	/**
	 * @param aParams Parameters to  get Limit and Ziel
	 * @return list of defined Limit and Ziel  for jahr and monat
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	BCiRFLimitAndZielOTO getRFLimitAndZiel(@Valid @ValidTO BCiRFLimitAndZielParamsITO aParams);

	/**
	 * @return default values for the filterData Limit and Ziel
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	BCiRFLimitAndZielParamsOTO getDefaultRFLimitAndZielParams();

	/**
	 * @param aItemToProcess List<BCiRFLimitAndZielITO>
	 */
	@Transactional
	void modifyRFLimitZielList(@Valid	@ValidTO BCiRFLimitAndZielITO aItemToProcess);

	/**
	 * @return data for year combo filtering limit ziel list - list of years
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	List<Integer> getLimitZielFilterDataYearList4Combo();
	/**
	 * @param aJahr year
	 * @return data for month combo filtering limitziel list - list of months
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	List<BCnMonat> getLimitZielFilterDataMonthList4Combo(@NotNull int aJahr);

	/**
	 * @param aJahr year
	 * @param  aMonat month
	 * @return Limit ziel report docid
	 */
	@Transactional
	String createRFLimitZielReportAsync(Integer aJahr, BCnMonat aMonat);
}
