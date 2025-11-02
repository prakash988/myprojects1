package com.bcpraha.prj.psafs.bl.facade.extsys;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiExternalSystemFacadeTestParameter}
 * </p>
 * <p>
 * Description: External system facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 22/03/2021 16:45
 */
public interface BCiExternalSystemFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return External system test parameter
	 */
	BCiExternalSystemTestParameter getExternalSystemTestParameter();

	/**
	 * @return External system log test parameter
	 */
	BCiExternalSystemLogTestParameter getExternalSystemLogTestParameter();
}
