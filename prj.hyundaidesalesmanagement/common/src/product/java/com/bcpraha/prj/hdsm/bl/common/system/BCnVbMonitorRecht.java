package com.bcpraha.prj.hdsm.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnVbMonitorRecht}
 * </p>
 * <p>
 * Description: VB-Monitor Recht ENUM
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/19/2019 4:19 PM
 */
public enum BCnVbMonitorRecht implements BCiPersistentItem<String> {

	ACCESS("ACCESS"),
	BROWSE("BROWSE");

	private static final String RECHT_MODULE_TYPE = "BCnVbMonitorRecht";

	private final String itemCode;

	BCnVbMonitorRecht(String aItemCode) {
		itemCode = aItemCode;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public String getText() {
		return itemCode;
	}

	@Override
	public String getName() {
		return itemCode;
	}

	/**
	 * Find VbMonitor recht by code
	 *
	 * @param aItemCode item code
	 * @return BCnVbMonitorRecht
	 */
	public static BCnVbMonitorRecht findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnVbMonitorRecht.values(), aItemCode);
	}

	/**
	 * @return the rechtType
	 */
	public static String getRechtModuleType() {
		return RECHT_MODULE_TYPE;
	}
}
