package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCarModelSetType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolCarModelSetTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol car model set type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 8.20.2020 8:20:39
 * @version $Rev: 320 $
 */
public class BCcProtocolCarModelSetTypeEnumUserType extends BCcCommonEnumUserType<BCnProtocolCarModelSetType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolCarModelSetTypeEnumUserType";

	/**
	 * Constructs {@link BCcProtocolCarModelSetTypeEnumUserType}
	 */
	public BCcProtocolCarModelSetTypeEnumUserType() {
		super(BCnProtocolCarModelSetType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
