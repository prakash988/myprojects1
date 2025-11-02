package com.bcpraha.prj.hdsm.bl.facade.planer.ausnahmegenehmigung;

import com.bcpraha.prj.hdsm.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCiBenutzerTestParameter;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiPlanerBenutzerTestParameter;

/**
 * <p>
 * Title: {@link BCcLwPlanerFacadeAusnahmegenehmigungTestParameter}
 * </p>
 * <p>
 * Description: LW Planer Ausnahmegenehmigung test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Miroslav Valcicak
 * @date 21/02/2019 15:58
 */
public class BCcLwPlanerFacadeAusnahmegenehmigungTestParameter extends BCcCommonTestParameter implements
		BCiLwPlanerFacadeAusnahmegenehmigungTestParameter {

	/**
	 * LW-Planer benutzer test parameter
	 */
	private BCiPlanerBenutzerTestParameter lwPlanerBenutzerTestParameter;
	private BCiAusnahmegenehmigungTestParameter ausnahmegenehmigungTestParameter;

	/**
	 * Constructs {@link BCcCommonTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aLwPlanerBenutzerTestParameter LW-Planer benutzer test parameter
	 */
	public BCcLwPlanerFacadeAusnahmegenehmigungTestParameter(
			BCiBenutzerTestParameter aUserTestParameter,
			BCiPlanerBenutzerTestParameter aLwPlanerBenutzerTestParameter,
			BCiAusnahmegenehmigungTestParameter aAusnahmegenehmigungTestParameter) {
		super(aUserTestParameter);
		lwPlanerBenutzerTestParameter = aLwPlanerBenutzerTestParameter;
		ausnahmegenehmigungTestParameter = aAusnahmegenehmigungTestParameter;
	}

	/**
	 * @return the lwPlanerBenutzerTestParameter
	 */
	@Override
	public BCiPlanerBenutzerTestParameter getLwPlanerBenutzerTestParameter() {
		return lwPlanerBenutzerTestParameter;
	}

	@Override
	public BCiAusnahmegenehmigungTestParameter getAusnahmegenehmigungTestParameter() {
		return ausnahmegenehmigungTestParameter;
	}

}
