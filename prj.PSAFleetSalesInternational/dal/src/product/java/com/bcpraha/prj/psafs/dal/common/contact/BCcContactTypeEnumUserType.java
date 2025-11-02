package com.bcpraha.prj.psafs.dal.common.contact;

import com.bcpraha.prj.psafs.bl.common.contact.BCnContactType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;


/**
 * <p>Title: {@link BCcContactTypeEnumUserType}</p>
 * <p>Description: User type for contact type enum</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 21:44:39
 * @version $Rev$
 *
 */
public class BCcContactTypeEnumUserType extends BCcCommonEnumUserType<BCnContactType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.contact.BCcContactTypeEnumUserType"; 
	
	/**
	 * Constructs {@link BCcContactTypeEnumUserType}
	 */
	public BCcContactTypeEnumUserType() {
		super(BCnContactType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
