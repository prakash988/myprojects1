package com.bcpraha.prj.hdsm.bl.facade.planer.jvz;

import com.bcpraha.prj.hdsm.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.system.BCiBenutzerTestParameter;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiPlanerBenutzerTestParameter;

/**
 * <p>
 * Title: {@link BCcPlanerFacadeJVZTestParameter}
 * </p>
 * <p>
 * Description: Planer JVZ test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 22/02/2019 10:00
 */
public class BCcPlanerFacadeJVZTestParameter extends BCcCommonTestParameter implements
		BCiPlanerFacadeJVZTestParameter {

	/**
	 * Planer benutzer test parameter
	 */
	private final BCiPlanerBenutzerTestParameter planerBenutzerTestParameter;

	/**
	 * Planer JVZ einstufung test parameter
	 */
	private final BCiPlanerJVZEinstufungTestParameter planerJVZEinstufungTestParameter;

	/**
	 * Modell SET gruppe
	 */
	private final BCnModellSetGruppe modellSetGruppe;

	/**
	 * Constructs {@link BCcCommonTestParameter}
	 *  @param aUserTestParameter user test parameter
	 * @param aPlanerBenutzerTestParameter Benutzer test parameter
	 * @param aPlanerJVZEinstufungTestParameter JVZ einstufung test parameter
	 * @param aModellSetGruppe modell set gruppe
	 */
	public BCcPlanerFacadeJVZTestParameter(
			BCiBenutzerTestParameter aUserTestParameter,
			BCiPlanerBenutzerTestParameter aPlanerBenutzerTestParameter,
			BCiPlanerJVZEinstufungTestParameter aPlanerJVZEinstufungTestParameter,
			BCnModellSetGruppe aModellSetGruppe) {
		super(aUserTestParameter);
		planerBenutzerTestParameter = aPlanerBenutzerTestParameter;
		planerJVZEinstufungTestParameter = aPlanerJVZEinstufungTestParameter;
		modellSetGruppe = aModellSetGruppe;
	}


	/**
	 * @return the planerBenutzerTestParameter
	 */
	@Override
	public BCiPlanerBenutzerTestParameter getPlanerBenutzerTestParameter() {
		return planerBenutzerTestParameter;
	}

	/**
	 * @return the planerJVZEinstufungTestParameter
	 */
	@Override
	public BCiPlanerJVZEinstufungTestParameter getPlanerJVZEinstufungTestParameter() {
		return planerJVZEinstufungTestParameter;
	}

	@Override
	public BCnModellSetGruppe getModellSetGruppe() {
		return modellSetGruppe;
	}

}
