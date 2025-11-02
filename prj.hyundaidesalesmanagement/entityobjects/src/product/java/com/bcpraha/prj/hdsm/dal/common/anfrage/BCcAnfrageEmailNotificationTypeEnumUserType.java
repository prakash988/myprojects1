package com.bcpraha.prj.hdsm.dal.common.anfrage;

import com.bcpraha.common.hibernate.type.BCcAbstractEnumStringUserType;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageEmailNotificationType;

/**
 * <p>
 * Title: {@link BCcAnfrageEmailNotificationTypeEnumUserType}
 * </p>
 * <p>
 * Description: Own defined {@link BCnAnfrageEmailNotificationType} user type for Hibernate internal
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 22-08-2023 12:31
 */
public class BCcAnfrageEmailNotificationTypeEnumUserType extends BCcAbstractEnumStringUserType<BCnAnfrageEmailNotificationType> {

	public static final String PATH = "com.bcpraha.prj.hdsm.dal.common.anfrage.BCcAnfrageEmailNotificationTypeEnumUserType";

	/**
	 * Constructor
	 */
	public BCcAnfrageEmailNotificationTypeEnumUserType() {
		super(BCnAnfrageEmailNotificationType.class);
	}
}