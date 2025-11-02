package com.bcpraha.prj.psafs.bl.common.customer;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCnCustomerContractConditionTemplateType}
 * </p>
 * <p>
 * Description: Customer contract condition template type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.07.2018 12:25
 */
@PlEnum(generateConstants = true)
public enum BCnCustomerContractConditionTemplateType implements BCiLocalizedEnumItem {

	PEU_1(
			"Internal peu 1 template",
			"PEU_1",
			BCnMandant.PEUGEOT,
			true,
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACTCONDTIONTEMPLATETYPE_PEU1),
	PEU_2(
			"Internal peu 1 template",
			"PEU_2",
			BCnMandant.PEUGEOT,
			true,
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACTCONDTIONTEMPLATETYPE_PEU2),
	CIT(
			"Internal cit 1 template",
			"CIT",
			BCnMandant.CITROEN,
			true,
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACTCONDTIONTEMPLATETYPE_CIT),
	CAR_MODEL_SET_PEU_1(
			"Peu 1 template based on car model set",
			"CMSPEU_1",
			BCnMandant.PEUGEOT,
			false,
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACTCONDTIONTEMPLATETYPE_CARMODEL2),
	CAR_MODEL_SET_PEU_2(
			"Peu 2 template based on car model set",
			"CMSPEU_2",
			BCnMandant.PEUGEOT,
			false,
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACTCONDTIONTEMPLATETYPE_CARMODEL),
	CAR_MODEL_SET_CIT(
			"CIT template based on car model set",
			"CMSCIT",
			BCnMandant.CITROEN,
			false,
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACTCONDTIONTEMPLATETYPE_CARMODEL1),
	CAR_MODEL_SET_DS(
			"DS template based on car model set",
			"CMSDS",
			BCnMandant.DS,
			false,
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACTCONDTIONTEMPLATETYPE_CARMODEL3);

	private final BCnMandant mandant;
	private final boolean internal;
	private final String templateCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCustomerContractConditionTemplateType(
			String aText, String aTemplateCode, BCnMandant aMandant,
			boolean aInternal,
			BCiResourceKey aLocalizationKey) {
		mandant = aMandant;
		internal = aInternal;
		templateCode = aTemplateCode;
		text = aText;
		localizationKey = aLocalizationKey;
	}

	/**
	 * Gets mandant
	 *
	 * @return value of mandant
	 */
	public BCnMandant getMandant() {
		return mandant;
	}

	/**
	 * Gets internal
	 *
	 * @return value of internal
	 */
	public boolean isInternal() {
		return internal;
	}

	/**
	 * Gets templateCode
	 *
	 * @return value of templateCode
	 */
	public String getTemplateCode() {
		return templateCode;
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
