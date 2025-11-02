package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolRequestCarModelConflictSolutionType}
 * </p>
 * <p>
 * Description: The protocol request car model conflict solution type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 06.12.2020 23:05
 */
@PlEnum(generateConstants = true, generateFields = true)
public enum BCnProtocolRequestCarModelConflictSolutionType implements BCiLocalizedEnumItem {
	MERGE("Merge", BCrgPSAFSBundle.PROTOCOL_REQUEST_ENUM_CONFLICTSOLUTIONTYPE_MERGE),
	FIT_IN("Fit In", BCrgPSAFSBundle.PROTOCOL_REQUEST_ENUM_CONFLICTSOLUTIONTYPE_FITIN);

	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolRequestCarModelConflictSolutionType(String aText, BCiResourceKey aLocalizationKey) {
		text = aText;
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
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

}
