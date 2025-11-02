package com.bcpraha.prj.psafs.bl.core.extsys.psabank;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.core.common.BCcAbstractCommonTransactionalCoreTest;

/**
 * <p>
 * Title: {@link BCtcExternalPsaBankProviderTest}
 * </p>
 * <p>
 * Description: external psa bank provider test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/3/2019 10:05 AM
 */
public class BCtcExternalPsaBankProviderTest extends BCcAbstractCommonTransactionalCoreTest {

	private final BCiUserTestParameter userTestParam = BCsTestUserHelper.SUPERVISOR_PEUGEOT;

	@Autowired
	private BCiExternalPsaBankProvider psaBankProvider;

	/**
	 * Tests whether the importing routine runs correctly
	 */
	@Test
	public void testImportExternalData() {

		BCcProcessTask<BCcDataId> processTask = BCcProcessTask.createInstance();
		psaBankProvider.importExternalData(getSessionUser(), processTask);
	}

	@Override
	protected BCiUserTestParameter getUserTestParameter() {
		return this.userTestParam;
	}
}
