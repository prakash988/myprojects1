package com.bcpraha.prj.psafs.bl.core.extsys.profleets;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.annotations.Test;

import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.core.common.BCcAbstractCommonTransactionalCoreTest;

/**
 * <p>
 * Title: {@link BCtcExternalProfleetsProviderTest}
 * </p>
 * <p>
 * Description: External profleets provider test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.05.2018 11:00
 */
public class BCtcExternalProfleetsProviderTest extends BCcAbstractCommonTransactionalCoreTest {

	private final BCiUserTestParameter userTestParam = BCsTestUserHelper.SUPERVISOR_PEUGEOT;

	@Autowired
	private BCiExternalProfleetsProvider profleetsProvider;

	/**
	 * Tests whether the importing routine runs correctly
	 */
	@Test(enabled = false)
	public void testExportExternalData() {
		profleetsProvider.exportInternalData(getSessionUser());
	}

	@Override
	protected BCiUserTestParameter getUserTestParameter() {
		return userTestParam;
	}
}
