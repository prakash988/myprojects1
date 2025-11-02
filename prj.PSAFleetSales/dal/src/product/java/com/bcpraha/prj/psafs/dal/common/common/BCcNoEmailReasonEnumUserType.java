package com.bcpraha.prj.psafs.dal.common.common;

import com.bcpraha.prj.psafs.bl.common.common.BCnNoEmailReason;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;


/**
 * <p>Title: {@link BCcNoEmailReasonEnumUserType}</p>
 * <p>Description: User type for no email reason enum</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 21:44:39
 * @version $Rev: 170 $
 *
 */
public class BCcNoEmailReasonEnumUserType extends BCcCommonEnumUserType<BCnNoEmailReason> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.common.BCcNoEmailReasonEnumUserType"; 
	
	/**
	 * Constructs {@link BCcNoEmailReasonEnumUserType}
	 */
	public BCcNoEmailReasonEnumUserType() {
		super(BCnNoEmailReason.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
