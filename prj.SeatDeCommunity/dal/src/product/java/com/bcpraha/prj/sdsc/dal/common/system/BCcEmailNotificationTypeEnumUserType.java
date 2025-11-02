package com.bcpraha.prj.sdsc.dal.common.system;

import com.bcpraha.prj.sdsc.bl.common.system.BCnEmailNotificationType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcEmailNotificationTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for the email notification type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 3.10.2016 19:36:39
 * @version $Rev: 17 $
 */
public class BCcEmailNotificationTypeEnumUserType extends BCcCommonEnumUserType<BCnEmailNotificationType> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.system.BCcEmailNotificationTypeEnumUserType";

	/**
	 * Constructs {@link BCcEmailNotificationTypeEnumUserType}
	 */
	public BCcEmailNotificationTypeEnumUserType() {
		super(BCnEmailNotificationType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
