package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAccountingDefinitionState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolAccountingDefinitionStateEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol accounting definition state enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Simon Kohout
 * @version $Rev: 320 $
 * @date 19.5.2023 09:41:39
 */
public class BCcProtocolAccountingDefinitionStateEnumUserType extends BCcCommonEnumUserType<BCnProtocolAccountingDefinitionState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolAccountingDefinitionStateEnumUserType";

	/**
	 * Constructs {@link BCcProtocolAccountingDefinitionStateEnumUserType}
	 */
	public BCcProtocolAccountingDefinitionStateEnumUserType() {
		super(BCnProtocolAccountingDefinitionState.class);
	}

}
