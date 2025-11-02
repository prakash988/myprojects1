package com.bcpraha.prj.sdsc.bl.facade.admin;

/**
 * <p>
 * Title: {@link BCiCustomWidgetExpectedExceptions}
 * </p>
 * <p>
 * Description: custom widget expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 12/5/2019 3:03 PM
 */
public interface BCiCustomWidgetExpectedExceptions {

	/**
	 * @return expected custom widget configuration view exception
	 */
	Class<?> getExpectedCustomWidgetConfigurationViewException();

	/**
	 * @return expected custom widget configuration modification exception
	 */
	Class<?> getExpectedCustomWidgetConfigurationModificationException();

}
