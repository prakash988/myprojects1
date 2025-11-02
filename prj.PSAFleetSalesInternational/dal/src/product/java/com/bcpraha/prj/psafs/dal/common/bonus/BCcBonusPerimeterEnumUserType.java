package com.bcpraha.prj.psafs.dal.common.bonus;

import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPerimeter;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcBonusPerimeterEnumUserType}
 * </p>
 * <p>
 * Description: bonus perimeter enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/26/2021 2:28 PM
 */
public class BCcBonusPerimeterEnumUserType extends BCcCommonEnumUserType<BCnBonusPerimeter> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusPerimeterEnumUserType";

	/**
	 * Constructs {@link BCcBonusPerimeterEnumUserType}
	 */
	public BCcBonusPerimeterEnumUserType() {
		super(BCnBonusPerimeter.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}
