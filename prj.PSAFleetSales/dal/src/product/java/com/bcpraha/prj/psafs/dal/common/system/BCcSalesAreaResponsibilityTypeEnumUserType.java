package com.bcpraha.prj.psafs.dal.common.system;

import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaResponsibilityType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;


/**
 * <p>Title: {@link BCcSalesAreaResponsibilityTypeEnumUserType}</p>
 * <p>Description: User type for mandant enum</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 16:09:39
 * @version $Rev: 17 $
 *
 */
public class BCcSalesAreaResponsibilityTypeEnumUserType extends BCcCommonEnumUserType<BCnSalesAreaResponsibilityType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.system.BCcSalesAreaResponsibilityTypeEnumUserType"; 
	
	/**
	 * Constructs {@link BCcSalesAreaResponsibilityTypeEnumUserType}
	 */
	public BCcSalesAreaResponsibilityTypeEnumUserType() {
		super(BCnSalesAreaResponsibilityType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
