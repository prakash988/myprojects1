package com.bcpraha.prj.hdsm.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;

/**
 * <p>
 * Title: {@link BCnBenutzerRolle}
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
 * @version $Rev: 3479 $
 * @date 3.2.2013 16:06:06
 */
@PlEnum(generateConstants = true)
public enum BCnBenutzerRolle implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	SYS_ADM(
			"SYS_ADM",
			"System administrator",
			BCrgHDSMBundle.SYSTEM_ENUM_USERROLE_SYSTEMADMINISTRATOR,
			false,
			false,
			null),
	DEALER(
			"HDL",
			"Dealer",
			BCrgHDSMBundle.SYSTEM_ENUM_USERROLE_HAENDLER,
			true,
			false,
			null),
	REGION_DIRECTOR(
			"RGL",
			"Regional director",
			BCrgHDSMBundle.SYSTEM_ENUM_USERROLE_REGIONALDIRECTOR,
			false,
			false,
			null),
	DISTRICT_DIRECTOR(
			"DL",
			"District director",
			BCrgHDSMBundle.SYSTEM_ENUM_USERROLE_DISTRICTDIRECTOR,
			false,
			false,
			null),
	INTERNAL_DEPARTMENTS_READ_ONLY(
			"ID-LES",
			"ID read only",
			BCrgHDSMBundle.SYSTEM_ENUM_USERROLE_INTERNALDEPARTMENTREADONLY,
			false,
			false,
			null),
	INTERNAL_DEPARTMENTS_ADMIN(
			"ID-ADM",
			"ID administrator",
			BCrgHDSMBundle.SYSTEM_ENUM_USERROLE_INTERNALDEPARTMENTADMIN,
			false,
			false,
			null),
	INTERNAL_DEPARTMENTS_PRAEMIEN(
			"ID-PRAMIN",
			"Innendienst_Prämien",
			BCsResourceManagementUtils.createDummyResourceKey("$$Innendienst_Prämien##"),
			false,
			false,
			null);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final boolean haendlerBenutzerRolle;
	private final boolean customerBenutzerRolle;
	private final BCnBenutzerRolle masterBenutzerRolle;

	BCnBenutzerRolle(
			String aItemCode,
			String aText,
			BCiResourceKey aLocalizationKey,
			boolean aIsDealerUserRole,
			boolean aIsCustomerUserRole,
			BCnBenutzerRolle aMasterUserRole) {

		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		haendlerBenutzerRolle = aIsDealerUserRole;
		customerBenutzerRolle = aIsCustomerUserRole;
		masterBenutzerRolle = aMasterUserRole;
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
	 * @return the haendlerBenutzerRolle
	 */
	public boolean isHaendlerBenutzerRolle() {
		return haendlerBenutzerRolle;
	}

	/**
	 * @return the customerBenutzerRolle
	 */
	public boolean isCustomerBenutzerRolle() {
		return customerBenutzerRolle;
	}

	/**
	 * @return the masterBenutzerRolle
	 */
	public BCnBenutzerRolle getMasterBenutzerRolle() {
		return masterBenutzerRolle;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnBenutzerRolle findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnBenutzerRolle.values(), aItemCode);
	}

}
