package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCreationStrategy;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolCreationStrategyEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol creation strategy user type enum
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
public class BCcProtocolCreationStrategyEnumUserType extends BCcCommonEnumUserType<BCnProtocolCreationStrategy> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolCreationStrategyEnumUserType";

	/**
	 * Constructs {@link BCcProtocolCreationStrategyEnumUserType}
	 */
	public BCcProtocolCreationStrategyEnumUserType() {
		super(BCnProtocolCreationStrategy.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
