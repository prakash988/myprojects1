package com.bcpraha.prj.hdsm.bl.common.vbmonitor;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnVbMonitorPeriodType}
 * </p>
 * <p>
 * Description: VB monitor periode type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/15/2019 3:43 PM
 */
@PlEnum(generateConstants = true)
public enum BCnVbMonitorPeriodType implements BCiPersistentItem<String> {

	ZU_WENIG("W", ""),
	SICHERHEITSSTUFE("S", "Sicherheitsstufe"),
	NORMAL("N", "Normal"),
	ZU_VIEL("V", "Zu viel");

	private final String itemCode;
	private final String text;

	BCnVbMonitorPeriodType(String aItemCode, String aText) {
		itemCode = aItemCode;
		text = aText;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return text;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnVbMonitorPeriodType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnVbMonitorPeriodType.values(), aItemCode);
	}
}
