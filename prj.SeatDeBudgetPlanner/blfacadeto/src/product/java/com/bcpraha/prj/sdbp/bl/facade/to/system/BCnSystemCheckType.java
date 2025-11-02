package com.bcpraha.prj.sdbp.bl.facade.to.system;

import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnSystemCheckType}
 * </p>
 * <p>
 * Description: The system check type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 17.07.2022 22:31
 */
public enum BCnSystemCheckType implements BCiLocalizedEnumItem {
	DB_CONNECTION_CHECK(
			"DB connection check",
			BCrgSDBPBundle.SYSTEM_ENUM_SYSTEMCHECKTYPE_DBCONNECTION,
			BCnSystemCheckGroupType.DB_ACCESS),
	DB_VERSION(
			"DB version",
			BCrgSDBPBundle.SYSTEM_ENUM_SYSTEMCHECKTYPE_DBVERSION,
			BCnSystemCheckGroupType.DB_ACCESS),
	DB_PERFORMANCE(
			"DB performance",
			BCrgSDBPBundle.SYSTEM_ENUM_SYSTEMCHECKTYPE_DBPERFORMANCE,
			BCnSystemCheckGroupType.DB_ACCESS),

	GROUP_DMS_ALIVE(
			"Alive test",
			BCrgSDBPBundle.SYSTEM_ENUM_SYSTEMCHECKTYPE_GROUPDMSALIVE,
			BCnSystemCheckGroupType.GROUP_DMS_SYSTEM),

	LOGS_FREE_SPACE(
			"Logs free space",
			BCrgSDBPBundle.SYSTEM_ENUM_SYSTEMCHECKTYPE_LOGSFREESPACE,
			BCnSystemCheckGroupType.LOGS_FREE_SPACE);

	private final String text;
	private final BCiResourceKey localizationKey;
	private final BCnSystemCheckGroupType systemCheckGroupType;

	BCnSystemCheckType(String aText, BCiResourceKey aLocalizationKey, BCnSystemCheckGroupType aSystemCheckGroupType) {
		text = aText;
		localizationKey = aLocalizationKey;
		systemCheckGroupType = aSystemCheckGroupType;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return name();
	}

	/**
	 * @return the system check group type
	 */
	public BCnSystemCheckGroupType getSystemCheckGroupType() {
		return systemCheckGroupType;
	}

}