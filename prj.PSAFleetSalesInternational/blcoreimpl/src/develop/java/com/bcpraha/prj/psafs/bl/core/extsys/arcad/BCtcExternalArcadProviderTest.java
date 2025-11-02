package com.bcpraha.prj.psafs.bl.core.extsys.arcad;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.core.common.BCcAbstractCommonTransactionalCoreTest;

/**
 * <p>
 * Title: {@link BCtcExternalArcadProviderTest}
 * </p>
 * <p>
 * Description: Arcad provider test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @date 3. 12. 2013 16:34:17
 * @version $Rev$
 *
 */
public class BCtcExternalArcadProviderTest extends BCcAbstractCommonTransactionalCoreTest {

	private final BCiUserTestParameter userTestParam = BCsTestUserHelper.SUPERVISOR_GERMANY;

	@Autowired
	private BCiExternalArcadProvider arcadProvider;
	
	/**
	 * Tests whether the importing routine runs correctly
	 */
	@Test
	public void testImportExternalData(){

		BCcProcessTask<BCcDataId> processTask = BCcProcessTask.createInstance();
		arcadProvider.importExternalData(getSessionUser(), processTask);
	}
	
	@Override
	protected BCiUserTestParameter getUserTestParameter() {
		return this.userTestParam;
	}

}
