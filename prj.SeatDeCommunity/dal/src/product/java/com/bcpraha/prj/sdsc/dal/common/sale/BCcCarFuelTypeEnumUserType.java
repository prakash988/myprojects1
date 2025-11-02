package com.bcpraha.prj.sdsc.dal.common.sale;

import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarFuelType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcCarFuelTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for the car fuel type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 13.03.2018 10:41:39
 * @version $Rev: 17 $
 */
public class BCcCarFuelTypeEnumUserType extends BCcCommonEnumUserType<BCnCarFuelType> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.sale.BCcCarFuelTypeEnumUserType";

	/**
	 * Constructs {@link BCcCarFuelTypeEnumUserType}
	 */
	public BCcCarFuelTypeEnumUserType() {
		super(BCnCarFuelType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
