package com.bcpraha.prj.hdsm.dal.common.resource;

import com.bcpraha.prj.hdsm.bl.common.resource.BCnResourceDataFormatType;
import com.bcpraha.prj.hdsm.dal.common.BCcCommonEnumBenutzerType;

/**
 * <p>Title: {@link BCcResourceDataFormatTypeEnumBenutzerType}</p>
 * <p>Description: User type for resource data format type enum</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 19:58:39
 * @version $Rev: 3176 $
 *
 */
public class BCcResourceDataFormatTypeEnumBenutzerType extends BCcCommonEnumBenutzerType<BCnResourceDataFormatType> {

	public static final String PATH = "com.bcpraha.prj.hdsm.dal.common.resource.BCcResourceDataFormatTypeEnumBenutzerType";
	
	/**
	 * Constructs {@link BCcResourceDataFormatTypeEnumBenutzerType}
	 */
	public BCcResourceDataFormatTypeEnumBenutzerType() {
		super(BCnResourceDataFormatType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
