package com.bcpraha.prj.sdsc.bl.facade.session;

/**
 * <p>
 * Title: {@link BCiSessionExpectedExceptions}
 * </p>
 * <p>
 * Description: Member expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/11/2019 10:24 AM
 */
public interface BCiSessionExpectedExceptions {

	/**
	 * @return expected exception for home view
	 */
	Class<?> getExpectedModifyHomeViewConfigurationException();
}
