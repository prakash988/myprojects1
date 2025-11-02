package com.bcpraha.prj.psafs.bl.facade.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.testng.annotations.AfterMethod;

import com.bcpraha.prj.psafs.bl.common.BCcAbstractCommonTransactionalTest;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;

/**
 * <p>
 * Title: {@link BCcAbstractCommonTransactionalWorkflowTest}
 * </p>
 * <p>
 * Description: Common transactional workflow test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 21. 1. 2014 14:17:16
 * @version $Rev$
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

		sessionFacade.logout();
	}
	
	/**
	 * @return the daoManager
	 */
	protected final BCiDaoManager getDaoManager() {
		return daoManager;
	}
	
}
