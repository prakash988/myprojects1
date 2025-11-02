package com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionOTO}
 * </p>
 * <p>
 * Description: Customer payment term approval authorization group field definition OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.04.2023 15:19
 */
@PlTO
public interface BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionOTO extends BCiOutputDataObject {

	/**
	 * @return authorization group id
	 */
	BCcDataId getAuthorizationGroupId();

	/**
	 * @return authorization group name
	 */
	String getAuthorizationGroupName();

	/**
	 * @return the (grouped) field definition list
	 */
	List<BCiCustomerPaymentTermApprovalAuthorizationGridFieldDefinitionOTO> getFieldDefinitionList();

}
