package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBuybackType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolBuybackTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol buyuback type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 320 $
 * @date 8.10.2020 12:20:39
 */
public class BCcProtocolBuybackTypeEnumUserType extends BCcCommonEnumUserType<BCnProtocolBuybackType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolBuybackTypeEnumUserType";

	/**
	 * Constructs {@link BCcProtocolBuybackTypeEnumUserType}
	 */
	public BCcProtocolBuybackTypeEnumUserType() {
		super(BCnProtocolBuybackType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
