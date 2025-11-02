package com.bcpraha.prj.sdsc.bl.facade.session;

/**
 * <p>
 * Title: {@link BCcSessionExpectedExceptions}
 * </p>
 * <p>
 * Description: Session expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/11/2019 10:44 AM
 */
public class BCcSessionExpectedExceptions implements BCiSessionExpectedExceptions {

	private final Class<?> expectedModifyHomeViewException;

	/**
	 * @param aExpectedModifyHomeViewException expected exception
	 */
	public BCcSessionExpectedExceptions(
			Class<?> aExpectedModifyHomeViewException) {
		expectedModifyHomeViewException = aExpectedModifyHomeViewException;
	}

	@Override
	public Class<?> getExpectedModifyHomeViewConfigurationException() {
		return expectedModifyHomeViewException;
	}
}
