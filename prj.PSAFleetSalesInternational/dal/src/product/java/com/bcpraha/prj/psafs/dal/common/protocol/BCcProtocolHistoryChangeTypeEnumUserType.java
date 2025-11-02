package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolHistoryChangeType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolHistoryChangeTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol history change type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 19.5.2021 23:51:39
 * @version $Rev: 320 $
 */
public class BCcProtocolHistoryChangeTypeEnumUserType extends BCcCommonEnumUserType<BCnProtocolHistoryChangeType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolHistoryChangeTypeEnumUserType";

	/**
	 * Constructs {@link BCcProtocolHistoryChangeTypeEnumUserType}
	 */
	public BCcProtocolHistoryChangeTypeEnumUserType() {
		super(BCnProtocolHistoryChangeType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
