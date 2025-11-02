package com.bcpraha.prj.sdbp.dal.common.car;

import com.bcpraha.prj.sdbp.bl.common.car.BCnInvoiceType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcInvoiceTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for the invoice type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 17 $
 * @date 27.10.2014 17:43:39
 */
public class BCcInvoiceTypeEnumUserType extends BCcCommonEnumUserType<BCnInvoiceType> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.car.BCcInvoiceTypeEnumUserType";

	/**
	 * Constructs {@link BCcInvoiceTypeEnumUserType}
	 */
	public BCcInvoiceTypeEnumUserType() {
		super(BCnInvoiceType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
