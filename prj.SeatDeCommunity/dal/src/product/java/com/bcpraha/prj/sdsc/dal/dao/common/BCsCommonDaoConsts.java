package com.bcpraha.prj.sdsc.dal.dao.common;

import java.math.BigDecimal;

/**
 * <p>
 * Title: {@link BCsCommonDaoConsts}
 * </p>
 * <p>
 * Description: Common DAL constants
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1484 $
 * @date 12.2.2016 19:02:37
 */
public final class BCsCommonDaoConsts {

	public static final String FULL_TEXT_SEARCH_HTML_ANALYZER_NAME = "htmlAnalyzer";

	public static final Integer SLOT_MACHINE_START_BUTTON_X = 32;
	public static final Integer SLOT_MACHINE_START_BUTTON_Y = 512;

	public static final Integer SLOT_MACHINE_EXTRA_START_BUTTON_X = 180;
	public static final Integer SLOT_MACHINE_EXTRA_START_BUTTON_Y = 512;

	public static final Integer SLOT_MACHINE_STOP_BUTTON_X = 328;
	public static final Integer SLOT_MACHINE_STOP_BUTTON_Y = 512;

	public static final BigDecimal MAX_PRICE_WITHOUT_TAX = new BigDecimal(10000);

	public static final String DEMO_CAR_CUSTOMER_CATEGORY_CODE = "DEMOCAR";

	public static final String DEFAULT_SALESMAN_NUMBER = "00001";

	/**
	 * Constructs {@link BCsCommonDaoConsts}
	 */
	private BCsCommonDaoConsts() {
		super();
	}

}
