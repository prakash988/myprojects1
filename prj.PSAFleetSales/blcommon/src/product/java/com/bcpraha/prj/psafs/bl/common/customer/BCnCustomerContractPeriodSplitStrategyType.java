package com.bcpraha.prj.psafs.bl.common.customer;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCustomerContractPeriodSplitStrategyType}
 * </p>
 * <p>
 * Description: Customer contract period split strategy type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 25.07.2018 12:25
 */
@PlEnum(generateConstants = true)
public enum BCnCustomerContractPeriodSplitStrategyType implements BCiLocalizedEnumItem {

	USE_NEW_CONTRACT_CONDITIONS(
			"Use new contract conditions",
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACTPERIODSPLITSTRATEGYTYPE_USENE),
	COPY_PREVIOUS_BETTER_MANUALLY_CHANGED_CONTRACT_CONDITIONS(
			"Copy previous better manually changed contract conditions",
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACTPERIODSPLITSTRATEGYTYPE_COPYP),
	COPY_PREVIOUS_CONTRACT_CONDITIONS(
			"Copy previous contract conditions",
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACTPERIODSPLITSTRATEGYTYPE_COPYP1);

	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCustomerContractPeriodSplitStrategyType(
			String aText,
			BCiResourceKey aLocalizationKey) {
		text = aText;
		localizationKey = aLocalizationKey;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public String getText() {
		return text;
	}
}
