package com.bcpraha.prj.psafs.bl.facade.extsys;

import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcExpectedExceptions;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;

/**
 * <p>
 * Title: {@link BCsExternalSystemFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: external system facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/16/2021 11:30 AM
 */
public class BCsExternalSystemFacadeTestParameterProvider {

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		/* test data */
		BCiExpectedExceptions noExpectedExceptions = new BCcExpectedExceptions(null);
		BCiExpectedExceptions accessDeniedExpectedExceptions = new BCcExpectedExceptions(AccessDeniedException.class);

		// [0]
		parameterBag.add(new BCcExternalSystemFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_INTERNATIONAL,
				new BCcExternalSystemTestParameter(new BCcExternalSystemExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						BCsCommonConsts.IS_EXTERNAL_FAD_IMPORT_ENABLED ? null : AccessDeniedException.class,
						null)),
				new BCcExternalSystemLogTestParameter(0, noExpectedExceptions)
		));
		// [1]
		parameterBag.add(new BCcExternalSystemFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcExternalSystemTestParameter(new BCcExternalSystemExpectedExceptions(
						null,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						BCsCommonConsts.IS_EXTERNAL_FAD_IMPORT_ENABLED ? null : AccessDeniedException.class,
						null)),
				new BCcExternalSystemLogTestParameter(0, noExpectedExceptions)
		));
		// [2]
		parameterBag.add(new BCcExternalSystemFacadeTestParameter(
				BCsTestUserHelper.ZIMMER_PEUGEOT,
				new BCcExternalSystemTestParameter(new BCcExternalSystemExpectedExceptions(AccessDeniedException.class)),
				new BCcExternalSystemLogTestParameter(0, accessDeniedExpectedExceptions)
		));
		// [3]
		parameterBag.add(new BCcExternalSystemFacadeTestParameter(
				BCsTestUserHelper.KING_CITROEN,
				new BCcExternalSystemTestParameter(new BCcExternalSystemExpectedExceptions(AccessDeniedException.class)),
				new BCcExternalSystemLogTestParameter(0, accessDeniedExpectedExceptions)
		));
		// [4]
		parameterBag.add(new BCcExternalSystemFacadeTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				new BCcExternalSystemTestParameter(new BCcExternalSystemExpectedExceptions(AccessDeniedException.class)),
				new BCcExternalSystemLogTestParameter(0, accessDeniedExpectedExceptions)
		));
		// [5]
		parameterBag.add(new BCcExternalSystemFacadeTestParameter(
				BCsTestUserHelper.CARL_PEUGEOT,
				new BCcExternalSystemTestParameter(new BCcExternalSystemExpectedExceptions(AccessDeniedException.class)),
				new BCcExternalSystemLogTestParameter(0, accessDeniedExpectedExceptions)
		));
		// [6]
		parameterBag.add(new BCcExternalSystemFacadeTestParameter(
				BCsTestUserHelper.KOPAL_CITROEN,
				new BCcExternalSystemTestParameter(new BCcExternalSystemExpectedExceptions(AccessDeniedException.class)),
				new BCcExternalSystemLogTestParameter(0, accessDeniedExpectedExceptions)
		));

		return parameterBag.getData();
	}
}
