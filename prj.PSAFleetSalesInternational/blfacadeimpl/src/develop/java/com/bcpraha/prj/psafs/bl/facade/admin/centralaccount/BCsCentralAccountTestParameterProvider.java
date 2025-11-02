package com.bcpraha.prj.psafs.bl.facade.admin.centralaccount;

import java.util.Iterator;
import java.util.List;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsCentralAccountTestParameterProvider}
 * </p>
 * <p>
 * Description: Central Account test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 08.07.2024 13:06
 */
public final class BCsCentralAccountTestParameterProvider {

	/**
	 * @return test data
	 */
	@DataProvider
	public static Iterator<Object[]> dataProvider() {
		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		BCcCentralAccountExpectedExceptions deactivatedCentralAccountExpectedExceptions = new BCcCentralAccountExpectedExceptions(
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				null,
				null,
				null,
				null,
				null,
				AccessDeniedException.class);

		parameterBag.add(new BCcCentralAccountTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				BCsFacadeTestUtils.createCentralAccountId(20101L),
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createMandantId(1L),
				"000600X",
				"000500X",
				List.of(BCnProtocolSalesType.CENTRALIZED, BCnProtocolSalesType.DIRECT),
				1,
				4,
				1,
				4,
				3,
				1,
				1,
				BCsCommonConsts.IS_CENTRAL_ACCOUNT_ENABLED ?
						new BCcCentralAccountExpectedExceptions(null) :
						deactivatedCentralAccountExpectedExceptions
		));

		return parameterBag.getData();
	}

}
