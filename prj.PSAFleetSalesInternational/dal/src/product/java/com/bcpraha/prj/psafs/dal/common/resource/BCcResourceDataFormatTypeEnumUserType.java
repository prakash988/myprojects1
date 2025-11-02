package com.bcpraha.prj.psafs.dal.common.resource;

import com.bcpraha.prj.psafs.bl.common.resource.BCnResourceDataFormatType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;


/**
 * <p>Title: {@link BCcResourceDataFormatTypeEnumUserType}</p>
 * <p>Description: User type for resource data format type enum</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 19:58:39
 * @version $Rev$
 *
 */
public class BCcResourceDataFormatTypeEnumUserType extends BCcCommonEnumUserType<BCnResourceDataFormatType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.resource.BCcResourceDataFormatTypeEnumUserType"; 
	
	/**
	 * Constructs {@link BCcResourceDataFormatTypeEnumUserType}
	 */
	public BCcResourceDataFormatTypeEnumUserType() {
		super(BCnResourceDataFormatType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
