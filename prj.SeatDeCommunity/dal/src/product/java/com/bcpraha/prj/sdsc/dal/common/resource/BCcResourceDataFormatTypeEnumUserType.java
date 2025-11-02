package com.bcpraha.prj.sdsc.dal.common.resource;

import com.bcpraha.prj.sdsc.bl.common.resource.BCnResourceDataFormatType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcResourceDataFormatTypeEnumUserType}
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
public class BCcResourceDataFormatTypeEnumUserType extends BCcCommonEnumUserType<BCnResourceDataFormatType> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.resource.BCcResourceDataFormatTypeEnumUserType";

	/**
	 * Constructs {@link BCcResourceDataFormatTypeEnumUserType}
	 */
	public BCcResourceDataFormatTypeEnumUserType() {
		super(BCnResourceDataFormatType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
