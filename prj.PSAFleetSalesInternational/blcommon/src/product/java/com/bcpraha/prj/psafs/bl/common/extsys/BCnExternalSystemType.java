package com.bcpraha.prj.psafs.bl.common.extsys;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link .BCnExternalSystemType}
 * </p>
 * <p>
 * Description: External system operation type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 365 $
 * @date 26.3.2014 16:06:06
 */
public enum BCnExternalSystemType implements BCiPersistentItem<String> {

	ARCAD("ARCAD"),
	GEOS("GEOS"),
	CRONOS("CRONOS"),
	PROFLEETS("PF"),
	RECLID("RECLID"),
	IFDB("IFDB"),
	SDH("SDH"),
	BO_DISTRI("BD"),
	C1ST("C1ST"),
	CONTRIB("CONTRIB"),
	ISIS("ISIS"),
	ESSOR("ESSOR"),
	FINANCIAL_TEAM("FT"),
	FINANCIAL_APPROVAL_DATALAKE("FAD"),
	DIALOG("DIALOG"),
	PRODUCT_CATALOG("FPC"),
	MY_PEOPLE("MP"),
	GENERIC_CAR_POOL("GCP");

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
