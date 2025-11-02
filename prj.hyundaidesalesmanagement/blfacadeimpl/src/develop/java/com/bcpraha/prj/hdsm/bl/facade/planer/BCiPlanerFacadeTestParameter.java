package com.bcpraha.prj.hdsm.bl.facade.planer;

import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiPlanerFacadeTestParameter}
 * </p>
 * <p>
 * Description: Admin facade test parameter interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 1/17/2019 5:21 PM
 */
public interface BCiPlanerFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return User test parameter
	 */
	BCiPlanerBenutzerTestParameter getPlanerBenutzerTestParameter();

	/**
	 * @return LW-Planer detail test parameter
	 */
	BCiPlanerDetailTestParameter getPlanerDetailTestParameter();

}
