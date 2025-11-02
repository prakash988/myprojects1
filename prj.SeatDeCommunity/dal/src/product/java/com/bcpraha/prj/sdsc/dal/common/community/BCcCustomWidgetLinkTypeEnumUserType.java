package com.bcpraha.prj.sdsc.dal.common.community;

import com.bcpraha.prj.sdsc.bl.common.admin.BCnCustomWidgetLinkType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcCustomWidgetLinkTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for the custom widget link type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1494 $
 * @date 24.08.2017 12:04:39
 */
public class BCcCustomWidgetLinkTypeEnumUserType extends BCcCommonEnumUserType<BCnCustomWidgetLinkType> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.community.BCcCustomWidgetLinkTypeEnumUserType";

	/**
	 * Constructs {@link BCcCustomWidgetLinkTypeEnumUserType}
	 */
	public BCcCustomWidgetLinkTypeEnumUserType() {
		super(BCnCustomWidgetLinkType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
