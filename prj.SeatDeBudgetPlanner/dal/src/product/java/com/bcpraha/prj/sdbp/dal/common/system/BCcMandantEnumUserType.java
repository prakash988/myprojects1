package com.bcpraha.prj.sdbp.dal.common.system;

import com.bcpraha.prj.sdbp.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcMandantEnumUserType}
 * </p>
 * <p>
 * Description: User type for mandant enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 04.07.2019 10:00
 */
public class BCcMandantEnumUserType extends BCcCommonEnumUserType<BCnMandant> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.system.BCcMandantEnumUserType";

	/**
	 * Constructs {@link BCcMandantEnumUserType}
	 */
	public BCcMandantEnumUserType() {
		super(BCnMandant.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
