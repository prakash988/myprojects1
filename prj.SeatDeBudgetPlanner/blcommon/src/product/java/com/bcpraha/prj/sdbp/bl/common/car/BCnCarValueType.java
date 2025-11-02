package com.bcpraha.prj.sdbp.bl.common.car;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;

/**
 * <p>Title: {@link BCnCarValueType}</p>
 * <p>Description: The car value type</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 15. 10. 2014 20:05:10
 */
public enum BCnCarValueType implements BCiPersistentItem<String> {

	PLANNED_TRANSSHIP_POINT_ARRIVAL_DATE("TAD", "Planned transship point arrival date"),
	CALCULATED_TRANSSHIP_POINT_ARRIVAL_DATE("CTAD", "Calculated transship point arrival date"),
	CORRECTED_ACTUAL_TRANSSHIP_POINT_ARRIVAL_DATE("CATAD", "Corrected actual transship point arrival date"),
	PLANNED_TRANSSHIP_POINT_DEPARTURE_DATE("TDD", "Planned transship point departure date"),
	CALCULATED_TRANSSHIP_POINT_DEPARTURE_DATE("CTDD", "Calculated transship point departure date"),
	CORRECTED_ACTUAL_TRANSSHIP_POINT_DEPARTURE_DATE("CATDD", "Corrected actual transship point departure date"),
	PLANNED_STOCK_ARRIVAL_DATE("SAD", "Planned stock arrival date"),
	CALCULATED_STOCK_ARRIVAL_DATE("CSAD", "Calculated stock arrival date"),
	CORRECTED_ACTUAL_STOCK_ARRIVAL_DATE("CASAD", "Corrected actual stock arrival date"),
	PLANNED_CUSTOMER_DELIVERY_DATE("CDD", "Planned customer delivery date"),
	CALCULATED_CUSTOMER_DELIVERY_DATE("CCDD", "Calculated customer delivery date");

	private final String itemCode;
	private final String text;

	/**
	 * Constructs {@link BCnCarValueType}
	 *
	 * @param aItemCode Code of the enum item
	 * @param aText Name of the enum item
	 */
	BCnCarValueType(String aItemCode, String aText) {
		itemCode = aItemCode;
		text = aText;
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
	public String getItemCode() {
		return itemCode;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnCarValueType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCarValueType.values(), aItemCode);
	}

}
