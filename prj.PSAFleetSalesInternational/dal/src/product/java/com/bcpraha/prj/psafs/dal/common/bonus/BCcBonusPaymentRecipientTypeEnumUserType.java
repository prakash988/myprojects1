package com.bcpraha.prj.psafs.dal.common.bonus;

import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPaymentRecipientType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcBonusPaymentRecipientTypeEnumUserType}
 * </p>
 * <p>
 * Description: bonus payment recipient type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/26/2021 2:32 PM
 */
public class BCcBonusPaymentRecipientTypeEnumUserType extends BCcCommonEnumUserType<BCnBonusPaymentRecipientType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusPaymentRecipientTypeEnumUserType";

	/**
	 * Constructs {@link BCcBonusPaymentRecipientTypeEnumUserType}
	 */
	public BCcBonusPaymentRecipientTypeEnumUserType() {
		super(BCnBonusPaymentRecipientType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}