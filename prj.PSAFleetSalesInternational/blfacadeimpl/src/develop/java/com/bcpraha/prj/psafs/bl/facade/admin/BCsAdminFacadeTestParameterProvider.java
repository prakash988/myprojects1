package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;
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
		BCiAdminUserExpectedExceptions userNoExpectedExceptions = new BCcAdminUserExpectedExceptions(null);
		BCiAdminUserExpectedExceptions userReadOnlyExpectedExceptions = new BCcAdminUserExpectedExceptions(
				null,
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class);
		BCiAdminUserExpectedExceptions userAccessDeniedExpectedExceptions = new BCcAdminUserExpectedExceptions(AccessDeniedException.class);

		BCcDataId mandantId1 = BCsFacadeTestUtils.createMandantId(1L);
		BCcDataId mandantId2 = BCsFacadeTestUtils.createMandantId(2L);

		List<BCcDataId> kamDistrictIdList = Collections.singletonList(BCsFacadeTestUtils.createKamDistrictId(415L));
		List<BCcDataId> salesAreaIdList1 = Collections.singletonList(BCsFacadeTestUtils.createSalesAreaId(302L));
		List<BCcDataId> salesAreaIdList2 = Arrays.asList(
				BCsFacadeTestUtils.createSalesAreaId(205L),
				BCsFacadeTestUtils.createSalesAreaId(201L));


		/* Citroen data for modification */

		List<BCiUserRoleITO> userRoleListForModification = new ArrayList<>();
		BCigdUserRoleITO userRole = new BCcgdUserRoleITO();
		userRole.setUserRoleId(BCsFacadeTestUtils.createUserRoleId(10L));
		userRole.setConfidentialDataAccessible(false);
		userRole.setKamDistrictIdList(Collections.emptyList());
		userRole.setSalesAreaList(Collections.emptyList());
		userRoleListForModification.add(userRole);


		/* Peugeot data for modification */
		List<BCiUserRoleITO> userRoleListForModification2 = new ArrayList<>();
		userRole = new BCcgdUserRoleITO();
		userRole.setUserRoleId(BCsFacadeTestUtils.createUserRoleId(170L));
		userRole.setConfidentialDataAccessible(false);
		userRole.setKamDistrictIdList(Collections.emptyList());
		userRole.setSalesAreaList(Collections.emptyList());
		userRoleListForModification2.add(userRole);

		List<BCiUserRoleITO> userRoleListForModification3 = new ArrayList<>();
		userRole = new BCcgdUserRoleITO();
		userRole.setUserRoleId(BCsFacadeTestUtils.createUserRoleId(110L));
		userRole.setConfidentialDataAccessible(false);
		userRole.setKamDistrictIdList(Collections.emptyList());
		BCigdUserSalesAreaITO userSalesArea = new BCcgdUserSalesAreaITO();
		userSalesArea.setMandantId(mandantId1);
		userSalesArea.setLkam(true);
		userSalesArea.setSalesAreaIdList(salesAreaIdList1);
		BCigdUserSalesAreaITO userSalesArea2 = new BCcgdUserSalesAreaITO();
		userSalesArea2.setMandantId(mandantId2);
		userSalesArea2.setLkam(false);
		userSalesArea2.setSalesAreaIdList(salesAreaIdList2);
		List<BCiUserSalesAreaITO> userSalesAreaList = Arrays.asList(userSalesArea, userSalesArea2);
		userRole.setSalesAreaList(userSalesAreaList);
		userRoleListForModification3.add(userRole);

		List<BCiUserRoleITO> userRoleListForModification4 = new ArrayList<>();
		userRole = new BCcgdUserRoleITO();
		userRole.setUserRoleId(BCsFacadeTestUtils.createUserRoleId(20L));
		userRole.setConfidentialDataAccessible(false);
		userRole.setKamDistrictIdList(kamDistrictIdList);
		userRole.setSalesAreaList(Collections.emptyList());
		userRoleListForModification4.add(userRole);

		List<BCiUserRoleITO> userRoleListForModification5 = new ArrayList<>();
		userRole = new BCcgdUserRoleITO();
		userRole.setUserRoleId(BCsFacadeTestUtils.createUserRoleId(10L));
		userRole.setConfidentialDataAccessible(false);
		userRole.setKamDistrictIdList(Collections.emptyList());
		userRole.setSalesAreaList(Collections.emptyList());
		userRoleListForModification5.add(userRole);
		userRole = new BCcgdUserRoleITO();
		userRole.setUserRoleId(BCsFacadeTestUtils.createUserRoleId(11L));
		userRole.setConfidentialDataAccessible(false);
		userRole.setKamDistrictIdList(Collections.emptyList());
		userRole.setSalesAreaList(Collections.emptyList());
		userRoleListForModification5.add(userRole);
		userRole = new BCcgdUserRoleITO();
		userRole.setUserRoleId(BCsFacadeTestUtils.createUserRoleId(12L));
		userRole.setConfidentialDataAccessible(false);
		userRole.setKamDistrictIdList(Collections.emptyList());
		userRole.setSalesAreaList(Collections.emptyList());
		userRoleListForModification5.add(userRole);

		BCcDataId userRoleId = BCsFacadeTestUtils.createUserRoleId(20L);

		// SUPERVISOR

		// [0]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(1L),
						44,
						userRoleId,
						userRoleListForModification5,
						userNoExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(2011L),
						BCsFacadeTestUtils.createCustomerInterestId(2021L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(201L),
						BCnCustomerInterestType.CUSTOMER,
						1,
						new BCcAdminUserExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								null))
		));

		// [1]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(17L),
						44,
						userRoleId, userRoleListForModification2,
						new BCcAdminUserExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								null)),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(2512L),
						BCsFacadeTestUtils.createCustomerInterestId(2516L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(203L),
						BCnCustomerInterestType.CUSTOMER_PERSON,
						3,
						new BCcAdminUserExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								null))
		));

		// [2]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(11L),
						44,
						userRoleId,
						userRoleListForModification3,
						userNoExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(2512L),
						BCsFacadeTestUtils.createCustomerInterestId(2516L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(203L),
						BCnCustomerInterestType.CUSTOMER_PERSON,
						3,
						new BCcAdminUserExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								null))
		));

		// [3]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(11L),
						44,
						userRoleId, userRoleListForModification3,
						userNoExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(2512L),
						BCsFacadeTestUtils.createCustomerInterestId(2516L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(203L),
						BCnCustomerInterestType.CUSTOMER_PERSON,
						3,
						new BCcAdminUserExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								null))
		));

		// [4]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(2L),
						44,
						userRoleId, userRoleListForModification4,
						userNoExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(2012L),
						BCsFacadeTestUtils.createCustomerInterestId(2022L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(202L),
						BCnCustomerInterestType.CUSTOMER_PERSON,
						3,
						new BCcAdminUserExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								null))
		));

		// KAM

		// [5]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.KING_PEUGEOT,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(11L),
						44,
						userRoleId, userRoleListForModification4,
						userReadOnlyExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(2512L),
						BCsFacadeTestUtils.createCustomerInterestId(2516L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(203L),
						BCnCustomerInterestType.CUSTOMER_PERSON,
						3,
						userAccessDeniedExpectedExceptions)
		));

		// [6]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.KING_CITROEN,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(12L),
						44,
						userRoleId, userRoleListForModification,
						userReadOnlyExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(2012L),
						BCsFacadeTestUtils.createCustomerInterestId(2022L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(202L),
						BCnCustomerInterestType.CUSTOMER_PERSON,
						3,
						userAccessDeniedExpectedExceptions)
		));

		// BACK_OFFICE

		// [7]
		parameterBag.add(new BCcAdminFacadeTestParameter(BCsTestUserHelper.ASSMANN_PEUGEOT, new BCcAdminUserTestParameter(
				BCsFacadeTestUtils.createUserId(11L),
				44,
				userRoleId, userRoleListForModification4,
				userReadOnlyExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(2512L),
						BCsFacadeTestUtils.createCustomerInterestId(2516L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(203L),
						BCnCustomerInterestType.CUSTOMER_PERSON,
						3,
						userAccessDeniedExpectedExceptions)
		));

		// [8]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.ASSMANN_CITROEN,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(12L),
						44,
						userRoleId, userRoleListForModification,
						userReadOnlyExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(2012L),
						BCsFacadeTestUtils.createCustomerInterestId(2022L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(202L),
						BCnCustomerInterestType.CUSTOMER_PERSON,
						3,
						userAccessDeniedExpectedExceptions)
		));

		// HEAD OF KAM

		// [9]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.MANNS_PEUGEOT,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(2L),
						44,
						userRoleId, userRoleListForModification,
						userReadOnlyExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(2512L),
						BCsFacadeTestUtils.createCustomerInterestId(2516L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(203L),
						BCnCustomerInterestType.CUSTOMER_PERSON,
						3,
						userAccessDeniedExpectedExceptions)
		));

		// [10]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.MANNS_CITROEN,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(2L),
						44,
						userRoleId, userRoleListForModification4,
						userReadOnlyExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(2031L),
						BCsFacadeTestUtils.createCustomerInterestId(2513L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(202L),
						BCnCustomerInterestType.CUSTOMER,
						1,
						userAccessDeniedExpectedExceptions)
		));

		// HEAD_OF_B2B_SMALL_FLEET

		// [11]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.RIEBER_PEUGEOT,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(2L),
						44,
						userRoleId, userRoleListForModification,
						userReadOnlyExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(2011L),
						BCsFacadeTestUtils.createCustomerInterestId(2021L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(201L),
						BCnCustomerInterestType.CUSTOMER,
						1,
						userAccessDeniedExpectedExceptions)
		));

		// [12]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.RIEBER_CITROEN,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(2L),
						44,
						userRoleId, userRoleListForModification,
						userReadOnlyExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(2031L),
						BCsFacadeTestUtils.createCustomerInterestId(2513L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(202L),
						BCnCustomerInterestType.CUSTOMER,
						1,
						userAccessDeniedExpectedExceptions)
		));

		// B2B

		// [13]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.ZIMMER_PEUGEOT,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(2L),
						44,
						userRoleId, userRoleListForModification,
						userReadOnlyExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(2011L),
						BCsFacadeTestUtils.createCustomerInterestId(2021L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(201L),
						BCnCustomerInterestType.CUSTOMER,
						1,
						userAccessDeniedExpectedExceptions)
		));

		// [14]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.ZIMMER_CITROEN,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(2L),
						44,
						userRoleId, userRoleListForModification,
						userReadOnlyExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(2031L),
						BCsFacadeTestUtils.createCustomerInterestId(2513L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(202L),
						BCnCustomerInterestType.CUSTOMER,
						1,
						userAccessDeniedExpectedExceptions)
		));

		// [15]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(2L),
						44,
						userRoleId, userRoleListForModification,
						userAccessDeniedExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(2031L),
						BCsFacadeTestUtils.createCustomerInterestId(2513L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(202L),
						BCnCustomerInterestType.CUSTOMER,
						1,
						userAccessDeniedExpectedExceptions)
		));

		// [16]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.CARL_PEUGEOT,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(2L),
						44,
						userRoleId, userRoleListForModification,
						userAccessDeniedExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(2031L),
						BCsFacadeTestUtils.createCustomerInterestId(2513L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(202L),
						BCnCustomerInterestType.CUSTOMER,
						1,
						userAccessDeniedExpectedExceptions)
		));

		// DEALER

		// [17]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.WOLF_PEUGEOT,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(2L),
						33,
						userRoleId, userRoleListForModification,
						userAccessDeniedExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(2011L),
						BCsFacadeTestUtils.createCustomerInterestId(2021L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(201L),
						BCnCustomerInterestType.CUSTOMER,
						1,
						userAccessDeniedExpectedExceptions)
		));

		// [18]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.KOPAL_CITROEN,
				new BCcAdminUserTestParameter(
						BCsFacadeTestUtils.createUserId(2L),
						33,
						userRoleId, userRoleListForModification,
						userAccessDeniedExpectedExceptions),
				new BCcAdminCustomerInterestTestParameter(
						12,
						BCsFacadeTestUtils.createCustomerInterestId(2031L),
						BCsFacadeTestUtils.createCustomerInterestId(2513L),
						BCsFacadeTestUtils.createCustomerInterestGroupId(202L),
						BCnCustomerInterestType.CUSTOMER,
						1,
						userAccessDeniedExpectedExceptions)
		));
		return parameterBag.getData();
	}
}
