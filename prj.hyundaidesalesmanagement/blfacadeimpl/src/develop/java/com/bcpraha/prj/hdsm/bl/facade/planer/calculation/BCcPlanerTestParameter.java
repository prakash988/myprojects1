package com.bcpraha.prj.hdsm.bl.facade.planer.calculation;

import java.util.Date;

import com.bcpraha.prj.hdsm.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCiBenutzerTestParameter;

/**
 * <p>
 * Title: {@link BCcPlanerTestParameter}
 * </p>
 * <p>
 * Description: Test parameters
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 27.01.2020 11:12:41
 */
public class BCcPlanerTestParameter extends BCcCommonTestParameter implements BCiPlanerTestParameter {

	private Integer jahr;

	private Long idHaendler;

	private Date calculationDate;

	/**
	 * Constructs {@link BCcCommonTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aJahr testing year
	 * @param aCalculationDate calculation date
	 * @param aIdHaendler ID Haendler
	 */
	public BCcPlanerTestParameter(BCiBenutzerTestParameter aUserTestParameter, Integer aJahr, Date aCalculationDate, Long aIdHaendler) {
		super(aUserTestParameter);
		this.jahr = aJahr;
		this.calculationDate = aCalculationDate;
		this.idHaendler = aIdHaendler;
	}

	@Override
	public Long getIdHaendler() {
		return idHaendler;
	}

	@Override
	public Integer getJahr() {
		return jahr;
	}

	@Override
	public Date getCalculationDate() {
		return calculationDate;
	}

}
