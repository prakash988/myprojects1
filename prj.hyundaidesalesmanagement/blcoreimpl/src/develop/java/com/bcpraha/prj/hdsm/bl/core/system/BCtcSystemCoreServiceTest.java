package com.bcpraha.prj.hdsm.bl.core.system;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.prj.hdsm.bl.common.system.BCiBenutzerTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;
import com.bcpraha.prj.hdsm.bl.core.common.BCcAbstractCommonTransactionalCoreTest;

/**
 * <p>
 * Title: {@link BCtcSystemCoreServiceTest}
 * </p>
 * <p>
 * Description: Tests the system core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 13. 12. 2013 11:20:24
 * @version $Rev$
 */
public class BCtcSystemCoreServiceTest extends BCcAbstractCommonTransactionalCoreTest {

	private final BCiBenutzerTestParameter userTestParam = BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR;

	@Autowired
	private BCiSystemCoreService systemCoreService;

	/**
	 * Tests the clean database job method
	 */
//	@Test(enabled = true)
//	public void testCleanDatabase() {
//		this.systemCoreService.cleanDatabase(24);
//	}

	@Override
	protected BCiBenutzerTestParameter getUserTestParameter() {
		return this.userTestParam;
	}

}
