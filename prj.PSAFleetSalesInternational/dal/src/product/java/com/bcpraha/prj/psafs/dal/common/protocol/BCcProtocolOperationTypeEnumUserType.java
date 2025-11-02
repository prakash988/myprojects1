package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolOperationTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol operation type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 320 $
 * @date 8.2.2023 22:41:39
 */
public class BCcProtocolOperationTypeEnumUserType extends BCcCommonEnumUserType<BCnProtocolOperationType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolOperationTypeEnumUserType";

	/**
	 * Constructs {@link BCcProtocolOperationTypeEnumUserType}
	 */
	public BCcProtocolOperationTypeEnumUserType() {
		super(BCnProtocolOperationType.class);
	}

}
