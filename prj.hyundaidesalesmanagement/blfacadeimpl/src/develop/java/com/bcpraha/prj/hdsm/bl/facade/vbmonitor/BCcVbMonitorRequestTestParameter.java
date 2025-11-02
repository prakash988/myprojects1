package com.bcpraha.prj.hdsm.bl.facade.vbmonitor;

import com.bcpraha.prj.hdsm.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCiBenutzerTestParameter;

/**
 * <p>
 * Title: {@link BCcVbMonitorRequestTestParameter}
 * </p>
 * <p>
 * Description: VB Monitor Request Test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/21/2019 8:07 AM
 */
public class BCcVbMonitorRequestTestParameter extends BCcCommonTestParameter implements BCiVbMonitorRequestTestParameter {

	/**
	 * VB-Monitor benutzer test parameter
	 */
	private final BCiVbMonitorBenutzerTestParameter vbMonitorBenutzerTestParameter;

	/**
	 * id haendler
	 */
	private final Long idHaendler;

	/**
	 * Jjahr
	 */
	private final Integer jahr;

	/**
	 * Benutzer test parameter
	 */
	private final BCiBenutzerTestParameter benutzerTestParameter;

	public BCcVbMonitorRequestTestParameter(
			BCiBenutzerTestParameter aBenutzerTestParameter,
			BCiVbMonitorBenutzerTestParameter aVbMonitorBenutzerTestParameter,
			Long aIdHaendler,
			Integer aJahr) {
		super(aBenutzerTestParameter);
		benutzerTestParameter = aBenutzerTestParameter;
		vbMonitorBenutzerTestParameter = aVbMonitorBenutzerTestParameter;
		idHaendler = aIdHaendler;
		jahr = aJahr;
	}

	/**
	 * @return ID-haendler
	 */
	@Override
	public Long getIdHaendler() {
		return idHaendler;
	}

	/**
	 * @return ID-Jahr
	 */
	@Override
	public Integer getJahr() {
		return jahr;
	}


	@Override
	public BCiVbMonitorBenutzerTestParameter getVbMonitorBenutzerTestParameter() {
		return vbMonitorBenutzerTestParameter;
	}

	/**
	 * @return the benutzerTestParameter
	 */
	@Override
	public BCiBenutzerTestParameter getBenutzerTestParameter() {
		return benutzerTestParameter;
	}
}
