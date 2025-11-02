package com.bcpraha.prj.hdsm.dal.common.extsys;

import com.bcpraha.prj.hdsm.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.hdsm.dal.common.BCcCommonEnumBenutzerType;


/**
 * <p>Title: {@link BCcExternalSystemDataExportTypeEnumBenutzerType}</p>
 * <p>Description: User type for external system data export type enum</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 21:44:39
 * @version $Rev: 170 $
 *
 */
public class BCcExternalSystemDataExportTypeEnumBenutzerType extends BCcCommonEnumBenutzerType<BCnExternalSystemDataExportType> {

	public static final String PATH = "com.bcpraha.prj.hdsm.dal.common.extsys.BCcExternalSystemDataExportTypeEnumBenutzerType";
	
	/**
	 * Constructs {@link BCcExternalSystemDataExportTypeEnumBenutzerType}
	 */
	public BCcExternalSystemDataExportTypeEnumBenutzerType() {
		super(BCnExternalSystemDataExportType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
