package com.bcpraha.prj.sdbp.bl.facade.admin.customer;

import java.util.Iterator;
import java.util.List;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.exception.BCxNotImplementedException;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryStructureState;
import com.bcpraha.prj.sdbp.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdbp.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsCustomerCategoryFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: customer category facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 10.10.2023 9:55
 */
public final class BCsCustomerCategoryFacadeTestParameterProvider {

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();
		String nextCustomerCategoryChannelCode = "CC009301";
		// ---- leaf
		//[0]
		parameterBag.add(new BCcCustomerCategoryStructureTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AUDI,
				BCsFacadeTestUtils.createCustomerCategoryStructureId(99000L),
				BCsFacadeTestUtils.createCustomerCategoryId(65L),
				BCsFacadeTestUtils.createCustomerCategoryId(100L),
				null,
				false,
				false,
				15,
				21,
				19,
				BCsFacadeTestUtils.createCustomerCategoryId(1L), //leaf
				true,
				true,
				false,
				"ABC",
				"123",
				BCnCustomerCategoryStructureState.ACTIVE,
				List.of(
						BCsFacadeTestUtils.createCustomerCategoryId(36L),
						BCsFacadeTestUtils.createCustomerCategoryId(38L),
						BCsFacadeTestUtils.createCustomerCategoryId(39L),
						BCsFacadeTestUtils.createCustomerCategoryId(40L),
						BCsFacadeTestUtils.createCustomerCategoryId(41L),
						BCsFacadeTestUtils.createCustomerCategoryId(42L)),
				BCsCommonConsts.IS_MASTER_DATA_MANAGEMENT_ENABLED ?
						new BCcCustomerCategoryStructureExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								BCxNotImplementedException.class,
								AccessDeniedException.class,
								null,
								null,
								null,
								BCxNotImplementedException.class,
								null,
								null) :
						new BCcCustomerCategoryStructureExpectedExceptions(
								AccessDeniedException.class
						)));
		//[1]
		parameterBag.add(new BCcCustomerCategoryStructureTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AUDI,
				BCsFacadeTestUtils.createCustomerCategoryStructureId(99000L),
				BCsFacadeTestUtils.createCustomerCategoryId(65L),
				BCsFacadeTestUtils.createCustomerCategoryId(100L),
				BCsFacadeTestUtils.createCustomerCategoryStructureId(15000L),
				true,
				true,
				15,
				21,
				19,
				BCsFacadeTestUtils.createCustomerCategoryId(1L), //leaf
				true,
				true,
				false,
				"ABC",
				"123",
				BCnCustomerCategoryStructureState.ACTIVE,
				List.of(
						BCsFacadeTestUtils.createCustomerCategoryId(36L),
						BCsFacadeTestUtils.createCustomerCategoryId(38L),
						BCsFacadeTestUtils.createCustomerCategoryId(39L),
						BCsFacadeTestUtils.createCustomerCategoryId(40L),
						BCsFacadeTestUtils.createCustomerCategoryId(41L),
						BCsFacadeTestUtils.createCustomerCategoryId(42L),
						BCsFacadeTestUtils.createCustomerCategoryId(128L)),
				BCsCommonConsts.IS_MASTER_DATA_MANAGEMENT_ENABLED ?
						new BCcCustomerCategoryStructureExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								BCxNotImplementedException.class,
								null,
								null,
								null,
								null,
								BCxNotImplementedException.class,
								null,
								null) :
						new BCcCustomerCategoryStructureExpectedExceptions(
								AccessDeniedException.class
						)));
		//[2]
		parameterBag.add(new BCcCustomerCategoryStructureTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AUDI,
				BCsFacadeTestUtils.createCustomerCategoryStructureId(99000L),
				BCsFacadeTestUtils.createCustomerCategoryId(65L),
				BCsFacadeTestUtils.createCustomerCategoryId(100L),
				BCsFacadeTestUtils.createCustomerCategoryStructureId(15000L),
				false,
				false,
				15,
				21,
				19,
				BCsFacadeTestUtils.createCustomerCategoryId(2L), //leaf
				true,
				false,
				false,
				"ABC",
				"123",
				BCnCustomerCategoryStructureState.ACTIVE,
				List.of(
						BCsFacadeTestUtils.createCustomerCategoryId(36L),
						BCsFacadeTestUtils.createCustomerCategoryId(38L),
						BCsFacadeTestUtils.createCustomerCategoryId(39L),
						BCsFacadeTestUtils.createCustomerCategoryId(40L),
						BCsFacadeTestUtils.createCustomerCategoryId(41L),
						BCsFacadeTestUtils.createCustomerCategoryId(42L),
						BCsFacadeTestUtils.createCustomerCategoryId(128L),
						BCsFacadeTestUtils.createCustomerCategoryId(23L),
						BCsFacadeTestUtils.createCustomerCategoryId(70L)),
				BCsCommonConsts.IS_MASTER_DATA_MANAGEMENT_ENABLED ?
						new BCcCustomerCategoryStructureExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								BCxNotImplementedException.class,
								null,
								null,
								null,
								null,
								BCxNotImplementedException.class,
								null,
								null) :
						new BCcCustomerCategoryStructureExpectedExceptions(
								AccessDeniedException.class
						)));
		//[3]
		parameterBag.add(new BCcCustomerCategoryStructureTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AUDI,
				BCsFacadeTestUtils.createCustomerCategoryStructureId(99000L),
				BCsFacadeTestUtils.createCustomerCategoryId(65L),
				null,
				BCsFacadeTestUtils.createCustomerCategoryStructureId(99000L),
				true,
				true,
				15,
				21,
				19,
				BCsFacadeTestUtils.createCustomerCategoryId(1L), //leaf
				false,
				true,
				false,
				"ABC",
				"123",
				BCnCustomerCategoryStructureState.ACTIVE,
				List.of(
						BCsFacadeTestUtils.createCustomerCategoryId(70L),
						BCsFacadeTestUtils.createCustomerCategoryId(71L)),
				BCsCommonConsts.IS_MASTER_DATA_MANAGEMENT_ENABLED ?
						new BCcCustomerCategoryStructureExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								BCxNotImplementedException.class,
								AccessDeniedException.class,
								null,
								null,
								null,
								BCxNotImplementedException.class,
								null,
								null) :
						new BCcCustomerCategoryStructureExpectedExceptions(
								AccessDeniedException.class
						)));
		//[4]
		parameterBag.add(new BCcCustomerCategoryStructureTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AUDI,
				BCsFacadeTestUtils.createCustomerCategoryStructureId(99000L),
				BCsFacadeTestUtils.createCustomerCategoryId(65L),
				null,
				BCsFacadeTestUtils.createCustomerCategoryStructureId(99000L),
				true,
				true,
				15,
				21,
				19,
				BCsFacadeTestUtils.createCustomerCategoryId(2L), //leaf
				false,
				false,
				false,
				"ABC",
				"123",
				BCnCustomerCategoryStructureState.ACTIVE,
				List.of(
						BCsFacadeTestUtils.createCustomerCategoryId(70L),
						BCsFacadeTestUtils.createCustomerCategoryId(71L),
						BCsFacadeTestUtils.createCustomerCategoryId(23L)),
				BCsCommonConsts.IS_MASTER_DATA_MANAGEMENT_ENABLED ?
						new BCcCustomerCategoryStructureExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								BCxNotImplementedException.class,
								AccessDeniedException.class,
								null,
								null,
								null,
								BCxNotImplementedException.class,
								null,
								null) :
						new BCcCustomerCategoryStructureExpectedExceptions(
								AccessDeniedException.class
						)));
		// ---- Channel
		// [5]
		parameterBag.add(new BCcCustomerCategoryStructureTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AUDI,
				BCsFacadeTestUtils.createCustomerCategoryStructureId(99000L),
				BCsFacadeTestUtils.createCustomerCategoryId(65L),
				null,
				null,
				false,
				false,
				15,
				21,
				19,
				BCsFacadeTestUtils.createCustomerCategoryId(6L),
				true,
				true,
				true,
				"ABC",
				"123",
				BCnCustomerCategoryStructureState.ACTIVE,
				List.of(
						BCsFacadeTestUtils.createCustomerCategoryId(70L),
						BCsFacadeTestUtils.createCustomerCategoryId(71L),
						BCsFacadeTestUtils.createCustomerCategoryId(38L)),
				BCsCommonConsts.IS_MASTER_DATA_MANAGEMENT_ENABLED ?
						new BCcCustomerCategoryStructureExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								BCxNotImplementedException.class,
								AccessDeniedException.class,
								null,
								null,
								null,
								BCxNotImplementedException.class,
								null,
								null) :
						new BCcCustomerCategoryStructureExpectedExceptions(
								AccessDeniedException.class
						)));
		//[6]
		parameterBag.add(new BCcCustomerCategoryStructureTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AUDI,
				BCsFacadeTestUtils.createCustomerCategoryStructureId(99000L),
				BCsFacadeTestUtils.createCustomerCategoryId(65L),
				null,
				BCsFacadeTestUtils.createCustomerCategoryStructureId(15000L),
				true,
				true,
				15,
				21,
				19,
				/* HPTASK martin.jurcik 10.10.2023 14:51 id of CC that is a channel and is not used in CCS(99000L) needed but is not in DB */
				BCsFacadeTestUtils.createCustomerCategoryId(1L),
				true,
				true,
				true,
				nextCustomerCategoryChannelCode,
				"123",
				BCnCustomerCategoryStructureState.ACTIVE,
				List.of(
						BCsFacadeTestUtils.createCustomerCategoryId(70L),
						BCsFacadeTestUtils.createCustomerCategoryId(71L),
						BCsFacadeTestUtils.createCustomerCategoryId(38L),
						BCsFacadeTestUtils.createCustomerCategoryId(23L)),
				BCsCommonConsts.IS_MASTER_DATA_MANAGEMENT_ENABLED ?
						new BCcCustomerCategoryStructureExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								BCxNotImplementedException.class,
								null,
								null,
								null,
								null,
								BCxNotImplementedException.class,
								null,
								null) :
						new BCcCustomerCategoryStructureExpectedExceptions(
								AccessDeniedException.class
						)));
		//[7]
		parameterBag.add(new BCcCustomerCategoryStructureTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AUDI,
				BCsFacadeTestUtils.createCustomerCategoryStructureId(99000L),
				BCsFacadeTestUtils.createCustomerCategoryId(65L),
				BCsFacadeTestUtils.createCustomerCategoryId(110L),
				BCsFacadeTestUtils.createCustomerCategoryStructureId(15000L),
				false,
				false,
				15,
				21,
				19,
				BCsFacadeTestUtils.createCustomerCategoryId(6L),
				true,
				false,
				true,
				nextCustomerCategoryChannelCode,
				"123",
				BCnCustomerCategoryStructureState.ACTIVE,
				List.of(
						BCsFacadeTestUtils.createCustomerCategoryId(100L)
				),
				BCsCommonConsts.IS_MASTER_DATA_MANAGEMENT_ENABLED ?
						new BCcCustomerCategoryStructureExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								BCxNotImplementedException.class,
								null,
								null,
								null,
								null,
								BCxNotImplementedException.class,
								null,
								IllegalArgumentException.class) :
						new BCcCustomerCategoryStructureExpectedExceptions(
								AccessDeniedException.class
						)));
		//[8]
		parameterBag.add(new BCcCustomerCategoryStructureTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AUDI,
				BCsFacadeTestUtils.createCustomerCategoryStructureId(99000L),
				BCsFacadeTestUtils.createCustomerCategoryId(65L),
				BCsFacadeTestUtils.createCustomerCategoryId(110L),
				BCsFacadeTestUtils.createCustomerCategoryStructureId(99000L),
				true,
				true,
				15,
				21,
				19,
				/* HPTASK martin.jurcik 10.10.2023 14:51 id of CC that is a channel and is not used in CCS(99000L) needed but is not in DB */
				BCsFacadeTestUtils.createCustomerCategoryId(1L),
				false,
				true,
				true,
				nextCustomerCategoryChannelCode,
				"123",
				BCnCustomerCategoryStructureState.ACTIVE,
				List.of(
						BCsFacadeTestUtils.createCustomerCategoryId(67L)
				),
				BCsCommonConsts.IS_MASTER_DATA_MANAGEMENT_ENABLED ?
						new BCcCustomerCategoryStructureExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								BCxNotImplementedException.class,
								AccessDeniedException.class,
								null,
								null,
								null,
								BCxNotImplementedException.class,
								null,
								IllegalArgumentException.class) :
						new BCcCustomerCategoryStructureExpectedExceptions(
								AccessDeniedException.class
						)));
		//[9]
		parameterBag.add(new BCcCustomerCategoryStructureTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AUDI,
				BCsFacadeTestUtils.createCustomerCategoryStructureId(99000L),
				BCsFacadeTestUtils.createCustomerCategoryId(65L),
				BCsFacadeTestUtils.createCustomerCategoryId(110L),
				BCsFacadeTestUtils.createCustomerCategoryStructureId(99000L),
				true,
				true,
				15,
				21,
				19,
				BCsFacadeTestUtils.createCustomerCategoryId(6L),
				false,
				false,
				true,
				nextCustomerCategoryChannelCode,
				"123",
				BCnCustomerCategoryStructureState.ACTIVE,
				List.of(
						BCsFacadeTestUtils.createCustomerCategoryId(67L),
						BCsFacadeTestUtils.createCustomerCategoryId(100L)
				),
				BCsCommonConsts.IS_MASTER_DATA_MANAGEMENT_ENABLED ?
						new BCcCustomerCategoryStructureExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								BCxNotImplementedException.class,
								AccessDeniedException.class,
								null,
								null,
								null,
								BCxNotImplementedException.class,
								null,
								IllegalArgumentException.class) :
						new BCcCustomerCategoryStructureExpectedExceptions(
								AccessDeniedException.class
						)));
		return parameterBag.getData();
	}
}
