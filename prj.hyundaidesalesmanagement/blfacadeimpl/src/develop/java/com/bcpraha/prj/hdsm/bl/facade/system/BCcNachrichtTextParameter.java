package com.bcpraha.prj.hdsm.bl.facade.system;

import com.bcpraha.prj.hdsm.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCiBenutzerTestParameter;

/**
 * <p>
 * Title: {@link BCcNachrichtTextParameter}
 * </p>
 * <p>
 * Description: BCcNachrichtTextParameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 7/2/2020 12:35 PM
 */
public class BCcNachrichtTextParameter extends BCcCommonTestParameter {
	/**
	 * Constructs {@link BCcCommonTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 */
	public BCcNachrichtTextParameter(BCiBenutzerTestParameter aUserTestParameter) {
		super(aUserTestParameter);
	}
}
