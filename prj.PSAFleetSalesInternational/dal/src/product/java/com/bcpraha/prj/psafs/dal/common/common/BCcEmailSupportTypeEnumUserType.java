package com.bcpraha.prj.psafs.dal.common.common;

import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;


/**
 * <p>Title: {@link BCcEmailSupportTypeEnumUserType}</p>
 * <p>Description: User type for email support type enum</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 21:44:39
 * @version $Rev: 170 $
 *
 */
public class BCcEmailSupportTypeEnumUserType extends BCcCommonEnumUserType<BCnEmailSupportType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.common.BCcEmailSupportTypeEnumUserType"; 
	
	/**
	 * Constructs {@link BCcEmailSupportTypeEnumUserType}
	 */
	public BCcEmailSupportTypeEnumUserType() {
		super(BCnEmailSupportType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
