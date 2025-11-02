package com.bcpraha.prj.sdbp.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.lib.customer.seatde.sso.user.BCiSeatdeSsoUserRole;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnUserRole}
 * </p>
 * <p>
 * Description: User role type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 675 $
 * @date 16.2.2016 12:20:06
 */
@PlEnum(generateConstants = true)
public enum BCnUserRole implements BCiPersistentItem<String>, BCiLocalizedEnumItem, BCiSeatdeSsoUserRole {

	ADMINISTRATOR(
			"P2073R100",
			"Administrativer Vollzugriff",
			BCrgSDBPBundle.SYSTEM_ENUM_USERROLE_ADMINISTRATOR1,
			true),
	READ_ONLY(
			"P2073R110",
			"Alles Lesen",
			BCrgSDBPBundle.SYSTEM_ENUM_USERROLE_READ_ONLY,
			true),

	SALES_MANAGER_OLD(
			"P2073R230",
			"Vertriebsleitung",
			BCrgSDBPBundle.SYSTEM_ENUM_USERROLE_SALES_MANAGER1,
			false),
	PROMOTION_OLD(
			"P2073R200",
			"Verkaufsförderung",
			BCrgSDBPBundle.SYSTEM_ENUM_USERROLE_PROMOTION,
			false),
	WHOLESALE_OLD(
			"P2073R220",
			"Großkunden",
			BCrgSDBPBundle.SYSTEM_ENUM_USERROLE_WHOLESALE1,
			false),

	CONTROLLING_OLD(
			"P2073R300",
			"Controlling",
			BCrgSDBPBundle.SYSTEM_ENUM_USERROLE_CONROLLING,
			false),

	PROMOTION_MANAGER(
			"P2073R400",
			"VKF_LTG",
			BCrgSDBPBundle.SYSTEM_ENUM_USERROLE_PROMOTION_MANAGER,
			true),
	PROMOTION(
			"P2073R401",
			"VKF",
			BCrgSDBPBundle.SYSTEM_ENUM_USERROLE_PROMOTION1,
			true),
	PREMIUM_MANAGER(
			"P2073R410",
			"PRAEMIEN_LTG",
			BCrgSDBPBundle.SYSTEM_ENUM_USERROLE_PREMIUM_MANAGER,
			true),
	PREMIUM(
			"P2073R411",
			"PRAEMIEN",
			BCrgSDBPBundle.SYSTEM_ENUM_USERROLE_PREMIUM,
			true),
	FINANCE_MANAGER(
			"P2073R420",
			"FINANZ_LTG",
			BCrgSDBPBundle.SYSTEM_ENUM_USERROLE_FINANCE_MANAGER,
			true),
	FINANCE(
			"P2073R421",
			"FINANZ",
			BCrgSDBPBundle.SYSTEM_ENUM_USERROLE_FINANCE,
			true),
	SALES_MANAGER(
			"P2073R430",
			"VERTRIEB_LTG",
			BCrgSDBPBundle.SYSTEM_ENUM_USERROLE_SALES_MANAGER,
			true),
	RETAIL_SALES(
			"P2073R431",
			"VERTRIEB_HANDEL",
			BCrgSDBPBundle.SYSTEM_ENUM_USERROLE_RETAIL_SALES,
			true),
	WHOLESALE_MANAGER(
			"P2073R440",
			"GK_LTG",
			BCrgSDBPBundle.SYSTEM_ENUM_USERROLE_WHOLESALE_MANAGER,
			true),
	WHOLESALE(
			"P2073R441",
			"GK",
			BCrgSDBPBundle.SYSTEM_ENUM_USERROLE_WHOLESALE,
			true),
	DISPOSITION(
			"P2073R210",
			"Disposition",
			BCrgSDBPBundle.SYSTEM_ENUM_USERROLE_DISPOSITION,
			true),

	AUTHORIZED_USER(
			"AUTHORIZED_USER",
			"Authorized user",
			BCrgSDBPBundle.SYSTEM_ENUM_USERROLE_AUTHORIZED,
			false);

	private final String itemCode;
	private final String text;
	private final boolean isSupported;
	private final BCiResourceKey localizationKey;

	BCnUserRole(
			String aItemCode,
			String aText,
			BCiResourceKey aLocalizationKey,
			boolean aIsSupported) {
		itemCode = aItemCode;
		text = aText;
		isSupported = aIsSupported;
		localizationKey = aLocalizationKey;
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

	/**
	 * @return the supported
	 */
	public boolean isSupported() {
		return isSupported;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	@Override
	public String getUserRoleCode() {
		return itemCode;
	}

	@Override
	public boolean containsUserRole(BCiSeatdeSsoUserRole[] aUserRoles) {
		for (BCiSeatdeSsoUserRole userRole : aUserRoles) {
			if (this.getUserRoleCode().equals(userRole.getUserRoleCode())) {
				return true;
			}
		}
		return false;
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