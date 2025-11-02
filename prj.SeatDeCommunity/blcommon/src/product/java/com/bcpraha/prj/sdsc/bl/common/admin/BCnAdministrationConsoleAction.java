package com.bcpraha.prj.sdsc.bl.common.admin;

import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;

/**
 * <p>
 * Title: {@link BCnAdministrationConsoleAction}
 * </p>
 * <p>
 * Description: Administration console action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.05.2017 13:48
 */
public enum BCnAdministrationConsoleAction implements BCiLocalizedEnumItem {
	/* @formatter:off */
	UPDATE_DB_INDEXES("update indexes", BCrgSDSCBundle.ADMIN_ENUM_ADMINISTRATIONCONSOLEACTION_UPDATEINDEXES),
	CLEAR_CACHES("CLEAR_CACHES", BCrgSDSCBundle.ADMIN_ENUM_ADMINISTRATIONCONSOLEACTION_CLEARCACHES),
	UPDATE_SALESMAN(
			"UPDATE_SALESMAN",
			BCrgSDSCBundle.ADMIN_ENUM_ADMINISTRATIONCONSOLEACTION_UPDATESALESMAN1),
	UPDATE_SALE_REGISTRATION(
			"UPDATE_SALE_REGISTRATION",
			BCrgSDSCBundle.ADMIN_ENUM_ADMINISTRATIONCONSOLEACTION_UPDATESALESMAN),
	UPDATE_INCOMPLETE_SALE_REGISTRATION(
			"UPDATE_INCOMPLETE_SALE_REGISTRATION",
			BCrgSDSCBundle.ADMIN_ENUM_ADMINISTRATIONCONSOLEACTION_UPDATESALESMAN2),
	UPDATE_DEALERS(
			"UPDATE_DEALERS",
			BCrgSDSCBundle.ADMIN_ENUM_ADMINISTRATIONCONSOLEACTION_UPDATEDEALERS),
	UPDATE_PRIZES_TAXATION(
			"UPDATE_PRIZES_TAXATION",
			BCrgSDSCBundle.ADMIN_ENUM_ADMINISTRATIONCONSOLEACTION_UPDATE);

	/* @formatter:on */

	private final String text;
	private final BCiResourceKey localizationKey;

	BCnAdministrationConsoleAction(String aText, BCiResourceKey aResourceKey) {
		text = aText;
		localizationKey = aResourceKey;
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
