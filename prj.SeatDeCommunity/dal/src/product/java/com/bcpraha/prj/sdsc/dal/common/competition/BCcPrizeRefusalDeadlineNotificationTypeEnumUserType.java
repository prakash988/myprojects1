package com.bcpraha.prj.sdsc.dal.common.competition;

import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeRefusalDeadlineNotificationType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcPrizeRefusalDeadlineNotificationTypeEnumUserType}
 * </p>
 * <p>
 * Description: Prize refusal deadline notification type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Vojtech Foret
 * @date 27.05.2019 14:00
 */
public class BCcPrizeRefusalDeadlineNotificationTypeEnumUserType extends BCcCommonEnumUserType<BCnPrizeRefusalDeadlineNotificationType> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.competition.BCcPrizeRefusalDeadlineNotificationTypeEnumUserType";

	/**
	 * Constructs {@link BCcCommonEnumUserType}
	 */
	public BCcPrizeRefusalDeadlineNotificationTypeEnumUserType() {
		super(BCnPrizeRefusalDeadlineNotificationType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
