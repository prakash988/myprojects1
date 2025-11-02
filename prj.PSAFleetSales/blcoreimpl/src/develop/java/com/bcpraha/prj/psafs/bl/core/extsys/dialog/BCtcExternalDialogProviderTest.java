package com.bcpraha.prj.psafs.bl.core.extsys.dialog;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.annotations.Test;

import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.core.common.BCcAbstractCommonTransactionalCoreTest;

/**
 * <p>
 * Title: {@link BCtcExternalDialogProviderTest}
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
 * @version $Rev$
 * @date 3. 12. 2013 16:34:17
 */
public class BCtcExternalDialogProviderTest extends BCcAbstractCommonTransactionalCoreTest {

	private final BCiUserTestParameter userTestParam = BCsTestUserHelper.SUPERVISOR_PEUGEOT;

	@Autowired
	private BCiExternalDialogProvider dialogProvider;

	/**
	 * Tests whether the importing routine runs correctly
	 */
	@Test
	public void testImportExternalData() {
		dialogProvider.importExternalData(getSessionUser(), null);
	}

	@Override
	protected BCiUserTestParameter getUserTestParameter() {
		return this.userTestParam;
	}

}
