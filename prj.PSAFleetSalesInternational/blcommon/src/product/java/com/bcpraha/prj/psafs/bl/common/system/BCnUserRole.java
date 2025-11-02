package com.bcpraha.prj.psafs.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnUserRole}
 * </p>
 * <p>
 * Description: User role type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 3.2.2013 16:06:06
 */
@PlEnum(generateConstants = true)
public enum BCnUserRole implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	SUPERVISOR(
			"SUPERVISOR",
			"Supervisor",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_SUPERVISOR,
			BCnUserRoleGroup.ADMIN,
			true,
			false,
			false,
			false,
			null,
			false,
			null),

	SUPERVISOR_READONLY(
			"SUPERVISOR_READONLY",
			"Supervisor Readonly",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_SUPERVISORREADONLY,
			BCnUserRoleGroup.ADMIN,
			true,
			false,
			false,
			true,
			null,
			false,
			null),

	INTERNATIONAL_BACK_OFFICE(
			"I_BACK_OFFICE",
			"International Back Office",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_IBO,
			BCnUserRoleGroup.INTERNATIONAL,
			true,
			false,
			false,
			false,
			null,
			false,
			null),

	INTERNATIONAL_POA(
			"I_POA",
			"International POA",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_IPOA,
			BCnUserRoleGroup.INTERNATIONAL,
			true,
			false,
			false,
			false,
			null,
			false,
			null),

	INTERNATIONAL_HEAD_OF_KEY_ACCOUNT_MANAGER(
			"I_HEAD_OF_KEY_ACCOUNT_MANAGER",
			"IKAM Manager",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_IKAMMMANAGER,
			BCnUserRoleGroup.INTERNATIONAL,
			true,
			false,
			false,
			false,
			null,
			false,
			null),

	INTERNATIONAL_KEY_ACCOUNT_MANAGER(
			"I_KEY_ACCOUNT_MANAGER",
			"IKAM",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_IKAM,
			BCnUserRoleGroup.INTERNATIONAL,
			true,
			false,
			false,
			false,
			null,
			false,
			null),

	INTERNATIONAL_MARKETING(
			"I_MARKETING",
			"International Marketing",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_IMARKETING,
			BCnUserRoleGroup.INTERNATIONAL,
			true,
			false,
			false,
			false,
			null,
			false,
			null),

	INTERNATIONAL_MARKET_READ_ONLY(
			"I_MARKET_READ_ONLY",
			"International Market Read Only",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_IREAD,
			BCnUserRoleGroup.INTERNATIONAL,
			true,
			false,
			false,
			true,
			null,
			false,
			null),

	INTERNATIONAL_MARKET_MANDANT_READ_ONLY(
			"I_MARKET_MANDANT_READ_ONLY",
			"International Market Mandant Read Only",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_IREAD,
			BCnUserRoleGroup.INTERNATIONAL,
			true,
			false,
			false,
			true,
			null,
			false,
			null),

	NATIONAL_BACK_OFFICE(
			"N_BACK_OFFICE",
			"National Back Office",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_BACKOFFICE,
			BCnUserRoleGroup.NATIONAL,
			true,
			false,
			false,
			false,
			null,
			false,
			null),

	NATIONAL_POA(
			"N_POA",
			"National POA",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_NPOA,
			BCnUserRoleGroup.NATIONAL,
			true,
			false,
			false,
			false,
			null,
			false,
			null),

	NATIONAL_HEAD_OF_KEY_ACCOUNT_MANAGER(
			"N_HEAD_OF_KEY_ACCOUNT_MANAGER",
			"Head of KAM",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_HEADOFKAM,
			BCnUserRoleGroup.NATIONAL,
			true,
			false,
			false,
			false,
			null,
			false,
			null),

	NATIONAL_KEY_ACCOUNT_MANAGER(
			"N_KEY_ACCOUNT_MANAGER",
			"KAM",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_KAM,
			BCnUserRoleGroup.NATIONAL,
			true,
			false,
			false,
			false,
			null,
			true,
			null),

	NATIONAL_HEAD_OF_ZONE_MANAGER(
			"N_HEAD_OF_ZONE_MANAGER",
			"Head of Zone Manager",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_HEADOFB2BSMALLFLEET,
			BCnUserRoleGroup.NATIONAL,
			true,
			false,
			false,
			false,
			null,
			false,
			null),

	NATIONAL_ZONE_MANAGER(
			"N_ZONE_MANAGER",
			"Zone Manager",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_B2BSMALLFLEET,
			BCnUserRoleGroup.NATIONAL,
			true,
			false,
			false,
			false,
			BCnSalesAreaType.ZONE_MANAGER,
			false,
			null),

	NATIONAL_F2M_LEASER(
			"N_F2M_LEASER",
			"F2M-Leaser internal",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_F2MLEASER,
			BCnUserRoleGroup.NATIONAL,
			true,
			false,
			false,
			false,
			BCnSalesAreaType.F2M,
			false,
			null),

	NATIONAL_F2M_FINANCIAL_PARTNER(
			"N_F2M_FINANCIAL_PARTNER",
			"Financial partner (F2M)",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_F2MFINANCIALPARTNER,
			BCnUserRoleGroup.NATIONAL,
			true,
			false,
			false,
			false,
			null,
			false,
			null),

	NATIONAL_MARKETING(
			"N_MARKETING",
			"National Marketing",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_CALLCENTER,
			BCnUserRoleGroup.NATIONAL,
			true,
			false,
			false,
			false,
			null,
			false,
			null),

	NATIONAL_READ_ONLY(
			"N_READ_ONLY",
			"National Read Only",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_READONLY,
			BCnUserRoleGroup.NATIONAL,
			true,
			false,
			false,
			true,
			null,
			false,
			null),

	NATIONAL_READ_ONLY_LIMITED_SCOPE(
			"N_READ_ONLY_LIMITED_SCOPE",
			"National Read Only Limited Scope",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_NATIONALREADONLYLIMITED,
			BCnUserRoleGroup.NATIONAL,
			true,
			false,
			false,
			true,
			null,
			false,
			null),

	DEALER(
			"DEALER",
			"Dealer",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_DEALER,
			BCnUserRoleGroup.DEALER,
			true,
			false,
			false,
			false,
			null,
			false,
			null),

	CUSTOMER(
			"CUSTOMER",
			"Customer",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_CUSTOMER,
			BCnUserRoleGroup.CUSTOMER,
			true,
			false,
			false,
			false,
			null,
			false,
			null),

	MAIN_CUSTOMER_USER(
			"MAIN_CUSTOMER_USER",
			"Main customer user",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_MAINCUSTOMERUSER1,
			BCnUserRoleGroup.CUSTOMER,
			true,
			false,
			false,
			false,
			null,
			false,
			CUSTOMER),

	CUSTOMER_USER(
			"CUSTOMER_USER",
			"Customer user",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_MAINCUSTOMERUSER,
			BCnUserRoleGroup.CUSTOMER,
			true,
			false,
			false,
			false,
			null,
			false,
			CUSTOMER),

	NATIONAL_F2M_CONTROLLER(
			"N_F2M_CONTROLLER",
			"National F2M Controller",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_NATIONALF2MCONTROLLER,
			BCnUserRoleGroup.NATIONAL,
			true,
			true,
			false,
			false,
			null,
			false,
			null),

	NATIONAL_F2M_SALES(
			"N_F2M_SALES",
			"National F2M Sales",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_NATIONALF2MSALES,
			BCnUserRoleGroup.NATIONAL,
			true,
			true,
			false,
			false,
			null,
			false,
			null),

	NATIONAL_USED_CAR_DIRECTOR(
			"N_USED_CAR_DIRECTOR",
			"National Used Car Director",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_NATIONALUSEDCARDIRECTOR,
			BCnUserRoleGroup.NATIONAL,
			true,
			true,
			false,
			false,
			null,
			false,
			null),

	NATIONAL_B2B_DIRECTOR(
			"N_B2B_DIRECTOR",
			"National B2B Director",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_NATIONALB2BDIRECTOR,
			BCnUserRoleGroup.NATIONAL,
			true,
			true,
			false,
			false,
			null,
			false,
			null),

	NATIONAL_BRAND_DIRECTOR(
			"N_BRAND_DIRECTOR",
			"National Brand Director",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_NATIONALBRANDDIRECTOR,
			BCnUserRoleGroup.NATIONAL,
			true,
			true,
			false,
			false,
			null,
			false,
			null),

	NATIONAL_FINANCE_DIRECTOR(
			"N_FINANCE_DIRECTOR",
			"National Finance Director",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_NATIONALFINANCEDIRECTOR,
			BCnUserRoleGroup.NATIONAL,
			true,
			true,
			false,
			false,
			null,
			false,
			null),

	NATIONAL_MANAGING_DIRECTOR(
			"N_MANAGING_DIRECTOR",
			"National Managing Director",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_NATIONALMANAGINGDIRECTOR,
			BCnUserRoleGroup.NATIONAL,
			true,
			true,
			false,
			false,
			null,
			false,
			null),

	NATIONAL_PAYMENT_TERM_FINANCE_CONTROLLING_LOCAL(
			"N_PT_FINANCE_CONTROLLING_LOCAL",
			"National Finance Controlling Local",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_NATIONALPTFINCTRLLOC,
			BCnUserRoleGroup.NATIONAL,
			true,
			false,
			true,
			false,
			null,
			false,
			null),

	NATIONAL_PAYMENT_TERM_FINANCE_CONTROLLING_REGIONAL(
			"N_PT_FINANCE_CONTROLLING_REG",
			"National Finance Controlling Regional",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_NATIONALPTFINCTRLREG,
			BCnUserRoleGroup.NATIONAL,
			true,
			false,
			true,
			false,
			null,
			false,
			null),

	NATIONAL_PAYMENT_TERM_FINANCE_TREASURE_LOCAL(
			"N_PT_FINANCE_TREASURE_LOCAL",
			"National Finance Treasure Local",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_NATIONALPTFINTREASURELOC,
			BCnUserRoleGroup.NATIONAL,
			true,
			false,
			true,
			false,
			null,
			false,
			null),

	NATIONAL_PAYMENT_TERM_FINANCE_TREASURE_REGIONAL(
			"N_PT_FINANCE_TREASURE_REG",
			"National Finance Treasure Regional",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_NATIONALPTFINTREASUREREG,
			BCnUserRoleGroup.NATIONAL,
			true,
			false,
			true,
			false,
			null,
			false,
			null),

	NATIONAL_PAYMENT_TERM_FINANCE_CONTROLLING(
			"N_PT_FINANCE_CONTROLLING",
			"National Finance Controlling",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_NATIONALPTFINCTRL,
			BCnUserRoleGroup.NATIONAL,
			true,
			false,
			true,
			false,
			null,
			false,
			null),

	INTERNATIONAL_USED_CAR_DIRECTOR(
			"I_USED_CAR_DIRECTOR",
			"International Used Car Director",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_INTERNATIONALUSEDCARDIRECTOR,
			BCnUserRoleGroup.INTERNATIONAL,
			true,
			true,
			false,
			false,
			null,
			false,
			null),

	INTERNATIONAL_F2M_LEASER(
			"I_F2ML",
			"International F2M-Leaser",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_INTERNATIONALF2ML,
			BCnUserRoleGroup.INTERNATIONAL,
			true,
			true,
			false,
			false,
			null,
			false,
			null),

	INTERNATIONAL_B2B_RAC_FINANCE(
			"I_B2B_RAC_FINANCE",
			"Central B2B/RAC Finance",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_INTERNATIONALB2BRACFINANCE,
			BCnUserRoleGroup.INTERNATIONAL,
			true,
			true,
			false,
			false,
			null,
			false,
			null),

	INTERNATIONAL_B2B_SALES(
			"I_B2B_SALES",
			"Central B2B Sales",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_INTERNATIONALB2BSALES,
			BCnUserRoleGroup.INTERNATIONAL,
			true,
			true,
			false,
			false,
			null,
			false,
			null),

	INTERNATIONAL_RAC_SALES(
			"I_RAC_SALES",
			"Central RAC Sales",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_INTERNATIONALRACSALES,
			BCnUserRoleGroup.INTERNATIONAL,
			true,
			true,
			false,
			false,
			null,
			false,
			null),

	INTERNATIONAL_LCV_DIRECTOR(
			"I_LCV_DIRECTOR",
			"LCV Director",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_INTERNATIONALLCVDIRECTOR,
			BCnUserRoleGroup.INTERNATIONAL,
			true,
			true,
			false,
			false,
			null,
			false,
			null),

	INTERNATIONAL_BRAND_LEADER(
			"I_BRAND_LEADER",
			"Brand Leader",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_INTERNATIONALBRANDLEADER,
			BCnUserRoleGroup.INTERNATIONAL,
			true,
			true,
			false,
			false,
			null,
			false,
			null),

	NATIONAL_FA_POA(
			"N_FA_POA",
			"FA POA",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_NATIONALFAPOA,
			BCnUserRoleGroup.NATIONAL,
			true,
			true,
			false,
			false,
			null,
			false,
			null),

	SUPERVISOR_FA(
			"SUPERVISOR_FA",
			"Supervisor Financial Approval",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_SUPERVISOR1,
			BCnUserRoleGroup.ADMIN,
			true,
			true,
			false,
			false,
			null,
			false,
			null),

	SUPERVISOR_CONFIDENTIAL(
			"SUPERVISOR_CONFIDENTIAL",
			"Supervisor Confidential",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_SUPERVISORCONFIDENTIAL,
			BCnUserRoleGroup.ADMIN,
			true,
			true,
			false,
			false,
			null,
			false,
			null),

	WS_SDH(
			"WS_SDH",
			"Webservice SDH",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_WSSDH,
			BCnUserRoleGroup.WEBSERVICE,
			false,
			false,
			false,
			false,
			null,
			false,
			null),

	WS_C1ST_CONSULT_SOLICITATION(
			"WS_C1ST_CONSULT_SOLICITATION",
			"Webservice C1ST (Consultation 4 Solicitation)",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_WSC1ST,
			BCnUserRoleGroup.WEBSERVICE,
			false,
			false,
			false,
			false,
			null,
			false,
			null),

	WS_CONTRIB_RENTABILITY(
			"WS_CONTRIB_RENTABILITY",
			"Webservice Contrib Rentability",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_WSCONTRIBRENTABILITY,
			BCnUserRoleGroup.WEBSERVICE,
			false,
			false,
			false,
			false,
			null,
			false,
			null),

	WS_CONTRIB_COMMERCIAL(
			"WS_CONTRIB_COMMERCIAL",
			"Webservice Contrib Commercial",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_WSCONTRIBCOMMERCIAL,
			BCnUserRoleGroup.WEBSERVICE,
			false,
			false,
			false,
			false,
			null,
			false,
			null),

	WS_CONTRIB_PROTOCOL_INFO(
			"WS_CONTRIB_PROTOCOL_INFO",
			"Webservice Contrib Protocol Info",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_WSCONTRIBPROTOCOLINFO,
			BCnUserRoleGroup.WEBSERVICE,
			false,
			false,
			false,
			false,
			null,
			false,
			null),

	WS_OMNI_PROTOCOL_CAR_MODEL_VERSION_LIST(
			"WS_OMNI_PCM_VERSION_LIST",
			"Webservice OMNI (Protocol car model version list)",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_WSOMNI,
			BCnUserRoleGroup.WEBSERVICE,
			false,
			false,
			false,
			false,
			null,
			false,
			null),

	AUTHORIZED_USER(
			"AUTHORIZED_USER",
			"Authorized user",
			BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_AUTHORIZED,
			null,
			false,
			false,
			false,
			true,
			null,
			false,
			null);

	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final BCnUserRoleGroup userRoleGroup;
	private final boolean availableUserRole;
	private final boolean isFinancialApprovalUserRole;
	private final boolean isPaymentTermUserRole;
	private final boolean isReadOnlyUserRole;
	private final BCnSalesAreaType salesAreaType;
	private final boolean kamDistrictSupported;
	private final BCnUserRole masterUserRole;

	BCnUserRole(
			String aItemCode,
			String aText,
			BCiResourceKey aLocalizationKey,
			BCnUserRoleGroup aUserRoleGroup,
			boolean aIsAvailableUserRole,
			boolean aIsFinancialApprovalUserRole,
			boolean aIsPaymentTermUserRole,
			boolean aIsReadOnlyUserRole,
			BCnSalesAreaType aSalesAreaType,
			boolean aKamDistrictSupported,
			BCnUserRole aMasterUserRole) {

		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		userRoleGroup = aUserRoleGroup;
		availableUserRole = aIsAvailableUserRole;
		isFinancialApprovalUserRole = aIsFinancialApprovalUserRole;
		isPaymentTermUserRole = aIsPaymentTermUserRole;
		isReadOnlyUserRole = aIsReadOnlyUserRole;
		salesAreaType = aSalesAreaType;
		kamDistrictSupported = aKamDistrictSupported;
		masterUserRole = aMasterUserRole;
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
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	/**
	 * @return user role group
	 */
	public BCnUserRoleGroup getUserRoleGroup() {
		return userRoleGroup;
	}

	/**
	 * @return is available user role
	 */
	public boolean isAvailableUserRole() {
		return availableUserRole;
	}

	/**
	 * @return the financialApprovalUserRole
	 */
	public boolean isFinancialApprovalUserRole() {
		return isFinancialApprovalUserRole;
	}

	/**
	 * @return the paymentTermUserRole
	 */
	public boolean isPaymentTermUserRole() {
		return isPaymentTermUserRole;
	}

	/**
	 * @return the readOnlyUserRole
	 */
	public boolean isReadOnlyUserRole() {
		return isReadOnlyUserRole;
	}

	/**
	 * @return sales area is supported
	 */
	public boolean isSalesAreaSupported() {
		return salesAreaType != null;
	}

	/**
	 * @return the sales area type
	 */
	public BCnSalesAreaType getSalesAreaType() {
		return salesAreaType;
	}

	/**
	 * @return kam district is supported
	 */
	public boolean isKamDistrictSupported() {
		return kamDistrictSupported;
	}

	/**
	 * @return the masterUserRole
	 */
	public BCnUserRole getMasterUserRole() {
		return masterUserRole;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnUserRole findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnUserRole.values(), aItemCode);
	}

}