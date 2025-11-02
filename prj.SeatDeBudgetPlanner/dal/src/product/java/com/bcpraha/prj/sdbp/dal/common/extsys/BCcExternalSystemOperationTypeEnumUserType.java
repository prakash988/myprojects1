package com.bcpraha.prj.sdbp.dal.common.extsys;

import com.bcpraha.prj.sdbp.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcExternalSystemOperationTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for external system operation type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/27/2021 7:55 AM
 */
public class BCcExternalSystemOperationTypeEnumUserType extends BCcCommonEnumUserType<BCnExternalSystemOperationType> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.extsys.BCcExternalSystemOperationTypeEnumUserType";

	/**
	 * Constructs {@link BCcExternalSystemOperationTypeEnumUserType}
	 */
	public BCcExternalSystemOperationTypeEnumUserType() {
		super(BCnExternalSystemOperationType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
