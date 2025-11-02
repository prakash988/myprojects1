package com.bcpraha.prj.psafs.bl.facade.protocol.type;

import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsProtocolTypeFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: protocol type facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/18/2020 3:34 PM
 */
public final class BCsProtocolTypeFacadeTestParameterProvider {

	/**
	 * Constructs {@link BCsProtocolTypeFacadeTestParameterProvider}}
	 */
	public BCsProtocolTypeFacadeTestParameterProvider() {
	}

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(new BCcProtocolTypeFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolTypeTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						BCsFacadeTestUtils.createProtocolTypeId(139L),
						"promo code name",
						BCnProtocolLevel.DELEGATION_GRID,
						BCnProtocolSalesType.INDIRECT,
						null,
						135,
						new BCcProtocolTypeExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null))));

		// [1]
		parameterBag.add(new BCcProtocolTypeFacadeTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				new BCcProtocolTypeTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						BCsFacadeTestUtils.createProtocolTypeId(139L),
						"promo code name",
						BCnProtocolLevel.DELEGATION_GRID,
						BCnProtocolSalesType.INDIRECT,
						null,
						58,
						new BCcProtocolTypeExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class))));

		// [2]
		parameterBag.add(new BCcProtocolTypeFacadeTestParameter(
				BCsTestUserHelper.CARL_PEUGEOT,
				new BCcProtocolTypeTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						BCsFacadeTestUtils.createProtocolTypeId(139L),
						"promo code name",
						BCnProtocolLevel.DELEGATION_GRID,
						BCnProtocolSalesType.INDIRECT,
						null,
						60,
						new BCcProtocolTypeExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class))));

		return parameterBag.getData();
	}
}
