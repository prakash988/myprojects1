package com.bcpraha.prj.hdsm.bl.common.param;

import com.bcpraha.common.test.param.BCiTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCiBenutzerTestParameter;

/**
 * <p>
 * Title: {@link BCiCommonTestParameter}
 * </p>
 * <p>
 * Description: Common test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 30.8.2013 15:34:35
 * @version $Rev: 3880 $
 */
public interface BCiCommonTestParameter extends BCiTestParameter {

	/**
	 * Gets test user
	 * 
	 * @return test user
	 */
	BCiBenutzerTestParameter getBenutzer();
}
