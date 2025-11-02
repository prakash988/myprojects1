package com.bcpraha.prj.hdsm.bl.facade.planer.calculation;

import java.util.Date;

import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiPlanerTestParameter}
 * </p>
 * <p>
 * Description: Test data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 27.01.2020 11:12:03
 */
public interface BCiPlanerTestParameter extends BCiCommonTestParameter {

	/**
	 * @return tested ID Haendler
	 */
	Long getIdHaendler();

	/**
	 * @return testing year
	 */
	Integer getJahr();

	/**
	 * @return calculation date
	 */
	Date getCalculationDate();

}
