package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolMassOperationTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol mass operation type enum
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
public class BCcProtocolMassOperationTypeEnumUserType extends BCcCommonEnumUserType<BCnProtocolMassOperationType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolMassOperationTypeEnumUserType";

	/**
	 * Constructs {@link BCcProtocolMassOperationTypeEnumUserType}
	 */
	public BCcProtocolMassOperationTypeEnumUserType() {
		super(BCnProtocolMassOperationType.class);
	}

}
