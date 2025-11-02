package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnExternalProtocolCarModelType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcExternalProtocolCarModelTypeEnumUserType}
 * </p>
 * <p>
 * Description: The external protocol car model type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 10.12.2021 20:44
 */
public class BCcExternalProtocolCarModelTypeEnumUserType extends BCcCommonEnumUserType<BCnExternalProtocolCarModelType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcExternalProtocolCarModelTypeEnumUserType";

	/**
	 * Constructs {@link BCcExternalProtocolCarModelTypeEnumUserType}
	 */
	public BCcExternalProtocolCarModelTypeEnumUserType() {
		super(BCnExternalProtocolCarModelType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
