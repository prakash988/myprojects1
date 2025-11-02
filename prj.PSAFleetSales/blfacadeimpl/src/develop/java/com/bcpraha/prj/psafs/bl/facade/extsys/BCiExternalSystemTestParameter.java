package com.bcpraha.prj.psafs.bl.facade.extsys;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiExternalSystemTestParameter}
 * </p>
 * <p>
 * Description: External System Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 21.10.2019 10:26
 */
public interface BCiExternalSystemTestParameter extends BCiCommonTestParameter {

	/**
	 * @return expected exceptions
	 */
	BCiExternalSystemExpectedExceptions getExpectedExceptions();
}
