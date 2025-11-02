package com.bcpraha.prj.sdsc.dal.common.community;

import com.bcpraha.prj.sdsc.bl.common.admin.BCnCustomWidgetPosition;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcCustomWidgetPositionEnumUserType}
 * </p>
 * <p>
 * Description: User type for the custom widget position type enum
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
public class BCcCustomWidgetPositionEnumUserType extends BCcCommonEnumUserType<BCnCustomWidgetPosition> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.community.BCcCustomWidgetPositionEnumUserType";

	/**
	 * Constructs {@link BCcCustomWidgetPositionEnumUserType}
	 */
	public BCcCustomWidgetPositionEnumUserType() {
		super(BCnCustomWidgetPosition.class);
	}

}
