package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolRequestTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol request type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/23/2020 10:44 AM
 */
public class BCcProtocolRequestTypeEnumUserType extends BCcCommonEnumUserType<BCnProtocolRequestType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolRequestTypeEnumUserType";

	/**
	 * Constructs {@link BCcProtocolRequestTypeEnumUserType}
	 */
	public BCcProtocolRequestTypeEnumUserType() {
		super(BCnProtocolRequestType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}