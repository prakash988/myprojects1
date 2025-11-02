package com.bcpraha.prj.sdbp.dal.common.resource;

import com.bcpraha.prj.sdbp.bl.common.resource.BCnVirusScanResultType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcVirusScanResultTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for resource data format type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 16.2.2016 21:33:39
 * @version $Rev: 17 $
 */
public class BCcVirusScanResultTypeEnumUserType extends BCcCommonEnumUserType<BCnVirusScanResultType> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.resource.BCcVirusScanResultTypeEnumUserType";

	/**
	 * Constructs {@link BCcVirusScanResultTypeEnumUserType}
	 */
	public BCcVirusScanResultTypeEnumUserType() {
		super(BCnVirusScanResultType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
