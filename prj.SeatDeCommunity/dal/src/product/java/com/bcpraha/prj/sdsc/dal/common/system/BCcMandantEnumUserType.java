package com.bcpraha.prj.sdsc.dal.common.system;

import com.bcpraha.prj.sdsc.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcMandantEnumUserType}
 * </p>
 * <p>
 * Description: User type for mandant enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 3.2.2013 16:09:39
 * @version $Rev: 17 $
 */
public class BCcMandantEnumUserType extends BCcCommonEnumUserType<BCnMandant> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.system.BCcMandantEnumUserType";

	/**
	 * Constructs {@link BCcMandantEnumUserType}
	 */
	public BCcMandantEnumUserType() {
		super(BCnMandant.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
