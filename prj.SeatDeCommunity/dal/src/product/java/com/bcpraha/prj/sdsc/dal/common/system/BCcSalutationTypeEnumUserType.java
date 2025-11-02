package com.bcpraha.prj.sdsc.dal.common.system;

import com.bcpraha.prj.sdsc.bl.common.system.BCnSalutationType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcSalutationTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for the salutation type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 13.12.2013 15:53:39
 * @version $Rev: 17 $
 */
public class BCcSalutationTypeEnumUserType extends BCcCommonEnumUserType<BCnSalutationType> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.system.BCcSalutationTypeEnumUserType";

	/**
	 * Constructs {@link BCcSalutationTypeEnumUserType}
	 */
	public BCcSalutationTypeEnumUserType() {
		super(BCnSalutationType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
