package com.bcpraha.prj.psafs.bl.core.task;

import java.util.Iterator;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.core.common.BCsCoreTestUtils;

/**
 * <p>
 * Title: {@link BCsTaskManagementTestParameterProvider}
 * </p>
 * <p>
 * Description: Task Management Test Parameter Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 06.03.2024 12:25
 */
public class BCsTaskManagementTestParameterProvider {

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(new BCcTaskManagementTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				BCsCoreTestUtils.createUserSessionId(1L),
				BCsCoreTestUtils.createTaskExecutorId(2L),
				1,
				20,
				"Fabienne : Whose motorcycle is this?\n"
						+ "Butch : It's a chopper, baby.\n"
						+ "Fabienne : Whose chopper is this?\n"
						+ "Butch : It's Zed's.\n"
						+ "Fabienne : Who's Zed?\n"
						+ "Butch : Zed's dead, baby. Zed's dead.",
				new BCcTaskManagementExpectedExceptions(
						null,
						null,
						null
				)));

		return parameterBag.getData();
	}
}
