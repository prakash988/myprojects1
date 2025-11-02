package com.bcpraha.prj.sdsc.dal.common.sale;

import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleBrand;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcSaleBrandTypeEnumUserType}
 * </p>
 * <p>
 * Description: Sales brand type user enum type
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
public class BCcSaleBrandTypeEnumUserType extends BCcCommonEnumUserType<BCnSaleBrand> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.sale.BCcSaleBrandTypeEnumUserType";

	/**
	 * Construct {@link BCcSaleBrandTypeEnumUserType}
	 */
	public BCcSaleBrandTypeEnumUserType() {
		super(BCnSaleBrand.class);
	}

}
