package com.bcpraha.prj.psafs.bl.core.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.annotations.Test;

import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.core.common.BCcAbstractCommonTransactionalCoreTest;

/**
 * <p>
 * Title: {@link BCtcSecurityCoreServiceTest}
 * </p>
 * <p>
 * Description: Tests the security core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author prakash_gangappa
 * @date 31-03-2023 10:27
 */
public class BCtcSecurityCoreServiceTest extends BCcAbstractCommonTransactionalCoreTest {

	private final BCiUserTestParameter userTestParam = BCsTestUserHelper.SUPERVISOR_GERMANY;

	@Autowired
	private BCiSecurityCoreService securityCoreService;

	/**
	 * Tests {@link BCiSecurityCoreService#generateSecurityUserRoleMatrix(String)}
	 */
	@Test
	public void testGenerateSecurityUserRoleMatrix() {
		this.securityCoreService.generateSecurityUserRoleMatrix("1");
	}

	@Override
	protected BCiUserTestParameter getUserTestParameter() {
		return this.userTestParam;
	}

}
