package com.bcpraha.prj.psafs.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnDataOriginType}
 * </p>
 * <p>
 * Description: Data Origin Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 14.06.2021 9:23
 */
@PlEnum(generateConstants = true)
public enum BCnDataOriginType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	APPLICATION(
			"A",
			"Application",
			BCrgPSAFSBundle.SYSTEM_ENUM_DATAORIGINTYPE_APPLICATION,
			false),
	MIGRATION_ACTIVE_DATA(
			"M",
			"Migration active data",
			BCrgPSAFSBundle.SYSTEM_ENUM_DATAORIGINTYPE_MIGRATIONACTIVEDATA,
			true),
	MIGRATION_HISTORICAL_DATA(
			"H",
			"Migration historical data",
			BCrgPSAFSBundle.SYSTEM_ENUM_DATAORIGINTYPE_MIGRATIONHISTORICALDATA,
			true);

	private final String text;
	private final String itemCode;
	private final BCiResourceKey localizationKey;
	private final boolean isMigration;

	BCnDataOriginType(
			final String aItemCode,
			final String aText,
			BCiResourceKey aLocalizationKey,
			final boolean aIsMigration) {
		localizationKey = aLocalizationKey;

		isMigration = aIsMigration;
		text = aText;
		itemCode = aItemCode;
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
	public String getName() {
		return name();
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	/**
	 * @return is migration
	 */
	public boolean isMigration() {
		return isMigration;
	}

	/**
	 * @param aItemCode type identifier
	 * @return type corresponding to given identifier
	 */
	public static BCnDataOriginType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnDataOriginType.values(), aItemCode);
	}
}
