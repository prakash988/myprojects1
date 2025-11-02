package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupPromoCodeSelectionType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcScoringGroupPromoCodeSelectionTypeEnumUserType}
 * </p>
 * <p>
 * Description: Promo code selection type enum user yype
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.07.2023 11:57
 */
public class BCcScoringGroupPromoCodeSelectionTypeEnumUserType extends BCcCommonEnumUserType<BCnScoringGroupPromoCodeSelectionType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcScoringGroupPromoCodeSelectionTypeEnumUserType";

	/**
	 * Constructs {@link BCcScoringGroupPromoCodeSelectionTypeEnumUserType}
	 */
	public BCcScoringGroupPromoCodeSelectionTypeEnumUserType() {
		super(BCnScoringGroupPromoCodeSelectionType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}
