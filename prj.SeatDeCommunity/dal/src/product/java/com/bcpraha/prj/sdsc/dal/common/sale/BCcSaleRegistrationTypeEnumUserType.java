package com.bcpraha.prj.sdsc.dal.common.sale;

import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcSaleRegistrationTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for the sale registration type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/21/2018 12:32 PM
 */
public class BCcSaleRegistrationTypeEnumUserType extends BCcCommonEnumUserType<BCnSaleRegistrationType> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.sale.BCcSaleRegistrationTypeEnumUserType";

	/**
	 * Construct {@link BCcSaleRegistrationTypeEnumUserType}
	 */
	public BCcSaleRegistrationTypeEnumUserType() {
		super(BCnSaleRegistrationType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
