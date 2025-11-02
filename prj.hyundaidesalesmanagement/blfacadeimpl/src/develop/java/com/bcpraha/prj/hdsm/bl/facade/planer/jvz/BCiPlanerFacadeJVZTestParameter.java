package com.bcpraha.prj.hdsm.bl.facade.planer.jvz;

import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiPlanerBenutzerTestParameter;

/**
 * <p>
 * Title: {@link BCiPlanerFacadeJVZTestParameter}
 * </p>
 * <p>
 * Description: Planer JVZ test parameter interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 22/02/2019 10:04
 */
public interface BCiPlanerFacadeJVZTestParameter extends BCiCommonTestParameter {

	/**
	 * @return User test parameter
	 */
	BCiPlanerBenutzerTestParameter getPlanerBenutzerTestParameter();

	/**
	 * @return JVZ einstufung test parameter
	 */
	BCiPlanerJVZEinstufungTestParameter getPlanerJVZEinstufungTestParameter();

	/**
	 * @return BCnModellSetGruppe
	 */
	BCnModellSetGruppe getModellSetGruppe();
}
