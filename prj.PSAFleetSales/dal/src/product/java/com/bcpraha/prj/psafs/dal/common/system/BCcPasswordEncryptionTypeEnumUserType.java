package com.bcpraha.prj.psafs.dal.common.system;

import com.bcpraha.prj.psafs.bl.common.system.BCnPasswordEncryptionType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcPasswordEncryptionTypeEnumUserType}</p>
 * <p>Description: User type for the password encryption type enum</p>
 * <p>Copyright: Copyright (c) 2020 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 5.5.2020 13:39:39
 */
public class BCcPasswordEncryptionTypeEnumUserType extends BCcCommonEnumUserType<BCnPasswordEncryptionType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.system.BCcPasswordEncryptionTypeEnumUserType";

	/**
	 * Constructs {@link BCcPasswordEncryptionTypeEnumUserType}
	 */
	public BCcPasswordEncryptionTypeEnumUserType() {
		super(BCnPasswordEncryptionType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
