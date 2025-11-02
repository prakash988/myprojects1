package com.bcpraha.prj.hdsm.dal.common.system;

import com.bcpraha.prj.hdsm.bl.common.system.BCnSsoBenutzerRolle;
import com.bcpraha.prj.hdsm.dal.common.BCcCommonEnumBenutzerType;

/**
 * <p>Title: {@link BCcSsoBenutzerRolleEnumBenutzerType}</p>
 * <p>Description: SSO Benutzer Rolle type for SSO Benutzer Rolle enum</p>
 * <p>Copyright: Copyright (c) 2019 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Stefan Felber
 * @date 28.1.2019 16:09:39
 * @version $Rev: 3176 $
 *
 */
public class BCcSsoBenutzerRolleEnumBenutzerType extends BCcCommonEnumBenutzerType<BCnSsoBenutzerRolle> {

	public static final String PATH = "com.bcpraha.prj.hdsm.dal.common.system.BCcSsoBenutzerRolleEnumBenutzerType";

	/**
	 * Constructs {@link BCcSsoBenutzerRolleEnumBenutzerType}
	 */
	public BCcSsoBenutzerRolleEnumBenutzerType() {
		super(BCnSsoBenutzerRolle.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
