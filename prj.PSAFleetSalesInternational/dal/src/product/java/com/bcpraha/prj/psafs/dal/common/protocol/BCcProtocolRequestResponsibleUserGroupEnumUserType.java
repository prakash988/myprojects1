package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestResponsibleUserGroup;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolRequestResponsibleUserGroupEnumUserType}
 * </p>
 * <p>
 * Description: Protocol request responsible user group enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.11.2022 11:53
 */
public class BCcProtocolRequestResponsibleUserGroupEnumUserType extends BCcCommonEnumUserType<BCnProtocolRequestResponsibleUserGroup> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolRequestResponsibleUserGroupEnumUserType";

	/**
	 * Constructs {@link BCcProtocolResponsibleUserGroupEnumUserType}
	 */
	public BCcProtocolRequestResponsibleUserGroupEnumUserType() {
		super(BCnProtocolRequestResponsibleUserGroup.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}