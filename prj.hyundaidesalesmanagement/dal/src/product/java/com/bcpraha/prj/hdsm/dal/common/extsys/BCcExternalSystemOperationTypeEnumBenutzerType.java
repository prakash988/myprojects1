package com.bcpraha.prj.hdsm.dal.common.extsys;

import com.bcpraha.prj.hdsm.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.hdsm.dal.common.BCcCommonEnumBenutzerType;

/**
 * <p>Title: {@link BCcExternalSystemOperationTypeEnumBenutzerType}</p>
 * <p>Description: User type for external system operation type enum</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 21:44:39
 * @version $Rev: 170 $
 *
 */
public class BCcExternalSystemOperationTypeEnumBenutzerType extends BCcCommonEnumBenutzerType<BCnExternalSystemOperationType> {

	public static final String PATH = "com.bcpraha.prj.hdsm.dal.common.extsys.BCcExternalSystemOperationTypeEnumBenutzerType";
	
	/**
	 * Constructs {@link BCcExternalSystemOperationTypeEnumBenutzerType}
	 */
	public BCcExternalSystemOperationTypeEnumBenutzerType() {
		super(BCnExternalSystemOperationType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
