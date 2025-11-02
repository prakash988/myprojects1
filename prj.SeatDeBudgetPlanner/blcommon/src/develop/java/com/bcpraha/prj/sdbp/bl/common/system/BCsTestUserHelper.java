package com.bcpraha.prj.sdbp.bl.common.system;

/**
 * <p>
 * Title: {@link BCsTestUserHelper}
 * </p>
 * <p>
 * Description: Test user helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 735 $
 * @date 6.2.2013 23:25:53
 */
public final class BCsTestUserHelper {

	public static final BCiUserTestParameter ADMINISTRATOR_BROWN = new BCcUserTestParameter(
			"10201",
			"BROWN",
			BCnUserRole.ADMINISTRATOR,
			BCnMandant.SEAT);

	public static final BCiUserTestParameter ADMINISTRATOR_BROWN_AUDI = new BCcUserTestParameter(
			"10201",
			"BROWN",
			BCnUserRole.ADMINISTRATOR,
			BCnMandant.AUDI);

	public static final BCiUserTestParameter PROMOTION_MANAGER_SCHWARTZ = new BCcUserTestParameter(
			"10208",
			"SCHWARTZ",
			BCnUserRole.PROMOTION_MANAGER,
			BCnMandant.SEAT);

	public static final BCiUserTestParameter PROMOTION_NOVAK = new BCcUserTestParameter(
			"10209",
			"NOVAK",
			BCnUserRole.PROMOTION,
			BCnMandant.SEAT);

	public static final BCiUserTestParameter PREMIUM_MANAGER_BRAUER = new BCcUserTestParameter(
			"10210",
			"BRAUER",
			BCnUserRole.PREMIUM_MANAGER,
			BCnMandant.SEAT);

	public static final BCiUserTestParameter PREMIUM_HEINS = new BCcUserTestParameter(
			"10211",
			"HEINS",
			BCnUserRole.PREMIUM,
			BCnMandant.SEAT);

	public static final BCiUserTestParameter FINANCE_MANAGER_BUCHTEL = new BCcUserTestParameter(
			"10212",
			"BUCHTEL",
			BCnUserRole.FINANCE_MANAGER,
			BCnMandant.SEAT);

	public static final BCiUserTestParameter FINANCE_HINRICHS = new BCcUserTestParameter(
			"10213",
			"HINRICHS",
			BCnUserRole.FINANCE,
			BCnMandant.SEAT);

	public static final BCiUserTestParameter SALES_MANAGER_PREIS = new BCcUserTestParameter(
			"10214",
			"PREIS",
			BCnUserRole.SALES_MANAGER,
			BCnMandant.SEAT);

	public static final BCiUserTestParameter RETAIL_SALES_SCHWEINSTEIGER = new BCcUserTestParameter(
			"10215",
			"SCHWEINSTEIGER",
			BCnUserRole.RETAIL_SALES,
			BCnMandant.SEAT);

	public static final BCiUserTestParameter WHOLESALE_MANAGER_DRACHE = new BCcUserTestParameter(
			"10217",
			"DRACHE",
			BCnUserRole.WHOLESALE_MANAGER,
			BCnMandant.SEAT);

	public static final BCiUserTestParameter WHOLESALE_LAUBE = new BCcUserTestParameter(
			"10218",
			"LAUBE",
			BCnUserRole.WHOLESALE,
			BCnMandant.SEAT);

	/**
	 * Constructs {@link BCsTestUserHelper}
	 */
	private BCsTestUserHelper() {
		super();
	}

}
