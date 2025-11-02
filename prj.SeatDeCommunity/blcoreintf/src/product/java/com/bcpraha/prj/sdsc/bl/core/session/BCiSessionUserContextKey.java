package com.bcpraha.prj.sdsc.bl.core.session;

import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;

/**
 * <p>
 * Title: {@link BCiSessionUserContextKey}
 * </p>
 * <p>
 * Description: Session user context key
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.09.2020 13:22
 */
public interface BCiSessionUserContextKey {

	/**
	 * @return department
	 */
	BCnDepartment getDepartment();

	/**
	 * @return application module
	 */
	BCnApplicationModule getApplicationModule();

}
