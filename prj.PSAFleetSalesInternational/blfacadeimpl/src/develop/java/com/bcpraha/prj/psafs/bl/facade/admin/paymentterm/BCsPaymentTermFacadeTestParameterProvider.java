package com.bcpraha.prj.psafs.bl.facade.admin.paymentterm;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;

import org.apache.commons.lang3.tuple.Pair;
import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcExpectedExceptions;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsPaymentTermFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Payment term facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 21.03.2023 16:15
 */
public class BCsPaymentTermFacadeTestParameterProvider {

	/**
	 * @return test data
	 */
	@DataProvider
	public static Iterator<Object[]> dataProvider() {
		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		BCcPaymentTermLeadTimeExpectedExceptions accessDeniedPaymentTermLeadTimeExpectedException = new BCcPaymentTermLeadTimeExpectedExceptions(
				AccessDeniedException.class);
		BCcPaymentTermLeadTimeTypeExpectedExceptions accessDeniedPaymentTermLeadTimeTypeExpectedException = new BCcPaymentTermLeadTimeTypeExpectedExceptions(
				AccessDeniedException.class);
		BCcExpectedExceptions accessDeniedExpectedException = new BCcExpectedExceptions(
				AccessDeniedException.class);

		// [0]
		parameterBag.add(new BCcPaymentTermFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_INTERNATIONAL,
				new BCcPaymentTermLeadTimeTestParameter(
						BCsFacadeTestUtils.createPaymentTermLeadTimeId(1L),
						"cod",
						1,
						true,
						Collections.emptyList(),
						3,
						BCsCommonConsts.IS_PAYMENT_TERM_ENABLED ? new BCcPaymentTermLeadTimeExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null) : accessDeniedPaymentTermLeadTimeExpectedException
				),
				new BCcPaymentTermLeadTimeTypeTestParameter(
						BCsFacadeTestUtils.createPaymentTermLeadTimeTypeId(11L),
						"cod",
						"name",
						true,
						Collections.singletonList(BCsFacadeTestUtils.createMarketId(3L)),
						4,
						BCsCommonConsts.IS_PAYMENT_TERM_ENABLED ? new BCcPaymentTermLeadTimeTypeExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								null) : accessDeniedPaymentTermLeadTimeTypeExpectedException
				),
				new BCcPaymentTermApprovalTypeTestParameter(
						Collections.emptyList(),
						BCsCommonConsts.IS_PAYMENT_TERM_ENABLED ? new BCcExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								null,
								null,
								null) : accessDeniedExpectedException)
		));

		// [1]
		parameterBag.add(new BCcPaymentTermFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcPaymentTermLeadTimeTestParameter(
						BCsFacadeTestUtils.createPaymentTermLeadTimeId(1L),
						"cod",
						1,
						true,
						Collections.emptyList(),
						3,
						BCsCommonConsts.IS_PAYMENT_TERM_ENABLED ? new BCcPaymentTermLeadTimeExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class) : accessDeniedPaymentTermLeadTimeExpectedException
				),
				new BCcPaymentTermLeadTimeTypeTestParameter(
						BCsFacadeTestUtils.createPaymentTermLeadTimeTypeId(11L),
						"cod",
						"name",
						true,
						Collections.singletonList(BCsFacadeTestUtils.createMarketId(3L)),
						4,
						BCsCommonConsts.IS_PAYMENT_TERM_ENABLED ? new BCcPaymentTermLeadTimeTypeExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class) : accessDeniedPaymentTermLeadTimeTypeExpectedException
				),
				new BCcPaymentTermApprovalTypeTestParameter(
						Arrays.asList(
								Pair.of(BCsFacadeTestUtils.createPaymentTermApprovalAuthorizationGroupId(4L), 1),
								Pair.of(BCsFacadeTestUtils.createPaymentTermApprovalAuthorizationGroupId(33L), 1),
								Pair.of(BCsFacadeTestUtils.createPaymentTermApprovalAuthorizationGroupId(35L), 1),
								Pair.of(BCsFacadeTestUtils.createPaymentTermApprovalAuthorizationGroupId(36L), 2),
								Pair.of(BCsFacadeTestUtils.createPaymentTermApprovalAuthorizationGroupId(37L), 2),
								Pair.of(BCsFacadeTestUtils.createPaymentTermApprovalAuthorizationGroupId(38L), 2),
								Pair.of(BCsFacadeTestUtils.createPaymentTermApprovalAuthorizationGroupId(40L), 3)),
						BCsCommonConsts.IS_PAYMENT_TERM_ENABLED ? new BCcExpectedExceptions(null) : accessDeniedExpectedException)
		));

		// [2]
		parameterBag.add(new BCcPaymentTermFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcPaymentTermLeadTimeTestParameter(
						BCsFacadeTestUtils.createPaymentTermLeadTimeId(1L),
						"cod",
						1,
						true,
						Collections.emptyList(),
						3,
						BCsCommonConsts.IS_PAYMENT_TERM_ENABLED ? new BCcPaymentTermLeadTimeExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class) : accessDeniedPaymentTermLeadTimeExpectedException
				),
				new BCcPaymentTermLeadTimeTypeTestParameter(
						BCsFacadeTestUtils.createPaymentTermLeadTimeTypeId(11L),
						"cod",
						"name",
						true,
						Collections.singletonList(BCsFacadeTestUtils.createMarketId(3L)),
						4,
						BCsCommonConsts.IS_PAYMENT_TERM_ENABLED ? new BCcPaymentTermLeadTimeTypeExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class) : accessDeniedPaymentTermLeadTimeTypeExpectedException
				),
				new BCcPaymentTermApprovalTypeTestParameter(
						Arrays.asList(
								Pair.of(BCsFacadeTestUtils.createPaymentTermApprovalAuthorizationGroupId(40L), 1),
								Pair.of(BCsFacadeTestUtils.createPaymentTermApprovalAuthorizationGroupId(39L), 1),
								Pair.of(BCsFacadeTestUtils.createPaymentTermApprovalAuthorizationGroupId(41L), 1),
								Pair.of(BCsFacadeTestUtils.createPaymentTermApprovalAuthorizationGroupId(38L), 2),
								Pair.of(BCsFacadeTestUtils.createPaymentTermApprovalAuthorizationGroupId(39L), 3),
								Pair.of(BCsFacadeTestUtils.createPaymentTermApprovalAuthorizationGroupId(17L), 2),
								Pair.of(BCsFacadeTestUtils.createPaymentTermApprovalAuthorizationGroupId(11L), 3)),
						BCsCommonConsts.IS_PAYMENT_TERM_ENABLED ? new BCcExpectedExceptions(
								null,
								null,
								null,
								null,
								IllegalArgumentException.class,
								null) : accessDeniedExpectedException)
		));

		return parameterBag.getData();
	}
}
