package com.bcpraha.prj.psafs.dal.common.bonus;

import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusRecipientType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcBonusRecipientTypeEnumUserType}
 * </p>
 * <p>
 * Description: bonus recipient type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/26/2021 2:30 PM
 */
public class BCcBonusRecipientTypeEnumUserType extends BCcCommonEnumUserType<BCnBonusRecipientType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusRecipientTypeEnumUserType";

	/**
	 * Constructs {@link BCcBonusRecipientTypeEnumUserType}
	 */
	public BCcBonusRecipientTypeEnumUserType() {
		super(BCnBonusRecipientType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}