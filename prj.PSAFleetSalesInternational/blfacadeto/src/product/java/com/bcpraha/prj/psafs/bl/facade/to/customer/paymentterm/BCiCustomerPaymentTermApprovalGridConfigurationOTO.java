package com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm;

import java.util.List;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;

/**
 * <p>
 * Title: {@link BCiCustomerPaymentTermApprovalGridConfigurationOTO}
 * </p>
 * <p>
 * Description: Customer payment term approval grid configuration OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.04.2023 15:22
 */
@PlTO
public interface BCiCustomerPaymentTermApprovalGridConfigurationOTO extends BCiGridConfigurationOTO {

	/**
	 * @return the dynamic field definition list
	 */
	List<BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionOTO> getAuthorizationGroupFieldDefinitionList();

}
