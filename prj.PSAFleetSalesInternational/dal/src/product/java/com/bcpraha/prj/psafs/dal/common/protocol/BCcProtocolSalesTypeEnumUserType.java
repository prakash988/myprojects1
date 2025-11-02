package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolSalesTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol sales type enum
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
public class BCcProtocolSalesTypeEnumUserType extends BCcCommonEnumUserType<BCnProtocolSalesType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolSalesTypeEnumUserType";

	/**
	 * Constructs {@link BCcProtocolSalesTypeEnumUserType}
	 */
	public BCcProtocolSalesTypeEnumUserType() {
		super(BCnProtocolSalesType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
