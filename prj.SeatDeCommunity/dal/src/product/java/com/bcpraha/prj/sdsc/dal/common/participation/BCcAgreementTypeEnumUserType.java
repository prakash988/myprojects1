package com.bcpraha.prj.sdsc.dal.common.participation;

import com.bcpraha.prj.sdsc.bl.common.participation.BCnAgreementType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcAgreementTypeEnumUserType}
 * </p>
 * <p>
 * Description: Agreement user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.06.2024 17:27
 */
public class BCcAgreementTypeEnumUserType extends BCcCommonEnumUserType<BCnAgreementType> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.participation.BCcAgreementTypeEnumUserType";

	/**
	 * Constructs {@link BCcAgreementTypeEnumUserType}
	 */
	public BCcAgreementTypeEnumUserType() {
		super(BCnAgreementType.class);
	}
}
