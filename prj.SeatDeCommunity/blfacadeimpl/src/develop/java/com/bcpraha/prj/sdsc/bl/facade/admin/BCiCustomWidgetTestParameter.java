package com.bcpraha.prj.sdsc.bl.facade.admin;

/**
 * <p>
 * Title: {@link BCiCustomWidgetTestParameter}
 * </p>
 * <p>
 * Description: custom widget test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 12/5/2019 2:50 PM
 */
public interface BCiCustomWidgetTestParameter {

	/**
	 * @return expected custom widget exceptions
	 */
	BCiCustomWidgetExpectedExceptions getExpectedExceptions();

}
