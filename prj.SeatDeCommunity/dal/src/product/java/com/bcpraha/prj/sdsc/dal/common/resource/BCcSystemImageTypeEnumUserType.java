package com.bcpraha.prj.sdsc.dal.common.resource;

import com.bcpraha.prj.sdsc.bl.common.resource.BCnSystemImageType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcSystemImageTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for the system image type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 29.11.2016 15:24:39
 * @version $Rev: 17 $
 */
public class BCcSystemImageTypeEnumUserType extends BCcCommonEnumUserType<BCnSystemImageType> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.resource.BCcSystemImageTypeEnumUserType";

	/**
	 * Constructs {@link BCcSystemImageTypeEnumUserType}
	 */
	public BCcSystemImageTypeEnumUserType() {
		super(BCnSystemImageType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
