package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestTransformType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolRequestTransformTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol request transform type enum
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
public class BCcProtocolRequestTransformTypeEnumUserType extends BCcCommonEnumUserType<BCnProtocolRequestTransformType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolRequestTransformTypeEnumUserType";

	/**
	 * Constructs {@link BCcProtocolRequestTransformTypeEnumUserType}
	 */
	public BCcProtocolRequestTransformTypeEnumUserType() {
		super(BCnProtocolRequestTransformType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}