package com.bcpraha.prj.psafs.bl.facade.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.prj.psafs.bl.facade.admin.BCiCarModelFacade;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerFacade;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionInternalFacade;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;

/**
 * <p>
 * Title: {@link BCsWorkflowTestHelper}
 * </p>
 * <p>
 * Description: Workflow test helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 22. 1. 2014 9:51:15
 */
@Component
public final class BCsWorkflowTestHelper {

	private static BCiCustomerFacade customerFacade;
	private static BCiCarModelFacade carModelFacade;
	private static BCiSessionInternalFacade sessionFacade;
	private static BCiDaoManager daoManager;

	private BCsWorkflowTestHelper() {
	}

	/**
	 * @param aSessionFacade ...
	 */
	@Autowired
	public void setSessionFacade(BCiSessionInternalFacade aSessionFacade) {
		sessionFacade = aSessionFacade;
	}

	/**
	 * @param aCustomerFacade ...
	 */
	@Autowired
	public void setCustomerFacade(BCiCustomerFacade aCustomerFacade) {
		customerFacade = aCustomerFacade;
	}

	/**
	 * @param aCarModelFacade ...
	 */
	@Autowired
	public void setCarModelFacade(BCiCarModelFacade aCarModelFacade) {
		carModelFacade = aCarModelFacade;
	}

	/**
	 * @param aDaoManager ...
	 */
	@Autowired
	public void setDaoManager(BCiDaoManager aDaoManager) {
		daoManager = aDaoManager;
	}

	/**
	 * @return ...
	 */
	public static BCiSessionInternalFacade getSessionFacade() {
		return sessionFacade;
	}

	/**
	 * @return ...
	 */
	public static BCiCustomerFacade getCustomerFacade() {
		return customerFacade;
	}

	/**
	 * @return the carModelFacade
	 */
	public static BCiCarModelFacade getCarModelFacade() {
		return carModelFacade;
	}

	/**
	 * @return ...
	 */
	public static BCiDaoManager getDaoManager() {
		return daoManager;
	}

}
