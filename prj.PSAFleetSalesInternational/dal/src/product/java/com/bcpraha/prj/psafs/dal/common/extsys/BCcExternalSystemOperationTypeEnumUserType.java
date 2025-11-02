package com.bcpraha.prj.psafs.dal.common.extsys;

import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;


/**
 * <p>Title: {@link BCcExternalSystemOperationTypeEnumUserType}</p>
 * <p>Description: User type for external system operation type enum</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 21:44:39
 * @version $Rev: 170 $
 *
 */
public class BCcExternalSystemOperationTypeEnumUserType extends BCcCommonEnumUserType<BCnExternalSystemOperationType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.extsys.BCcExternalSystemOperationTypeEnumUserType"; 
	
	/**
	 * Constructs {@link BCcExternalSystemOperationTypeEnumUserType}
	 */
	public BCcExternalSystemOperationTypeEnumUserType() {
		super(BCnExternalSystemOperationType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
