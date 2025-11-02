package com.bcpraha.prj.psafs.bl.facade.admin.customerbranch;

import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.util.exception.BCxValidationException;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsCustomerBranchFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Customer branch facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 18/04/2021 12:58
 */
public class BCsCustomerBranchFacadeTestParameterProvider {

	/**
	 * Creates test cases.
	 *
	 * @return test data collection
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		BCiCustomerBranchExpectedExceptions readOnlyExpectedExceptions = new BCcCustomerBranchExpectedExceptions(
				null,
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class);

		// [0]
		parameterBag.add(new BCcCustomerBranchTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				BCsFacadeTestUtils.createCustomerBranchId(91L),
				"newBranch",
				"999",
				"136",
				false,
				"Modified",
				"129",
				"136",
				false,
				BCsFacadeTestUtils.createMarketId(2L),
				128,
				new BCcCustomerBranchExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						null,
						null)
		));
		// [1]
		parameterBag.add(new BCcCustomerBranchTestParameter(
				BCsTestUserHelper.ASSMANN_PEUGEOT,
				BCsFacadeTestUtils.createCustomerBranchId(1L),
				"test branch",
				"1001",
				null,
				true,
				"Maschinenbau/Anlagenbau/Maschinen",  // scenario with unmodified customerBranchEO fields
				"1",
				null,
				true,
				BCsFacadeTestUtils.createMarketId(2L),
				128,
				readOnlyExpectedExceptions
		));
		// [2]
		parameterBag.add(new BCcCustomerBranchTestParameter(
				BCsTestUserHelper.BINNER_PEUGEOT,
				BCsFacadeTestUtils.createCustomerBranchId(8L),
				"1018",
				"1018",
				null,
				false,
				"2",
				"5",
				"4",
				true,
				BCsFacadeTestUtils.createMarketId(4L),
				128,
				readOnlyExpectedExceptions
		));
		// [3]
		parameterBag.add(new BCcCustomerBranchTestParameter(
				BCsTestUserHelper.MANNS_PEUGEOT,
				BCsFacadeTestUtils.createCustomerBranchId(111L),
				null,  // arbitrary values because the given user has readOnly permissions
				null,
				null,
				true,
				null,
				null,
				null,
				true,
				BCsFacadeTestUtils.createMarketId(5L),
				128,
				readOnlyExpectedExceptions
		));
		// [4]
		parameterBag.add(new BCcCustomerBranchTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				BCsFacadeTestUtils.createCustomerBranchId(108L),
				"121",
				"1337",
				"007",
				false,
				"Transport",    // no modifications
				"108",
				null,
				true,
				BCsFacadeTestUtils.createMarketId(2L),
				128,
				new BCcCustomerBranchExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						null,
						null)
		));
		// [5]
		parameterBag.add(new BCcCustomerBranchTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				BCsFacadeTestUtils.createCustomerBranchId(15L),
				"Urlaubtage",
				"11",  // duplicate
				null,
				true,
				"Reinigung",  // duplicate
				"250",
				"222",
				false,
				BCsFacadeTestUtils.createMarketId(2L),
				128,
				new BCcCustomerBranchExpectedExceptions(
						null,
						null,
						null,
						BCxValidationException.class,
						BCxValidationException.class,
						null,
						null)
		));
		// [6]
		parameterBag.add(new BCcCustomerBranchTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				BCsFacadeTestUtils.createCustomerBranchId(44L),
				"No Name",
				"132",
				"4445",
				true,
				"",
				"",
				"446",
				false,
				BCsFacadeTestUtils.createMarketId(4L),
				128,
				new BCcCustomerBranchExpectedExceptions(
						null,
						null,
						null,
						IllegalArgumentException.class,
						null,
						null,
						null)
		));
		// [7]
		parameterBag.add(new BCcCustomerBranchTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				BCsFacadeTestUtils.createCustomerBranchId(3011L),  // belongs to customerBranchGroup 3 (market 3) -> Access Denied
				"NewBranch-Name",
				"666",
				"",
				true,
				"changed branch name",
				"321",
				"333",
				false,
				BCsFacadeTestUtils.createMarketId(2L),
				128,
				new BCcCustomerBranchExpectedExceptions(
						null,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)
		));

		// [8]
		parameterBag.add(new BCcCustomerBranchTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				BCsFacadeTestUtils.createCustomerBranchId(3011L),  // belongs to customerBranchGroup 3 (market 3) -> Access Denied
				"NewBranch-Name",
				"666",
				"",
				true,
				"changed branch name",
				"321",
				"333",
				false,
				BCsFacadeTestUtils.createMarketId(2L),
				128,
				new BCcCustomerBranchExpectedExceptions(AccessDeniedException.class)
		));

		// [9]
		parameterBag.add(new BCcCustomerBranchTestParameter(
				BCsTestUserHelper.CARL_PEUGEOT,
				BCsFacadeTestUtils.createCustomerBranchId(3011L),  // belongs to customerBranchGroup 3 (market 3) -> Access Denied
				"NewBranch-Name",
				"666",
				"",
				true,
				"changed branch name",
				"321",
				"333",
				false,
				BCsFacadeTestUtils.createMarketId(2L),
				128,
				new BCcCustomerBranchExpectedExceptions(AccessDeniedException.class)
		));

		return parameterBag.getData();
	}
}
