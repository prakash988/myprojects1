package com.bcpraha.prj.psafs.bl.facade.protocol.solicitation;

import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsProtocolSolicitationFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Protocol solicitation facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.03.2023 14:51
 */
public final class BCsProtocolSolicitationFacadeTestParameterProvider {

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		BCcProtocolSolicitationExpectedExceptions expectedExceptions = new BCcProtocolSolicitationExpectedExceptions(
				null,
				null,
				AccessDeniedException.class,
				null,
				null,
				null,
				null,
				null,
				null);

		expectedExceptions = BCsCommonConsts.IS_C1ST_SOLICITATION_CREATION_ENABLED
				? expectedExceptions
				: new BCcProtocolSolicitationExpectedExceptions(AccessDeniedException.class);

		// [0]
		parameterBag.add(new BCcProtocolSolicitationFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolSolicitationTestParameter(
						BCsFacadeTestUtils.createCustomerId(1L),
						BCsFacadeTestUtils.createDealerId(1002L),
						BCsFacadeTestUtils.createProtocolTypeId(5004L),
						null,
						BCsFacadeTestUtils.createPromoCodeId(1111L),
						null,
						BCsFacadeTestUtils.createCarModelId(11501L),
						4,
						BCsFacadeTestUtils.createCarSegmentId(110L),
						"other",
						new BCcProtocolSolicitationExpectedExceptions(AccessDeniedException.class))));

		// [1]
		parameterBag.add(new BCcProtocolSolicitationFacadeTestParameter(
				BCsTestUserHelper.SCHMIT_PEUGEOT,
				new BCcProtocolSolicitationTestParameter(
						BCsFacadeTestUtils.createCustomerId(1L),
						BCsFacadeTestUtils.createDealerId(1002L),
						BCsFacadeTestUtils.createProtocolTypeId(5004L),
						null,
						BCsFacadeTestUtils.createPromoCodeId(1112L),
						null,
						BCsFacadeTestUtils.createCarModelId(11501L),
						4,
						BCsFacadeTestUtils.createCarSegmentId(110L),
						"other",
						expectedExceptions)));

		// [2]
		parameterBag.add(new BCcProtocolSolicitationFacadeTestParameter(
				BCsTestUserHelper.SCHMIT_PEUGEOT,
				new BCcProtocolSolicitationTestParameter(
						BCsFacadeTestUtils.createCustomerId(1L),
						BCsFacadeTestUtils.createDealerId(1002L),
						BCsFacadeTestUtils.createProtocolTypeId(5004L),
						null,
						BCsFacadeTestUtils.createPromoCodeId(1111L),
						null,
						BCsFacadeTestUtils.createCarModelId(11501L),
						4,
						BCsFacadeTestUtils.createCarSegmentId(110L),
						"other",
						BCsCommonConsts.IS_C1ST_SOLICITATION_CREATION_ENABLED
								? new BCcProtocolSolicitationExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								null,
								null)
								: new BCcProtocolSolicitationExpectedExceptions(AccessDeniedException.class))));

		// [3]
		parameterBag.add(new BCcProtocolSolicitationFacadeTestParameter(
				BCsTestUserHelper.WOLF_PEUGEOT,
				new BCcProtocolSolicitationTestParameter(
						BCsFacadeTestUtils.createCustomerId(1L),
						BCsFacadeTestUtils.createDealerId(1003L),
						null,
						BCsFacadeTestUtils.createScoringGroupId(1L),
						BCsFacadeTestUtils.createPromoCodeId(1111L),
						null,
						BCsFacadeTestUtils.createCarModelId(11501L),
						4,
						BCsFacadeTestUtils.createCarSegmentId(110L),
						"other",
						BCsCommonConsts.IS_C1ST_SOLICITATION_CREATION_ENABLED
								? new BCcProtocolSolicitationExpectedExceptions(
								null)
								: new BCcProtocolSolicitationExpectedExceptions(AccessDeniedException.class))));

		return parameterBag.getData();
	}

}
