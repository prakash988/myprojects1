package com.bcpraha.prj.hdsm.bl.facade.planer;

import com.bcpraha.prj.hdsm.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCiBenutzerTestParameter;

/**
 * <p>
 * Title: {@link BCcPlanerFacadeTestParameter}
 * </p>
 * <p>
 * Description: Admin facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 1/18/2019 9:23 AM
 */
public class BCcPlanerFacadeTestParameter extends BCcCommonTestParameter implements BCiPlanerFacadeTestParameter {

	/**
	 * LW-Planer benutzer test parameter
	 */
	private BCiPlanerBenutzerTestParameter planerBenutzerTestParameter;

	/**
	 * LW-Planer detail test parameter
	 */
	private BCiPlanerDetailTestParameter planerDetailTestParameter;

	/**
	 * Constructs {@link BCcCommonTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aPlanerBenutzerTestParameter LW-Planer benutzer test parameter
	 * @param aPlanerDetailTestParameter LW-Planer detail test parameter
	 */
	public BCcPlanerFacadeTestParameter(
			BCiBenutzerTestParameter aUserTestParameter,
			BCiPlanerBenutzerTestParameter aPlanerBenutzerTestParameter,
			BCiPlanerDetailTestParameter aPlanerDetailTestParameter) {
		super(aUserTestParameter);
		planerBenutzerTestParameter = aPlanerBenutzerTestParameter;
		planerDetailTestParameter = aPlanerDetailTestParameter;


	}

	/**
	 * @return the planerBenutzerTestParameter
	 */
	@Override
	public BCiPlanerBenutzerTestParameter getPlanerBenutzerTestParameter() {
		return planerBenutzerTestParameter;
	}

	/**
	 * @return the planerDetailTestParameter
	 */
	@Override
	public BCiPlanerDetailTestParameter getPlanerDetailTestParameter() {
		return planerDetailTestParameter;
	}
}
