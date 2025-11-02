package com.bcpraha.prj.psafs.bl.core.system;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.annotations.Test;

import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.core.common.BCcAbstractCommonTransactionalCoreTest;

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

	private final BCiUserTestParameter userTestParam = BCsTestUserHelper.SUPERVISOR_GERMANY;

	@Autowired
	private BCiSystemCoreService systemCoreService;

	/**
	 * Tests the clean database job method
	 */
	@Test(enabled = true)
	public void testCleanDatabase() {
		this.systemCoreService.cleanDatabase(24);
	}

	/**
	 * Tests {@link BCiSystemCoreService#cleanHistoryData()}
	 */
	@Test(enabled = true)
	public void testCleanHistoryData() {
		this.systemCoreService.cleanHistoryData();
	}

	@Override
	protected BCiUserTestParameter getUserTestParameter() {
		return this.userTestParam;
	}

}
