package com.bcpraha.prj.psafs.bl.facade.system;

import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsSecurityActionFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: SecurityActionFacadeTestParameterProvider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 04-05-2023 08:44
 */
public final class BCsSecurityActionFacadeTestParameterProvider {

	/**
	 * @return data
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		parameterBag.add(new BCcSecurityActionFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcSecurityActionTestParameter(
						BCsFacadeTestUtils.createApplicationVersionId(1L),
						7,
						new BCcSecurityActionExpectedExceptions(BCsCommonConsts.IS_SECURITY_ACTION_LIST_ENABLED
								? null
								: AccessDeniedException.class))));

		return parameterBag.getData();
	}
}
