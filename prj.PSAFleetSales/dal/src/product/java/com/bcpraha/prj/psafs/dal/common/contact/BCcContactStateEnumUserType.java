package com.bcpraha.prj.psafs.dal.common.contact;

import com.bcpraha.prj.psafs.bl.common.contact.BCnContactState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;


/**
 * <p>Title: {@link BCcContactStateEnumUserType}</p>
 * <p>Description: User type for contact state enum</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 21:44:39
 * @version $Rev$
 *
 */
public class BCcContactStateEnumUserType extends BCcCommonEnumUserType<BCnContactState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.contact.BCcContactStateEnumUserType"; 
	
	/**
	 * Constructs {@link BCcContactStateEnumUserType}
	 */
	public BCcContactStateEnumUserType() {
		super(BCnContactState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
