package com.bcpraha.prj.psafs.dal.common.bonus;

import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusSalesEvaluationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcBonusSaleEvaluationTypeEnumUserType}
 * </p>
 * <p>
 * Description: Bonus sale evaluation type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 28.03.2022 0:09
 */
public class BCcBonusSaleEvaluationTypeEnumUserType extends BCcCommonEnumUserType<BCnBonusSalesEvaluationType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusSaleEvaluationTypeEnumUserType";

	/**
	 * Constructs {@link BCcBonusSaleEvaluationTypeEnumUserType}
	 */
	public BCcBonusSaleEvaluationTypeEnumUserType() {
		super(BCnBonusSalesEvaluationType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
