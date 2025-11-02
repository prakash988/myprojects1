package com.bcpraha.prj.psafs.dal.common.extsys;

import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;


/**
 * <p>Title: {@link BCcExternalSystemDataExportTypeEnumUserType}</p>
 * <p>Description: User type for external system data export type enum</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 21:44:39
 * @version $Rev: 170 $
 *
 */
public class BCcExternalSystemDataExportTypeEnumUserType extends BCcCommonEnumUserType<BCnExternalSystemDataExportType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.extsys.BCcExternalSystemDataExportTypeEnumUserType"; 
	
	/**
	 * Constructs {@link BCcExternalSystemDataExportTypeEnumUserType}
	 */
	public BCcExternalSystemDataExportTypeEnumUserType() {
		super(BCnExternalSystemDataExportType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
