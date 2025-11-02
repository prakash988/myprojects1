package com.bcpraha.prj.sdbp.bl.facade.to.system;

import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnSystemCheckGroupType}
 * </p>
 * <p>
 * Description: The system check group type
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
public enum BCnSystemCheckGroupType implements BCiLocalizedEnumItem {
	DB_ACCESS("DB access", BCrgSDBPBundle.SYSTEM_ENUM_SYSTEMCHECKGROUPTYPE_DBACCESS),
	LOGS_FREE_SPACE("Logs free space", BCrgSDBPBundle.SYSTEM_ENUM_SYSTEMCHECKGROUPTYPE_LOGSFREESPACE),
	GROUP_DMS_SYSTEM(
			"Group Document Management System",
			BCrgSDBPBundle.SYSTEM_ENUM_SYSTEMCHECKGROUPTYPE_GROUPDMS);

	private final String text;
	private final BCiResourceKey localizationKey;

	BCnSystemCheckGroupType(String aText, BCiResourceKey aLocalizationKey) {
		text = aText;
		localizationKey = aLocalizationKey;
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
}