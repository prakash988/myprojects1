package com.bcpraha.prj.psafs.bl.facade.customer.paymentterm.workflow;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerPaymentTermFacade;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;

/**
 * <p>
 * Title: {@link BCsCustomerPaymentWorkflowHelper}
 * </p>
 * <p>
 * Description: Customer payment workflow helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 25.04.2023 15:42
 */
@Component
public final class BCsCustomerPaymentWorkflowHelper {

	private static BCiDaoManager daoManager;
	private static BCiCustomerPaymentTermFacade customerPaymentTermFacade;

	private BCsCustomerPaymentWorkflowHelper() {
	}

	/**
	 * @return ...
	 */
	public static BCiCustomerPaymentTermFacade getCustomerPaymentTermFacade() {
		return customerPaymentTermFacade;
	}

	/**
	 * @param aCustomerPaymentTermFacade ...
	 */
	@Autowired
	public void setCustomerPaymentTermFacade(BCiCustomerPaymentTermFacade aCustomerPaymentTermFacade) {
		customerPaymentTermFacade = aCustomerPaymentTermFacade;
	}


	/**
	 * Gets DAO manager
	 *
	 * @return DAO manager
	 */
	public static  BCiDaoManager getDaoManager() {
		return daoManager;
	}

	/**
	 * @param aDaoManager the daoManager
	 */
	@Autowired
	public void setDaoManager(BCiDaoManager aDaoManager) {
		daoManager = aDaoManager;
	}
}
