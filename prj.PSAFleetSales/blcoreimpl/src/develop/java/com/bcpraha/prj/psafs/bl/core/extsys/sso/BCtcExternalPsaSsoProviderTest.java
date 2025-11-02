package com.bcpraha.prj.psafs.bl.core.extsys.sso;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.core.common.BCcAbstractCommonTransactionalCoreTest;

/**
 * <p>
 * Title: {@link BCtcExternalPsaSsoProviderTest}
 * </p>
 * <p>
 * Description: External PSA SSO provider test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 12. 12. 2013 13:52:29
 */
public class BCtcExternalPsaSsoProviderTest extends BCcAbstractCommonTransactionalCoreTest {

	private final BCiUserTestParameter userTestParam = BCsTestUserHelper.SUPERVISOR_PEUGEOT;

	@Autowired
	private BCiExternalPsaSsoProvider ssoProvider;

	/**
	 *
	 */
	@Test
	public void testImportExternalData() {

		BCcProcessTask<BCcDataId> processTask = BCcProcessTask.createInstance();
		this.ssoProvider.importExternalData(getSessionUser(), processTask);
	}

	@Override
	protected BCiUserTestParameter getUserTestParameter() {
		return this.userTestParam;
	}

}
