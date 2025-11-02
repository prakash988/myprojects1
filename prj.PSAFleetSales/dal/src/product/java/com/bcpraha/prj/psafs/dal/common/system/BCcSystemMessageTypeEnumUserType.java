package com.bcpraha.prj.psafs.dal.common.system;

import com.bcpraha.prj.psafs.bl.common.system.BCnSystemMessageType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcSystemMessageTypeEnumUserType}</p>
 * <p>Description: User type for the system message type enum</p>
 * <p>Copyright: Copyright (c) 2018 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 22.5.2018 20:53:39
 */
public class BCcSystemMessageTypeEnumUserType extends BCcCommonEnumUserType<BCnSystemMessageType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.system.BCcSystemMessageTypeEnumUserType";

	/**
	 * Constructs {@link BCcSystemMessageTypeEnumUserType}
	 */
	public BCcSystemMessageTypeEnumUserType() {
		super(BCnSystemMessageType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
