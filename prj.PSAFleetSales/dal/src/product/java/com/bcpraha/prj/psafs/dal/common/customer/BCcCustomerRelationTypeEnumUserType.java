package com.bcpraha.prj.psafs.dal.common.customer;

import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;


/**
 * <p>Title: {@link BCcCustomerRelationTypeEnumUserType}</p>
 * <p>Description: User type for customer relation type enum</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 16:09:39
 * @version $Rev$
 *
 */
public class BCcCustomerRelationTypeEnumUserType extends BCcCommonEnumUserType<BCnCustomerRelationType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerRelationTypeEnumUserType"; 
	
	/**
	 * Constructs {@link BCcCustomerRelationTypeEnumUserType}
	 */
	public BCcCustomerRelationTypeEnumUserType() {
		super(BCnCustomerRelationType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
