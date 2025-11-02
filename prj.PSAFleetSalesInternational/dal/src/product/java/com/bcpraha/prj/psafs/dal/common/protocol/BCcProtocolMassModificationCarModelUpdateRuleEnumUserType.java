package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelUpdateRule;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationCarModelUpdateRuleEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol mass modification car model update rule enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 320 $
 * @date 8.2.2023 22:41:39
 */
public class BCcProtocolMassModificationCarModelUpdateRuleEnumUserType
		extends BCcCommonEnumUserType<BCnProtocolMassModificationCarModelUpdateRule> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolMassModificationCarModelUpdateRuleEnumUserType";

	/**
	 * Constructs {@link BCcProtocolMassModificationCarModelUpdateRuleEnumUserType}
	 */
	public BCcProtocolMassModificationCarModelUpdateRuleEnumUserType() {
		super(BCnProtocolMassModificationCarModelUpdateRule.class);
	}

}
