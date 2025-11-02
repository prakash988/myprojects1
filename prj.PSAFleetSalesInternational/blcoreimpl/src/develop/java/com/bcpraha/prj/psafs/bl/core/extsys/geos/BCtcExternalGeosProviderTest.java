package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.core.common.BCcAbstractCommonTransactionalCoreTest;

/**
 * <p>
 * Title: {@link BCtcExternalGeosProviderTest}
 * </p>
 * <p>
 * Description: Geos provider test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 1/12/2022 10:22 AM
 */
public class BCtcExternalGeosProviderTest extends BCcAbstractCommonTransactionalCoreTest {

	private final BCiUserTestParameter userTestParam = BCsTestUserHelper.SUPERVISOR_GERMANY;

	@Autowired
	private BCiExternalGeosProvider geosProvider;

	/**
	 * Tests whether the importing routine runs correctly
	 */
	@Test
	public void testImportExternalData() {

		BCcProcessTask<BCcDataId> processTask = BCcProcessTask.createInstance();
		geosProvider.importExternalData(getSessionUser(), processTask);
	}

	@Override
	protected BCiUserTestParameter getUserTestParameter() {
		return this.userTestParam;
	}

}