package com.bcpraha.prj.psafs.dal.common.contact;

import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTargetType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;


/**
 * <p>Title: {@link BCcContactTargetTypeEnumUserType}</p>
 * <p>Description: User type for contact target type enum</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 21:44:39
 * @version $Rev$
 *
 */
public class BCcContactTargetTypeEnumUserType extends BCcCommonEnumUserType<BCnContactTargetType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.contact.BCcContactTargetTypeEnumUserType"; 
	
	/**
	 * Constructs {@link BCcContactTargetTypeEnumUserType}
	 */
	public BCcContactTargetTypeEnumUserType() {
		super(BCnContactTargetType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
