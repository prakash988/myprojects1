package com.bcpraha.prj.psafs.dal.common.bonus;

import com.bcpraha.prj.psafs.bl.common.bonus.BCnReferenceDateType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcReferenceDateTypeEnumUserType}
 * </p>
 * <p>
 * Description: reference date type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/26/2021 2:34 PM
 */
public class BCcReferenceDateTypeEnumUserType extends BCcCommonEnumUserType<BCnReferenceDateType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.bonus.BCcReferenceDateTypeEnumUserType";

	/**
	 * Constructs {@link BCcReferenceDateTypeEnumUserType}
	 */
	public BCcReferenceDateTypeEnumUserType() {
		super(BCnReferenceDateType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}