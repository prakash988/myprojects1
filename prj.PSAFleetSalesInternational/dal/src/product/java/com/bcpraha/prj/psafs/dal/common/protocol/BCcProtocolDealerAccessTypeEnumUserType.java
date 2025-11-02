package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolDealerAccessTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol dealer access type enum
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
public class BCcProtocolDealerAccessTypeEnumUserType extends BCcCommonEnumUserType<BCnProtocolDealerAccessType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolDealerAccessTypeEnumUserType";

	/**
	 * Constructs {@link BCcProtocolDealerAccessTypeEnumUserType}
	 */
	public BCcProtocolDealerAccessTypeEnumUserType() {
		super(BCnProtocolDealerAccessType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
