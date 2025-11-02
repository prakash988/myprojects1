package com.bcpraha.prj.sdsc.bl.common.system;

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

	public static final BCiUserTestParameter ADMINISTRATOR_BROWN_NC = new BCcUserTestParameter(
			"99001",
			"BROWN",
			BCnUserRole.ADMINISTRATOR,
			BCnDepartment.NEW_CARS,
			BCnMandant.SEAT,
			BCnApplicationModule.COMMUNITY);

	public static final BCiUserTestParameter ADMINISTRATOR_BROWN_AS = new BCcUserTestParameter(
			"99001",
			"BROWN",
			BCnUserRole.ADMINISTRATOR,
			BCnDepartment.AFTER_SALES,
			BCnMandant.SEAT,
			BCnApplicationModule.COMMUNITY);

	public static final BCiUserTestParameter SERVICE_PROVIDER_BLACK = new BCcUserTestParameter(
			"99003",
			"BROWN",
			BCnUserRole.SERVICE_PROVIDER,
			BCnDepartment.NEW_CARS,
			BCnMandant.SEAT,
			BCnApplicationModule.COMMUNITY);

	public static final BCiUserTestParameter DEALER_MANAGING_DIRECTOR_HERTZBERG = new BCcUserTestParameter(
			"1006",
			"JULIAN",
			BCnUserRole.DEALER_MANAGING_DIRECTOR,
			BCnDepartment.NEW_CARS,
			BCnMandant.SEAT,
			BCnApplicationModule.COMMUNITY);

	public static final BCiUserTestParameter PRIVATE_SALESMAN_DAMPF = new BCcUserTestParameter(
			"10601",
			"dampf",
			BCnUserRole.PRIVATE_SALESMAN,
			BCnDepartment.NEW_CARS,
			BCnMandant.SEAT,
			BCnApplicationModule.COMMUNITY);

	public static final BCiUserTestParameter PRIVATE_SALESMAN_RACHO = new BCcUserTestParameter(
			"10602",
			"racho",
			BCnUserRole.PRIVATE_SALESMAN,
			BCnDepartment.NEW_CARS,
			BCnMandant.SEAT,
			BCnApplicationModule.COMMUNITY);

	public static final BCiUserTestParameter PRIVATE_SALESMAN_MEYER = new BCcUserTestParameter(
			"10603",
			"meyer",
			BCnUserRole.PRIVATE_SALESMAN,
			BCnDepartment.NEW_CARS,
			BCnMandant.SEAT,
			BCnApplicationModule.COMMUNITY);

	public static final BCiUserTestParameter PRIVATE_SALESMAN_UWE = new BCcUserTestParameter(
			"10604",
			"uwe",
			BCnUserRole.PRIVATE_SALESMAN,
			BCnDepartment.NEW_CARS,
			BCnMandant.SEAT,
			BCnApplicationModule.COMMUNITY);

	public static final BCiUserTestParameter PRIVATE_SALESMAN_LEHMEN = new BCcUserTestParameter(
			"10605",
			"hubert",
			BCnUserRole.PRIVATE_SALESMAN,
			BCnDepartment.NEW_CARS,
			BCnMandant.SEAT,
			BCnApplicationModule.COMMUNITY);

	public static final BCiUserTestParameter UNREGISTERED_SALESMAN_TOMEK = new BCcUserTestParameter(
			"207",
			"tomek",
			BCnUserRole.PRIVATE_SALESMAN,
			BCnDepartment.NEW_CARS,
			BCnMandant.SEAT,
			BCnApplicationModule.COMMUNITY);

	public static final BCiUserTestParameter SERVICE_MANAGER_HASLER = new BCcUserTestParameter(
			"1000",
			"HASLER",
			BCnUserRole.SERVICE_MANAGER,
			BCnDepartment.AFTER_SALES,
			BCnMandant.SEAT,
			BCnApplicationModule.COMMUNITY);

	public static final BCiUserTestParameter SERVICE_ADVISOR_LUWAK = new BCcUserTestParameter(
			"1001",
			"LUWAK",
			BCnUserRole.SERVICE_ADVISOR,
			BCnDepartment.AFTER_SALES,
			BCnMandant.SEAT,
			BCnApplicationModule.COMMUNITY);

	public static final BCiUserTestParameter SPARE_PARTS_MANAGER_RIGL = new BCcUserTestParameter(
			"1002",
			"RIGL",
			BCnUserRole.SPARE_PARTS_MANAGER,
			BCnDepartment.AFTER_SALES,
			BCnMandant.SEAT,
			BCnApplicationModule.COMMUNITY);

	public static final BCiUserTestParameter AFTER_SALES_COMMUNITY_STAFF_JAMES = new BCcUserTestParameter(
			"1003",
			"JAMES",
			BCnUserRole.AFTER_SALES_COMMUNITY_STAFF,
			BCnDepartment.AFTER_SALES,
			BCnMandant.SEAT,
			BCnApplicationModule.COMMUNITY);

	public static final BCiUserTestParameter SPARE_PARTS_HASTIE = new BCcUserTestParameter(
			"1004",
			"HASTIE",
			BCnUserRole.SPARE_PARTS,
			BCnDepartment.AFTER_SALES,
			BCnMandant.SEAT,
			BCnApplicationModule.COMMUNITY);

	public static final BCiUserTestParameter AFTER_SALES_MODERATOR_ENGEL = new BCcUserTestParameter(
			"1005",
			"ENGEL",
			BCnUserRole.AFTER_SALES_MODERATOR,
			BCnDepartment.AFTER_SALES,
			BCnMandant.SEAT,
			BCnApplicationModule.COMMUNITY);

	/* SALESMAN MODULE */

	public static final BCiUserTestParameter ADMINISTRATOR_BROWN_SALESMAN = new BCcUserTestParameter(
			"99001",
			"BROWN",
			BCnUserRole.ADMINISTRATOR,
			BCnDepartment.NEW_CARS,
			BCnMandant.SEAT,
			BCnApplicationModule.SALESMAN);

	public static final BCiUserTestParameter SERVICE_PROVIDER_BLACK_SALESMAN = new BCcUserTestParameter(
			"99003",
			"BLACK",
			BCnUserRole.SERVICE_PROVIDER,
			BCnDepartment.NEW_CARS,
			BCnMandant.SEAT,
			BCnApplicationModule.SALESMAN);

	public static final BCiUserTestParameter ADMINISTRATOR_BROWN_JOB = new BCcUserTestParameter(
			"99001",
			"BROWN",
			BCnUserRole.ADMINISTRATOR,
			BCnDepartment.NEW_CARS,
			BCnMandant.SEAT,
			BCnApplicationModule.JOB);

	/**
	 * Constructs {@link BCsTestUserHelper}
	 */
	private BCsTestUserHelper() {
		super();
	}

}
