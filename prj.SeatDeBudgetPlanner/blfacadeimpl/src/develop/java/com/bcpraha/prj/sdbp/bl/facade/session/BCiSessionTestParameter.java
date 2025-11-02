package com.bcpraha.prj.sdbp.bl.facade.session;

import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiSessionTestParameter}
 * </p>
 * <p>
 * Description: Session test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 6.2.2013 23:32:26
 * @version $Rev: 403 $
 */
public interface BCiSessionTestParameter extends BCiCommonTestParameter {

	/**
	 * Gets expected display name
	 * 
	 * @return expected display name
	 */
	String getExpectedDisplayName();
}