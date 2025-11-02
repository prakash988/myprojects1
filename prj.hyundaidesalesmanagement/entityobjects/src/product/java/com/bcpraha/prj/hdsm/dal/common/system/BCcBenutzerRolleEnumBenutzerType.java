package com.bcpraha.prj.hdsm.dal.common.system;

import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.dal.common.BCcCommonEnumBenutzerType;

/**
 * <p>Title: {@link BCcBenutzerRolleEnumBenutzerType}</p>
 * <p>Description: User type for user role enum</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 16:09:39
 * @version $Rev: 3176 $
 *
 */
public class BCcBenutzerRolleEnumBenutzerType extends BCcCommonEnumBenutzerType<BCnBenutzerRolle> {

	public static final String PATH = "com.bcpraha.prj.hdsm.dal.common.system.BCcBenutzerRolleEnumBenutzerType";
	
	/**
	 * Constructs {@link BCcBenutzerRolleEnumBenutzerType}
	 */
	public BCcBenutzerRolleEnumBenutzerType() {
		super(BCnBenutzerRolle.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
