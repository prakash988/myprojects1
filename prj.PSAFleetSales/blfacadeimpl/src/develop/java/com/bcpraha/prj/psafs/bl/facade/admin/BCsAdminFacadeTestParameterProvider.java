package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdUserRoleITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdUserSalesAreaITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserRoleITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserSalesAreaITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdUserRoleITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdUserSalesAreaITO;

/**
 * <p>
 * Title: {@link BCsAdminFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Admin facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Simon Kohout
 * @version $Rev$
 * @date 6. 12. 2013 11:08:34
 */
public final class BCsAdminFacadeTestParameterProvider {

	/**
	 * @return Test parameters
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		/* test data */
		String userPasswordForModification = "&%2fkle45e1..";
		BCiAdminUserExpectedExceptions userNoExpectedExceptions = new BCcAdminUserExpectedExceptions(null);
		BCiAdminUserExpectedExceptions userAccessDeniedExpectedExceptions = new BCcAdminUserExpectedExceptions(AccessDeniedException.class);
		BCiAdminUserExpectedExceptions userReportGenerationAllowedExpectedExceptions = new BCcAdminUserExpectedExceptions(
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				null);

		BCiExpectedExceptions interestNoExpectedExceptions = new BCcAdminUserExpectedExceptions(null);
		BCiExpectedExceptions interestAccessDeniedExpectedExceptions = new BCcAdminUserExpectedExceptions(AccessDeniedException.class);

		BCiAdminCustomerContractConditionExpectedExceptions contractNoExpectedExceptions = new BCcAdminCustomerContractConditionExpectedExceptions(
				null);
		BCiAdminCustomerContractConditionExpectedExceptions contractAccessDeniedExpectedExceptions = new BCcAdminCustomerContractConditionExpectedExceptions(
				AccessDeniedException.class);

		BCcDataId salesAreaId = BCsFacadeTestUtils.createSalesAreaId(5L);

		/* Citroen data for modification */

		List<BCiUserRoleITO> userRoleListForModification = new ArrayList<>();
		BCigdUserRoleITO userRole = new BCcgdUserRoleITO();
		userRole.setUserRole(BCnUserRole.KEY_ACCOUNT_MANAGER);
		userRole.setMandant(BCnMandant.CITROEN);
		userRoleListForModification.add(userRole);

		List<BCiUserSalesAreaITO> salesAreaListForModification = new ArrayList<>();
		BCigdUserSalesAreaITO assignedSalesArea = new BCcgdUserSalesAreaITO();
		assignedSalesArea.setSalesAreaId(salesAreaId);
		assignedSalesArea.setMandant(BCnMandant.CITROEN);
		salesAreaListForModification.add(assignedSalesArea);

		/* Peugeot data for modification */
		List<BCiUserRoleITO> peugeotUserRoleListForModification = new ArrayList<>();

		BCigdUserRoleITO peugeotUserRole = new BCcgdUserRoleITO();
		peugeotUserRole.setUserRole(BCnUserRole.KEY_ACCOUNT_MANAGER);
		peugeotUserRole.setMandant(BCnMandant.PEUGEOT);
		peugeotUserRoleListForModification.add(peugeotUserRole);

		List<BCiUserRoleITO> peugeotB2BUserRoleListForModification = new ArrayList<>();
		peugeotUserRole = new BCcgdUserRoleITO();
		peugeotUserRole.setUserRole(BCnUserRole.B2B_SMALL_FLEET);
		peugeotUserRole.setMandant(BCnMandant.PEUGEOT);
		peugeotUserRoleListForModification.add(peugeotUserRole);

		List<BCiUserSalesAreaITO> peugeotSalesAreaListForModification = new ArrayList<>();
		BCigdUserSalesAreaITO peugeotAssignedSalesArea = new BCcgdUserSalesAreaITO();
		peugeotAssignedSalesArea.setSalesAreaId(salesAreaId);
		peugeotAssignedSalesArea.setMandant(BCnMandant.PEUGEOT);
		peugeotSalesAreaListForModification.add(peugeotAssignedSalesArea);

		/* Mandants */
		List<BCnMandant> mandants = new ArrayList<>();
		BCnMandant peugeot = BCnMandant.PEUGEOT;
		BCnMandant citroen = BCnMandant.CITROEN;

		mandants.add(peugeot);
		mandants.add(citroen);

		/* Flags external users for mandant */

		Map<BCnMandant, Boolean> externalForPeugeotOnly = new HashMap<>();
		externalForPeugeotOnly.put(BCnMandant.PEUGEOT, true);
		externalForPeugeotOnly.put(BCnMandant.CITROEN, false);

		Map<BCnMandant, Boolean> externalForCitroenOnly = new HashMap<>();
		externalForCitroenOnly.put(BCnMandant.PEUGEOT, false);
		externalForCitroenOnly.put(BCnMandant.CITROEN, true);

		Map<BCnMandant, Boolean> internalForAll = new HashMap<>();
		internalForAll.put(BCnMandant.PEUGEOT, false);
		internalForAll.put(BCnMandant.CITROEN, false);

		/* External user roles */

		Map<BCnMandant, List<BCnUserRole>> externalUserRoles = new HashMap<>();

		List<BCnUserRole> externalUserRolesForPeugeot = new ArrayList<>();
		externalUserRolesForPeugeot.add(BCnUserRole.SALES_MANAGER);
		externalUserRolesForPeugeot.add(BCnUserRole.SALESMAN);
		externalUserRolesForPeugeot.add(BCnUserRole.MANAGING_CLERK);

		externalUserRoles.put(BCnMandant.PEUGEOT, externalUserRolesForPeugeot);

		List<BCnUserRole> externalUserRolesForCitroen = new ArrayList<>();
		externalUserRolesForCitroen.add(BCnUserRole.MANAGING_CLERK);

		externalUserRoles.put(BCnMandant.CITROEN, externalUserRolesForCitroen);

		// externalUserRoles.add(BCnUserRole.DEALER);

		/* Internal user roles */

		List<BCnUserRole> internalUserRoles = new ArrayList<>();
		internalUserRoles.add(BCnUserRole.MANAGEMENT);
		internalUserRoles.add(BCnUserRole.BACK_OFFICE);
		internalUserRoles.add(BCnUserRole.HEAD_OF_KEY_ACCOUNT_MANAGER);
		internalUserRoles.add(BCnUserRole.KEY_ACCOUNT_MANAGER);
		internalUserRoles.add(BCnUserRole.HEAD_OF_B2B_SMALL_FLEET);
		internalUserRoles.add(BCnUserRole.B2B_SMALL_FLEET);
		internalUserRoles.add(BCnUserRole.READ_ONLY);
		internalUserRoles.add(BCnUserRole.HEAD_OF_MANDANT_DEALERS);
		internalUserRoles.add(BCnUserRole.CALL_CENTER);

		List<BCnUserRole> supervisorInternalUserRoles = new ArrayList<>(internalUserRoles);
		supervisorInternalUserRoles.add(BCnUserRole.SUPERVISOR);

		/* Import condition file name */
		String peugeotContractConditionFileName = "contract_conditions_PEUGEOT.xlsx";
		String peugeotContractConditionFileName2 = "contract_conditions_PEUGEOT_2.xlsx";
		String peugeotContractConditionFileName3 = "car_model_set_contract_conditions_PEUGEOT.xlsx";
		String peugeotContractConditionFileName4 = "car_model_set_contract_conditions_PEUGEOT_2.xlsx";

		String citroenContractConditionFileName = "contract_conditions_CITROEN.xlsx";

		// SUPERVISOR

		// [0]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(1L),
						BCsFacadeTestUtils.createUserId(2L),
						20,
						userPasswordForModification,
						peugeotUserRoleListForModification,
						peugeotSalesAreaListForModification,
						internalForAll,
						externalUserRoles,
						supervisorInternalUserRoles,
						mandants,
						userNoExpectedExceptions),
				new BCcAdminExternalSystemLogTestParameter(0, userNoExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(11L),
						BCsFacadeTestUtils.createCustomerInterestId(21L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(1L),
						BCnCustomerInterestType.CUSTOMER,
						1,
						interestNoExpectedExceptions),
				new BCcAdminCustomerContractConditionTestParameter(
						BCsFacadeTestUtils.createCustomerContractConditionId(137L),
						175,
						1,
						true,
						peugeotContractConditionFileName,
						contractNoExpectedExceptions)));

		// [1]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(17L),
						BCsFacadeTestUtils.createUserId(6L),
						20,
						userPasswordForModification,
						peugeotUserRoleListForModification,
						peugeotSalesAreaListForModification,
						externalForPeugeotOnly,
						externalUserRoles,
						supervisorInternalUserRoles,
						mandants,
						userNoExpectedExceptions),
				new BCcAdminExternalSystemLogTestParameter(0, userNoExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(512L),
						BCsFacadeTestUtils.createCustomerInterestId(516L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(3L),
						BCnCustomerInterestType.CUSTOMER_PERSON,
						3,
						interestNoExpectedExceptions),
				new BCcAdminCustomerContractConditionTestParameter(
						BCsFacadeTestUtils.createCustomerContractConditionId(137L),
						175,
						1,
						true,
						peugeotContractConditionFileName2,
						contractNoExpectedExceptions)));

		// [2]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(11L),
						BCsFacadeTestUtils.createUserId(6L),
						20,
						userPasswordForModification,
						peugeotB2BUserRoleListForModification,
						peugeotSalesAreaListForModification,
						internalForAll,
						externalUserRoles,
						supervisorInternalUserRoles,
						mandants,
						userNoExpectedExceptions),
				new BCcAdminExternalSystemLogTestParameter(0, userNoExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(512L),
						BCsFacadeTestUtils.createCustomerInterestId(516L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(3L),
						BCnCustomerInterestType.CUSTOMER_PERSON,
						3,
						interestNoExpectedExceptions),
				new BCcAdminCustomerContractConditionTestParameter(
						BCsFacadeTestUtils.createCustomerContractConditionId(137L),
						175,
						1,
						true,
						peugeotContractConditionFileName3,
						contractNoExpectedExceptions)));

		// [3]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(11L),
						BCsFacadeTestUtils.createUserId(6L),
						20,
						userPasswordForModification,
						peugeotB2BUserRoleListForModification,
						peugeotSalesAreaListForModification,
						internalForAll,
						externalUserRoles,
						supervisorInternalUserRoles,
						mandants,
						userNoExpectedExceptions),
				new BCcAdminExternalSystemLogTestParameter(0, userNoExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(512L),
						BCsFacadeTestUtils.createCustomerInterestId(516L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(3L),
						BCnCustomerInterestType.CUSTOMER_PERSON,
						3,
						interestNoExpectedExceptions),
				new BCcAdminCustomerContractConditionTestParameter(
						BCsFacadeTestUtils.createCustomerContractConditionId(137L),
						175,
						1,
						true,
						peugeotContractConditionFileName4,
						contractNoExpectedExceptions)));

		// [4]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_CITROEN,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(12L),
						BCsFacadeTestUtils.createUserId(7L),
						20,
						userPasswordForModification,
						userRoleListForModification,
						salesAreaListForModification,
						externalForCitroenOnly,
						externalUserRoles,
						supervisorInternalUserRoles,
						mandants,
						userNoExpectedExceptions),
				new BCcAdminExternalSystemLogTestParameter(
						0,
						userNoExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(1012L),
						BCsFacadeTestUtils.createCustomerInterestId(1022L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(102L),
						BCnCustomerInterestType.CUSTOMER_PERSON,
						3,
						interestNoExpectedExceptions),
				new BCcAdminCustomerContractConditionTestParameter(
						BCsFacadeTestUtils.createCustomerContractConditionId(137L),
						44,
						0,
						false,
						citroenContractConditionFileName,
						contractNoExpectedExceptions)));

		// KAM

		// [5]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.KING_PEUGEOT,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(11L),
						BCsFacadeTestUtils.createUserId(6L),
						20,
						userPasswordForModification,
						peugeotB2BUserRoleListForModification,
						salesAreaListForModification,
						internalForAll,
						externalUserRoles,
						internalUserRoles,
						mandants,
						userAccessDeniedExpectedExceptions),
				new BCcAdminExternalSystemLogTestParameter(0, userAccessDeniedExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(512L),
						BCsFacadeTestUtils.createCustomerInterestId(516L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(3L),
						BCnCustomerInterestType.CUSTOMER_PERSON,
						3,
						interestAccessDeniedExpectedExceptions),
				new BCcAdminCustomerContractConditionTestParameter(
						BCsFacadeTestUtils.createCustomerContractConditionId(137L),
						0,
						0,
						true,
						citroenContractConditionFileName,
						contractAccessDeniedExpectedExceptions)));

		// [6]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.KING_CITROEN,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(12L),
						BCsFacadeTestUtils.createUserId(7L),
						20,
						userPasswordForModification,
						userRoleListForModification,
						salesAreaListForModification,
						externalForCitroenOnly,
						externalUserRoles,
						supervisorInternalUserRoles,
						mandants,
						userAccessDeniedExpectedExceptions),
				new BCcAdminExternalSystemLogTestParameter(0, userAccessDeniedExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(1012L),
						BCsFacadeTestUtils.createCustomerInterestId(1022L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(102L),
						BCnCustomerInterestType.CUSTOMER_PERSON,
						3,
						interestAccessDeniedExpectedExceptions),
				new BCcAdminCustomerContractConditionTestParameter(
						BCsFacadeTestUtils.createCustomerContractConditionId(137L),
						0,
						0,
						true,
						citroenContractConditionFileName,
						contractAccessDeniedExpectedExceptions)));
		// MANAGEMENT

		// [7]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.TEKEDERELI_PEUGEOT,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(11L),
						BCsFacadeTestUtils.createUserId(6L),
						20,
						userPasswordForModification,
						peugeotB2BUserRoleListForModification,
						salesAreaListForModification,
						internalForAll,
						externalUserRoles,
						internalUserRoles,
						mandants,
						userReportGenerationAllowedExpectedExceptions), new BCcAdminExternalSystemLogTestParameter(
				0,
				userAccessDeniedExpectedExceptions), new BCcAdminCustomerInterestTestParameter(
				12,
				BCsFacadeTestUtils.createCustomerInterestId(512L),
				BCsFacadeTestUtils.createCustomerInterestId(516L),
				BCsFacadeTestUtils.createCustomerInterestGroupId(3L),
				BCnCustomerInterestType.CUSTOMER_PERSON,
				3,
				interestNoExpectedExceptions),
				new BCcAdminCustomerContractConditionTestParameter(
						BCsFacadeTestUtils.createCustomerContractConditionId(137L),
						0,
						0,
						true,
						peugeotContractConditionFileName,
						contractAccessDeniedExpectedExceptions)));

		// [8]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.TEKEDERELI_CITROEN,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(12L),
						BCsFacadeTestUtils.createUserId(7L),
						20,
						userPasswordForModification,
						userRoleListForModification,
						salesAreaListForModification,
						externalForCitroenOnly,
						externalUserRoles,
						supervisorInternalUserRoles,
						mandants,
						userReportGenerationAllowedExpectedExceptions), new BCcAdminExternalSystemLogTestParameter(
				0,
				userAccessDeniedExpectedExceptions), new BCcAdminCustomerInterestTestParameter(
				12,
				BCsFacadeTestUtils.createCustomerInterestId(1012L),
				BCsFacadeTestUtils.createCustomerInterestId(1022L),
				BCsFacadeTestUtils.createCustomerInterestGroupId(102L),
				BCnCustomerInterestType.CUSTOMER_PERSON,
				3,
				interestNoExpectedExceptions),
				new BCcAdminCustomerContractConditionTestParameter(
						BCsFacadeTestUtils.createCustomerContractConditionId(137L),
						0,
						0,
						true,
						citroenContractConditionFileName,
						contractAccessDeniedExpectedExceptions)));

		// BACK_OFFICE

		// [9]
		parameterBag.add(new BCcAdminFacadeTestParameter(BCsTestUserHelper.ASSMANN_PEUGEOT, new BCcAdminUserTestParameter(
				BCsFacadeTestUtils.createUserId(11L),
				BCsFacadeTestUtils.createUserId(6L),
				20,
				userPasswordForModification,
				peugeotB2BUserRoleListForModification,
				salesAreaListForModification,
				internalForAll,
				externalUserRoles,
				internalUserRoles,
				mandants,
				new BCcAdminUserExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)), new BCcAdminExternalSystemLogTestParameter(0, userNoExpectedExceptions), new BCcAdminCustomerInterestTestParameter(
				12,
				BCsFacadeTestUtils.createCustomerInterestId(512L),
				BCsFacadeTestUtils.createCustomerInterestId(516L),
				BCsFacadeTestUtils.createCustomerInterestGroupId(3L),
				BCnCustomerInterestType.CUSTOMER_PERSON,
				3,
				interestNoExpectedExceptions),
				new BCcAdminCustomerContractConditionTestParameter(
						BCsFacadeTestUtils.createCustomerContractConditionId(137L),
						0,
						0,
						true,
						citroenContractConditionFileName,
						contractAccessDeniedExpectedExceptions)));

		// [10]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.ASSMANN_CITROEN,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(12L),
						BCsFacadeTestUtils.createUserId(7L),
						20,
						userPasswordForModification,
						userRoleListForModification,
						salesAreaListForModification,
						externalForCitroenOnly,
						externalUserRoles,
						supervisorInternalUserRoles,
						mandants,
						new BCcAdminUserExpectedExceptions(null, null, null, null, null, null, AccessDeniedException.class, null)),
				new BCcAdminExternalSystemLogTestParameter(
						0,
						userNoExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(1012L),
						BCsFacadeTestUtils.createCustomerInterestId(1022L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(102L),
						BCnCustomerInterestType.CUSTOMER_PERSON,
						3,
						interestNoExpectedExceptions),
				new BCcAdminCustomerContractConditionTestParameter(
						BCsFacadeTestUtils.createCustomerContractConditionId(137L),
						0,
						0,
						true,
						citroenContractConditionFileName,
						contractAccessDeniedExpectedExceptions)));

		// HEAD OF KAM

		// [11]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.MANNS_PEUGEOT,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(2L),
						BCsFacadeTestUtils.createUserId(4L),
						0,
						userPasswordForModification,
						userRoleListForModification,
						salesAreaListForModification,
						internalForAll,
						externalUserRoles,
						internalUserRoles,
						mandants,
						userAccessDeniedExpectedExceptions),
				new BCcAdminExternalSystemLogTestParameter(0, userAccessDeniedExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(512L),
						BCsFacadeTestUtils.createCustomerInterestId(516L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(3L),
						BCnCustomerInterestType.CUSTOMER_PERSON,
						3,
						interestAccessDeniedExpectedExceptions),
				new BCcAdminCustomerContractConditionTestParameter(
						BCsFacadeTestUtils.createCustomerContractConditionId(137L),
						0,
						0,
						true,
						peugeotContractConditionFileName2,
						contractAccessDeniedExpectedExceptions)));

		// [12]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.MANNS_CITROEN,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(2L),
						BCsFacadeTestUtils.createUserId(4L),
						0,
						userPasswordForModification,
						peugeotB2BUserRoleListForModification,
						salesAreaListForModification,
						internalForAll,
						externalUserRoles,
						internalUserRoles,
						mandants,
						userAccessDeniedExpectedExceptions),
				new BCcAdminExternalSystemLogTestParameter(0, userAccessDeniedExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(1031L),
						BCsFacadeTestUtils.createCustomerInterestId(1513L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(2L),
						BCnCustomerInterestType.CUSTOMER,
						1,
						interestAccessDeniedExpectedExceptions),
				new BCcAdminCustomerContractConditionTestParameter(
						BCsFacadeTestUtils.createCustomerContractConditionId(137L),
						0,
						0,
						true,
						citroenContractConditionFileName,
						contractAccessDeniedExpectedExceptions)));

		// HEAD_OF_B2B_SMALL_FLEET

		// [13]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.RIEBER_PEUGEOT,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(2L),
						BCsFacadeTestUtils.createUserId(4L),
						0,
						userPasswordForModification,
						userRoleListForModification,
						salesAreaListForModification,
						internalForAll,
						externalUserRoles,
						internalUserRoles,
						mandants,
						userAccessDeniedExpectedExceptions),
				new BCcAdminExternalSystemLogTestParameter(0, userAccessDeniedExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(11L),
						BCsFacadeTestUtils.createCustomerInterestId(21L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(1L),
						BCnCustomerInterestType.CUSTOMER,
						1,
						interestAccessDeniedExpectedExceptions),
				new BCcAdminCustomerContractConditionTestParameter(
						BCsFacadeTestUtils.createCustomerContractConditionId(137L),
						0,
						0,
						true,
						peugeotContractConditionFileName,
						contractAccessDeniedExpectedExceptions)));

		// [14]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.RIEBER_CITROEN,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(2L),
						BCsFacadeTestUtils.createUserId(4L),
						0,
						userPasswordForModification,
						userRoleListForModification,
						salesAreaListForModification,
						internalForAll,
						externalUserRoles,
						internalUserRoles,
						mandants,
						userAccessDeniedExpectedExceptions),
				new BCcAdminExternalSystemLogTestParameter(0, userAccessDeniedExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(1031L),
						BCsFacadeTestUtils.createCustomerInterestId(1513L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(2L),
						BCnCustomerInterestType.CUSTOMER,
						1,
						interestAccessDeniedExpectedExceptions),
				new BCcAdminCustomerContractConditionTestParameter(
						BCsFacadeTestUtils.createCustomerContractConditionId(137L),
						0,
						0,
						true,
						citroenContractConditionFileName,
						contractAccessDeniedExpectedExceptions)));

		// B2B

		// [15]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.ZIMMER_PEUGEOT,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(2L),
						BCsFacadeTestUtils.createUserId(4L),
						0,
						userPasswordForModification,
						userRoleListForModification,
						salesAreaListForModification,
						internalForAll,
						externalUserRoles,
						internalUserRoles,
						mandants,
						userAccessDeniedExpectedExceptions),
				new BCcAdminExternalSystemLogTestParameter(0, userAccessDeniedExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(11L),
						BCsFacadeTestUtils.createCustomerInterestId(21L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(1L),
						BCnCustomerInterestType.CUSTOMER,
						1,
						interestAccessDeniedExpectedExceptions),
				new BCcAdminCustomerContractConditionTestParameter(
						BCsFacadeTestUtils.createCustomerContractConditionId(137L),
						0,
						0,
						true,
						peugeotContractConditionFileName,
						contractAccessDeniedExpectedExceptions)));

		// [16]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.ZIMMER_CITROEN,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(2L),
						BCsFacadeTestUtils.createUserId(4L),
						0,
						userPasswordForModification,
						userRoleListForModification,
						salesAreaListForModification,
						internalForAll,
						externalUserRoles,
						internalUserRoles,
						mandants,
						userAccessDeniedExpectedExceptions),
				new BCcAdminExternalSystemLogTestParameter(0, userAccessDeniedExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(1031L),
						BCsFacadeTestUtils.createCustomerInterestId(1513L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(2L),
						BCnCustomerInterestType.CUSTOMER,
						1,
						interestAccessDeniedExpectedExceptions),
				new BCcAdminCustomerContractConditionTestParameter(
						BCsFacadeTestUtils.createCustomerContractConditionId(137L),
						0,
						0,
						true,
						citroenContractConditionFileName,
						contractAccessDeniedExpectedExceptions)));

		// DEALER

		// [17]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.WOLF_PEUGEOT,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(2L),
						BCsFacadeTestUtils.createUserId(4L),
						0,
						userPasswordForModification,
						userRoleListForModification,
						salesAreaListForModification,
						internalForAll,
						externalUserRoles,
						internalUserRoles,
						mandants,
						userAccessDeniedExpectedExceptions),
				new BCcAdminExternalSystemLogTestParameter(0, userAccessDeniedExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(11L),
						BCsFacadeTestUtils.createCustomerInterestId(21L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(1L),
						BCnCustomerInterestType.CUSTOMER,
						1,
						interestAccessDeniedExpectedExceptions),
				new BCcAdminCustomerContractConditionTestParameter(
						BCsFacadeTestUtils.createCustomerContractConditionId(137L),
						0,
						0,
						true,
						peugeotContractConditionFileName,
						contractAccessDeniedExpectedExceptions)));

		// [18]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.KOPAL_CITROEN,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(2L),
						BCsFacadeTestUtils.createUserId(4L),
						0,
						userPasswordForModification,
						userRoleListForModification,
						salesAreaListForModification,
						internalForAll,
						externalUserRoles,
						internalUserRoles,
						mandants,
						userAccessDeniedExpectedExceptions),
				new BCcAdminExternalSystemLogTestParameter(0, userAccessDeniedExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(1031L),
						BCsFacadeTestUtils.createCustomerInterestId(1513L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(2L),
						BCnCustomerInterestType.CUSTOMER,
						1,
						interestAccessDeniedExpectedExceptions),
				new BCcAdminCustomerContractConditionTestParameter(
						BCsFacadeTestUtils.createCustomerContractConditionId(137L),
						0,
						0,
						true,
						citroenContractConditionFileName,
						contractAccessDeniedExpectedExceptions)));

		// CUSTOMER

		// [19]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.BERGMANN_PEUGEOT,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(2L),
						BCsFacadeTestUtils.createUserId(4L),
						0,
						userPasswordForModification,
						userRoleListForModification,
						salesAreaListForModification,
						internalForAll,
						externalUserRoles,
						internalUserRoles,
						mandants,
						userAccessDeniedExpectedExceptions),
				new BCcAdminExternalSystemLogTestParameter(0, userAccessDeniedExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(11L),
						BCsFacadeTestUtils.createCustomerInterestId(21L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(1L),
						BCnCustomerInterestType.CUSTOMER,
						1,
						interestAccessDeniedExpectedExceptions),
				new BCcAdminCustomerContractConditionTestParameter(
						BCsFacadeTestUtils.createCustomerContractConditionId(137L),
						0,
						0,
						true,
						peugeotContractConditionFileName,
						contractAccessDeniedExpectedExceptions)));

		// [20]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.WERNER_PEUGEOT,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(2L),
						BCsFacadeTestUtils.createUserId(4L),
						0,
						userPasswordForModification,
						userRoleListForModification,
						salesAreaListForModification,
						internalForAll,
						externalUserRoles,
						internalUserRoles,
						mandants,
						userAccessDeniedExpectedExceptions),
				new BCcAdminExternalSystemLogTestParameter(0, userAccessDeniedExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(1031L),
						BCsFacadeTestUtils.createCustomerInterestId(1513L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(2L),
						BCnCustomerInterestType.CUSTOMER,
						1,
						interestAccessDeniedExpectedExceptions),
				new BCcAdminCustomerContractConditionTestParameter(
						BCsFacadeTestUtils.createCustomerContractConditionId(137L),
						0,
						0,
						true,
						peugeotContractConditionFileName,
						contractAccessDeniedExpectedExceptions)));

		return parameterBag.getData();
	}
}
