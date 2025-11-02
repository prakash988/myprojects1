package com.bcpraha.prj.psafs.dal.dao.common;

import java.util.Set;

/**
 * <p>
 * Title: {@link BCsCommonDaoConsts}
 * </p>
 * <p>
 * Description: Common DAL constants
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 12.3.2013 19:02:37
 */
public final class BCsCommonDaoConsts {

	public static final String ALL_ITEM_VALUE = "_all_";

	public static final String DEFAULT_DEALER_CUSTOMER_BUSINESS_TYPE_CODE = "Local Account";
	public static final String DEFAULT_DEALER_CUSTOMER_CATEGORY_CODE = "Regional HQ = Subsidiary";
	public static final String DEFAULT_DEALER_CUSTOMER_TRAFFIC_LIGHT_CODE = "Green";

	public static final String DEFAULT_KEY_ACCOUNT_MANAGER_CUSTOMER_BUSINESS_TYPE_CODE = "Key Account";
	public static final String DEFAULT_KEY_ACCOUNT_MANAGER_CUSTOMER_CATEGORY_CODE = "Regional HQ = Subsidiary";
	public static final String DEFAULT_KEY_ACCOUNT_MANAGER_CUSTOMER_TRAFFIC_LIGHT_CODE = "Green";

	public static final String DEFAULT_SUBSIDIARY_CUSTOMER_CATEGORY_CODE = "Affiliate = Subsidiary";

	public static final String DEFAULT_FINANCIAL_APPROVAL_CURRENCY_ISO3_CODE = "EUR";

	/* CAR MODEL ATTRIBUTES */

	public static final String PRIVATE_CAR_MODEL_PSA_UTILIZATION_CODE = "VP";
	public static final String BUSINESS_CAR_MODEL_PSA_UTILIZATION_CODE = "VU";

	public static final String PRIVATE_CAR_MODEL_FCA_UTILIZATION_CODE = "01";
	public static final String BUSINESS_CAR_MODEL_FCA_UTILIZATION_CODE = "02";

	public static final String METALLIC_COLOR_OPTION_CODE = "0MM0";

	public static final String FPC_CAR_BODY_ATTRIBUTE_CODE = "RB54";
	public static final String FPC_CAR_GEAR_BOX_ATTRIBUTE_CODE = "RB61";
	public static final String FPC_CAR_ENGINE_ATTRIBUTE_CODE = "AN01";
	public static final String FPC_CAR_FUEL_ATTRIBUTE_CODE = "RB52";

	public static final String FPC_OPTION_COLOR_CODE = "A";
	public static final String FPC_OPTION_PACKAGE_CODE = "P";

	public static final Set<String> ARCAD_DEALER_ACTOR_TYPE_SET = Set.of("CP", "SU", "FI", "FF", "CR", "AG", "RA");

	public static final Set<String> ARCAD_ACTIVE_DEALER_ACTOR_TYPE_SET = Set.of("CP", "SU", "FI", "FF", "CR");

	public static final String DYNAMIC_DATA_RESOURCE_BUNDLE_CODE = "DYNAMIC_DATA_RESOURCE_BUNDLE";

	public static final String APPLICATION_VERSION_LOCK_CODE = "APPLICATION_VERSION_LOCK";


	/**
	 * Constructs {@link BCsCommonDaoConsts}
	 */
	private BCsCommonDaoConsts() {
		super();
	}

}
