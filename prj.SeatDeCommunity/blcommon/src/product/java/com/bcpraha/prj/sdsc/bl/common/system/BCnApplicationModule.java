package com.bcpraha.prj.sdsc.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnApplicationModule}
 * </p>
 * <p>
 * Description: The application module type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 13.12.2010 16:35:06
 * @version $Rev: 2672 $
 */
@PlEnum(generateConstants = true)
public enum BCnApplicationModule implements BCiPersistentItem<String> {

	/* @formatter:off */
	COMMUNITY("C", "Community"),
	SALESMAN("S", "Salesman module"),
	DEALER("D", "Dealer module"),
	JOB("J", "Job module");
	/* @formatter:on */

	private final String itemCode;
	private final String text;

	BCnApplicationModule(String aItemCode, String aText) {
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
	public static BCnApplicationModule findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnApplicationModule.values(), aItemCode);
	}

}
