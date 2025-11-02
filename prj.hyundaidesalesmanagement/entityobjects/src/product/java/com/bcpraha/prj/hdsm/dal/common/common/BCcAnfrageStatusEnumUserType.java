package com.bcpraha.prj.hdsm.dal.common.common;

import com.bcpraha.common.hibernate.type.BCcAbstractEnumStringUserType;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageStatus;

/**
 * <p>
 * Title: {@link BCcAnfrageStatusEnumUserType}
 * </p>
 * <p>
 * Description: Anfrage Status EnumUserType
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 17-05-2023 16:09
 */
public class BCcAnfrageStatusEnumUserType extends BCcAbstractEnumStringUserType<BCnAnfrageStatus> {

	public static final String PATH = "com.bcpraha.prj.hdsm.dal.common.common.BCcAnfrageStatusEnumUserType";

	/**
	 * Constructor
	 */
	public BCcAnfrageStatusEnumUserType() {
		super(BCnAnfrageStatus.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
