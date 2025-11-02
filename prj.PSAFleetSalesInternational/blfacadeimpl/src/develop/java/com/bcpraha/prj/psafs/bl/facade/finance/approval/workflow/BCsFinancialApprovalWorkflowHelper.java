package com.bcpraha.prj.psafs.bl.facade.finance.approval.workflow;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerFacade;
import com.bcpraha.prj.psafs.bl.facade.finance.BCiFinancialApprovalAuthorizationRequestFacade;
import com.bcpraha.prj.psafs.bl.facade.finance.BCiFinancialApprovalFacade;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdNewSimplifiedCustomerITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdNewSimplifiedCustomerITO;

/**
 * <p>
 * Title: {@link BCsFinancialApprovalWorkflowHelper}
 * </p>
 * <p>
 * Description: Financial Approval Workflow Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 22.07.2022 17:08
 */
@Component
public final class BCsFinancialApprovalWorkflowHelper {

	private static BCiFinancialApprovalFacade financialApprovalFacade;
	private static BCiCustomerFacade customerFacade;
	private static BCiFinancialApprovalAuthorizationRequestFacade financialApprovalAuthorizationRequestFacade;

	private BCsFinancialApprovalWorkflowHelper() {
	}

	/**
	 * @param aFinancialApprovalFacade ...
	 */
	@Autowired
	public void setFinancialApprovalFacade(BCiFinancialApprovalFacade aFinancialApprovalFacade) {
		financialApprovalFacade = aFinancialApprovalFacade;
	}

	/**
	 * @return ...
	 */
	public static BCiFinancialApprovalFacade getFinancialApprovalFacade() {
		return financialApprovalFacade;
	}

	/**
	 * @param aCustomerFacade ...
	 */
	@Autowired
	public void setCustomerFacade(BCiCustomerFacade aCustomerFacade) {
		customerFacade = aCustomerFacade;
	}

	/**
	 * @return ...
	 */
	public static BCiCustomerFacade getCustomerFacade() {
		return customerFacade;
	}

	/**
	 * @return ...
	 */
	public static BCiFinancialApprovalAuthorizationRequestFacade getFinancialApprovalAuthorizationRequestFacade() {
		return financialApprovalAuthorizationRequestFacade;
	}

	/**
	 * @param aFinancialApprovalAuthorizationRequestFacade ...
	 */
	@Autowired
	public void setFinancialApprovalAuthorizationRequestFacade(BCiFinancialApprovalAuthorizationRequestFacade aFinancialApprovalAuthorizationRequestFacade) {
		financialApprovalAuthorizationRequestFacade = aFinancialApprovalAuthorizationRequestFacade;
	}

	/**
	 * Create simplified customer for financial approval (for the Belgian market).
	 *
	 * @return customer ID
	 */
	public static BCcDataId createSimplifiedCustomer() {

		BCigdNewSimplifiedCustomerITO newSimplifiedCustomerITO = new BCcgdNewSimplifiedCustomerITO();
		newSimplifiedCustomerITO.setCustomerNationalIdent("10");
		newSimplifiedCustomerITO.setCustomerLegalName("Workflow Test Client");
		newSimplifiedCustomerITO.setStreet("U nádraží");
		newSimplifiedCustomerITO.setStreetNumber("10");
		newSimplifiedCustomerITO.setZip("25088");
		newSimplifiedCustomerITO.setCity("Čelákovice");
		newSimplifiedCustomerITO.setPhone("123456789");
		newSimplifiedCustomerITO.setCountryId(BCsFacadeTestUtils.createCountryId(21L));
		newSimplifiedCustomerITO.setPreferredKamDistrictId(null);
		newSimplifiedCustomerITO.setCustomerAddress1(null);
		newSimplifiedCustomerITO.setCustomerAddress2(null);

		BCiCustomerCreationResultOTO customerCreationResultOTO = customerFacade.createSimplifiedCustomer(newSimplifiedCustomerITO);
		return customerCreationResultOTO.getCustomerId();
	}
}
