package com.bcpraha.prj.sdsc.dal.common.resource;

import com.bcpraha.prj.sdsc.bl.common.resource.BCnImageType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcImageTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for the image type enum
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
public class BCcImageTypeEnumUserType extends BCcCommonEnumUserType<BCnImageType> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.resource.BCcImageTypeEnumUserType";

	/**
	 * Constructs {@link BCcImageTypeEnumUserType}
	 */
	public BCcImageTypeEnumUserType() {
		super(BCnImageType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
