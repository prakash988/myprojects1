package com.bcpraha.prj.sdbp.bl.facade.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.prj.sdbp.bl.facade.session.BCiSessionInternalFacade;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;

/**
 * <p>
 * Title: {@link BCsCommonWorkflowTestHelper}
 * </p>
 * <p>
 * Description: Common Workflow Test Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 20.03.2020 11:54
 */
@Component
public final class BCsCommonWorkflowTestHelper{

	private static BCiDaoManager daoManager;
	private static BCiSessionInternalFacade sessionFacade;

	private BCsCommonWorkflowTestHelper() {
	}

	/**
	 * @param aDaoManager dao manager
	 */
	@Autowired
	public void setDaoManager(BCiDaoManager aDaoManager) {
		daoManager = aDaoManager;
	}

	/**
	 * @param aSessionFacade session facade
	 */
	@Autowired
	public void setSessionFacade(BCiSessionInternalFacade aSessionFacade) {
		sessionFacade = aSessionFacade;
	}

	/**
	 * @return dao manager
	 */
	public static BCiDaoManager getDaoManager() {
		return daoManager;
	}

	/**
	 * @return session facade
	 */
	public static BCiSessionInternalFacade getSessionFacade() {
		return sessionFacade;
	}
}
