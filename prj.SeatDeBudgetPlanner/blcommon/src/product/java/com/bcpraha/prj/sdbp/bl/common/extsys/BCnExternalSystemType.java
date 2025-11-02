package com.bcpraha.prj.sdbp.bl.common.extsys;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link com.bcpraha.prj.sdbp.bl.common.extsys.BCnExternalSystemType}
 * </p>
 * <p>
 * Description: External system type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Simon Kohout
 * @version $Rev: 365 $
 * @date 15.6.2020 10:29:06
 */
public enum BCnExternalSystemType implements BCiPersistentItem<String> {

	DWH("SEAT_DWH"),
	VKF("VKF");

	private final String itemCode;

	BCnExternalSystemType(String aItemCode) {
		itemCode = aItemCode;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public String getText() {
		return name();
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnExternalSystemType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnExternalSystemType.values(), aItemCode);
	}

}
