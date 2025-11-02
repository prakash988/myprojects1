package com.bcpraha.prj.sdsc.bl.common.competition;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>Title: {@link BCnTrophyConditionType}</p>
 * <p>Description: Condition types of trophy</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2672 $
 * @date 20.2.2013 17:31:06
 */
public enum BCnTrophyConditionType implements BCiPersistentItem<String> {

	CAR_LINE("CL", "Car line"),
	CAR_MODEL("CM", "Car model"),
	CAR_EQUIPMENT_LINE("EL", "Car equipment line"),
	CAR_FUEL_TYPE("CF", "Car fuel type"),
	CAR_PR_CODE("PR", "Car PR code"),
	CAR_ACTION_CODE("AC", "Car action code"),
	CUSTOMER_CATEGORY("CC", "Customer category"),
	CUSTOMER_NAME("CN", "Customer name"),
	IS_CAR_DIRECT_DELIVERY("DD", "Car direct delivery"),
	REGISTRATION_TYPE("RT", "Registration type");

	private final String itemCode;
	private final String text;

	BCnTrophyConditionType(String aItemCode, String aText) {
		itemCode = aItemCode;
		text = aText;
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
	public String getText() {
		return text;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return Registration type by code
	 */
	public static BCnTrophyConditionType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnTrophyConditionType.values(), aItemCode);
	}

}
