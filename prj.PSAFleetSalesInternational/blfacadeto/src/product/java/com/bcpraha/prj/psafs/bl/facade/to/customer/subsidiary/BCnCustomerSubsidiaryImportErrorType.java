package com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary;

import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCustomerSubsidiaryImportErrorType}
 * </p>
 * <p>
 * Description: Customer subsidiary import error type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.02.2022 11:55
 */
public enum BCnCustomerSubsidiaryImportErrorType implements BCiLocalizedEnumItem {
	MANDATORY_DATA_MISSING(
			"Mandatory data missiong",
			BCrgPSAFSBundle.CUSTOMERSUBSIDIARY_ENUM_CUSTOMERSUBSIDIARYIMPORTERRORTYPE_M,
			BCrgPSAFSBundle.CUSTOMERSUBSIDIARY_ENUM_CUSTOMERSUBSIDIARYIMPORTERRORTYPE_M1),
	PROMO_CODE_OVERLAPPING(
			"Start date in the past and promo code overlapping",
			BCrgPSAFSBundle.CUSTOMERSUBSIDIARY_ENUM_CUSTOMERSUBSIDIARYIMPORTERRORTYPE_P,
			BCrgPSAFSBundle.CUSTOMERSUBSIDIARY_ENUM_CUSTOMERSUBSIDIARYIMPORTERRORTYPE_P1),
	PROTOCOL_REQUEST_EXIST(
			"Start date in the past and promo code overlapping",
			BCrgPSAFSBundle.CUSTOMERSUBSIDIARY_ENUM_CUSTOMERSUBSIDIARYIMPORTERRORTYPE_P2,
			BCrgPSAFSBundle.CUSTOMERSUBSIDIARY_ENUM_CUSTOMERSUBSIDIARYIMPORTERRORTYPE_P3),
	CUSTOMER_CARE_TYPE_CONFLICT(
			"Future start date and CML-conflict.",
			BCrgPSAFSBundle.CUSTOMERSUBSIDIARY_ENUM_CUSTOMERSUBSIDIARYIMPORTERRORTYPE_C,
			BCrgPSAFSBundle.CUSTOMERSUBSIDIARY_ENUM_CUSTOMERSUBSIDIARYIMPORTERRORTYPE_C1),
	PARENT_CUSTOMER_IS_SUBSIDIARY(
			"Start date in the past and promo code overlapping",
			BCrgPSAFSBundle.CUSTOMERSUBSIDIARY_ENUM_CUSTOMERSUBSIDIARYIMPORTERRORTYPE_P4,
			BCrgPSAFSBundle.CUSTOMERSUBSIDIARY_ENUM_CUSTOMERSUBSIDIARYIMPORTERRORTYPE_P5),
	CUSTOMER_SUBSIDIARY_HAS_OWN_SUBSIDIARIES(
			"Some clients are parent companies and cannot be imported.",
			BCrgPSAFSBundle.CUSTOMERSUBSIDIARY_ENUM_CUSTOMERSUBSIDIARYIMPORTERRORTYPE_C2,
			BCrgPSAFSBundle.CUSTOMERSUBSIDIARY_ENUM_CUSTOMERSUBSIDIARYIMPORTERRORTYPE_C3),
	NO_DATA(
			"Some clients are parent companies and cannot be imported.",
			BCrgPSAFSBundle.CUSTOMERSUBSIDIARY_ENUM_CUSTOMERSUBSIDIARYIMPORTERRORTYPE_M2,
			BCrgPSAFSBundle.CUSTOMERSUBSIDIARY_ENUM_CUSTOMERSUBSIDIARYIMPORTERRORTYPE_M3),
	INVALID_DATA(
			"Mandatory data missiong",
			BCrgPSAFSBundle.CUSTOMERSUBSIDIARY_ENUM_CUSTOMERSUBSIDIARYIMPORTERRORTYPE_I,
			BCrgPSAFSBundle.CUSTOMERSUBSIDIARY_ENUM_CUSTOMERSUBSIDIARYIMPORTERRORTYPE_I1);

	private final String text;
	private final BCiResourceKey localizationKey;
	private final BCiResourceKey longLocalizationKey;

	BCnCustomerSubsidiaryImportErrorType(
			String aText,
			BCiResourceKey aLocalizationKey,
			BCiResourceKey aLongLocalizationKey) {
		text = aText;
		localizationKey = aLocalizationKey;
		longLocalizationKey = aLongLocalizationKey;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	/**
	 * @return the "long" localization key
	 */
	public BCiResourceKey getLongLocalizationKey() {
		return longLocalizationKey;
	}
}