package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolFinancingTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol financing type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 05.11.2021 9:47:39
 * @version $Rev: 320 $
 */
public class BCcProtocolFinancingTypeEnumUserType extends BCcCommonEnumUserType<BCnProtocolFinancingType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolFinancingTypeEnumUserType";

	/**
	 * Constructs {@link BCcProtocolFinancingTypeEnumUserType}
	 */
	public BCcProtocolFinancingTypeEnumUserType() {
		super(BCnProtocolFinancingType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
