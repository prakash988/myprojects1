package com.bcpraha.prj.psafs.bl.facade.to.extsys;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnExternalSystemExportType}
 * </p>
 * <p>
 * Description: External system export type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.02.2021 11:19
 */
@PlEnum(generateConstants = true)
public enum BCnExternalSystemExportType implements BCiLocalizedEnumItem {
	RECLID("Reclid", BCrgPSAFSBundle.EXTSYS_ENUM_EXTERNALSYSTEMEXPORTTYPE_RECLID, BCnExternalSystemType.RECLID),
	IFDB("Ifdb", BCrgPSAFSBundle.EXTSYS_ENUM_EXTERNALSYSTEMEXPORTTYPE_RECLID1, BCnExternalSystemType.IFDB);

	private final String text;
	private final BCiResourceKey resourceKey;
	private final BCnExternalSystemType externalSystemType;

	BCnExternalSystemExportType(
			String aText,
			BCiResourceKey aResourceKey,
			BCnExternalSystemType aExternalSystemType) {
		text = aText;
		resourceKey = aResourceKey;
		externalSystemType = aExternalSystemType;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return resourceKey;
	}

	/**
	 * @return external system type
	 */
	public BCnExternalSystemType getExternalSystemType() {
		return externalSystemType;
	}
}
