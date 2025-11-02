package com.bcpraha.prj.psafs.dal.common.system;

import com.bcpraha.prj.psafs.bl.common.system.BCnEmailNotificationEventType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcEmailNotificationEventTypeEnumUserType}
 * </p>
 * <p>
 * Description: financial approval email type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.09.2022 8:14
 */
public class BCcEmailNotificationEventTypeEnumUserType extends BCcCommonEnumUserType<BCnEmailNotificationEventType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.system.BCcEmailNotificationEventTypeEnumUserType";

	/**
	 * Constructs {@link BCcEmailNotificationEventTypeEnumUserType}
	 */
	public BCcEmailNotificationEventTypeEnumUserType() {
		super(BCnEmailNotificationEventType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}
