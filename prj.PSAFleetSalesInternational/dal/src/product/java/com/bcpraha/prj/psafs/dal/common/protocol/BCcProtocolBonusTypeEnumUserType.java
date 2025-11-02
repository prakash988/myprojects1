package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBonusType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolBonusTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol bonus type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 23.10.2015 12:16:39
 * @version $Rev: 320 $
 */
public class BCcProtocolBonusTypeEnumUserType extends BCcCommonEnumUserType<BCnProtocolBonusType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolBonusTypeEnumUserType";

	/**
	 * Constructs {@link BCcProtocolBonusTypeEnumUserType}
	 */
	public BCcProtocolBonusTypeEnumUserType() {
		super(BCnProtocolBonusType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
