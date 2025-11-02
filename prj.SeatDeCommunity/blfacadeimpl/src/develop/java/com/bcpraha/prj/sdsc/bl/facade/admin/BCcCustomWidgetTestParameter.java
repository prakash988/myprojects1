package com.bcpraha.prj.sdsc.bl.facade.admin;

/**
 * <p>
 * Title: {@link BCcCustomWidgetTestParameter}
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
 * @date 12/5/2019 3:06 PM
 */
public class BCcCustomWidgetTestParameter implements BCiCustomWidgetTestParameter {

	private final BCiCustomWidgetExpectedExceptions customWidgetExpectedExceptions;

	/**
	 * @param aCustomWidgetExpectedExceptions custom widget expected exceptions
	 */
	public BCcCustomWidgetTestParameter(BCiCustomWidgetExpectedExceptions aCustomWidgetExpectedExceptions) {
		customWidgetExpectedExceptions = aCustomWidgetExpectedExceptions;
	}

	@Override
	public BCiCustomWidgetExpectedExceptions getExpectedExceptions() {
		return customWidgetExpectedExceptions;
	}

}
