package com.bcpraha.prj.sdbp.bl.facade.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.testng.annotations.AfterMethod;

import com.bcpraha.prj.sdbp.bl.common.BCcAbstractCommonTransactionalTest;
import com.bcpraha.prj.sdbp.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCnLogoutType;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;

/**
 * <p>
 * Title: {@link BCcAbstractCommonTransactionalWorkflowTest}
 * </p>
 * <p>
 * Description: Abstract Common Transactional Workflow Test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 20.03.2020 11:49
 */
@ContextConfiguration(locations = {
		"classpath*:application-facade-test-config.xml"
})
public class BCcAbstractCommonTransactionalWorkflowTest extends BCcAbstractCommonTransactionalTest {

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiSessionFacade sessionFacade;

	/**
	 * Logs out the test user
	 */
	@AfterMethod
	public void logoutUser() {
		getDaoManager().getSystemDAO().flush();

		sessionFacade.logout(BCnLogoutType.USER);
	}

	/**
	 * @return the daoManager
	 */
	protected final BCiDaoManager getDaoManager() {
		return daoManager;
	}

}
