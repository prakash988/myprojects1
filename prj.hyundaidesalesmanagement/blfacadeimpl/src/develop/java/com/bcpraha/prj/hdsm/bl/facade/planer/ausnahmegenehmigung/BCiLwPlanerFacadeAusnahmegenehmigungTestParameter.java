package com.bcpraha.prj.hdsm.bl.facade.planer.ausnahmegenehmigung;

import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiPlanerBenutzerTestParameter;

/**
 * <p>
 * Title: {@link BCiLwPlanerFacadeAusnahmegenehmigungTestParameter}
 * </p>
 * <p>
 * Description: LW Planer Ausnahmegenehmigung test parameter interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Miroslav Valcicak
 * @date 21/02/2019 16:04
 */
public interface BCiLwPlanerFacadeAusnahmegenehmigungTestParameter extends BCiCommonTestParameter {

	/**
	 * @return User test parameter
	 */
	BCiPlanerBenutzerTestParameter getLwPlanerBenutzerTestParameter();

	/**
	 * @return Ausnahmegenehmigung test parameter
	 */
	BCiAusnahmegenehmigungTestParameter getAusnahmegenehmigungTestParameter();

}
