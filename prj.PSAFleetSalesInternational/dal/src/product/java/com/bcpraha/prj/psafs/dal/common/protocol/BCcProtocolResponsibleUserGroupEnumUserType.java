package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolResponsibleUserGroupEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol responsible user group enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 22.9.2020 21:45:39
 * @version $Rev: 320 $
 */
public class BCcProtocolResponsibleUserGroupEnumUserType extends BCcCommonEnumUserType<BCnProtocolResponsibleUserGroup> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolResponsibleUserGroupEnumUserType";

	/**
	 * Constructs {@link BCcProtocolResponsibleUserGroupEnumUserType}
	 */
	public BCcProtocolResponsibleUserGroupEnumUserType() {
		super(BCnProtocolResponsibleUserGroup.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
