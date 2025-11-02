package com.bcpraha.prj.hdsm.bl.common.system;

import com.bcpraha.common.common.enums.BCiEnumItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnProcessType}
 * </p>
 * <p>
 * Description: Process type for list of processes in process manager. This enum describes the certain process type
 * (e.g. Data Import, LW calculation, Stichtagmessung for LW, etc.).
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 09.04 14:33:04
 */
@PlEnum(generateConstants = true)
public enum BCnProcessType implements BCiEnumItem {

	/* @formatter:off */
	DATA_IMPORT("Data-Import"),
	LW_CALCULATION("LW Planer data evaluation"),
	VFW_CALCULATION("VFW Planer data evaluation"),
	STICHTAGMESSUNG_LW("Stichtagmessung for LW"),
	STICHTAGMESSUNG_VFW( "Stichtagmessung for VFW");
	/* @formatter:on */

	private final String text;

	BCnProcessType(final String aText) {
		this.text = aText;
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
