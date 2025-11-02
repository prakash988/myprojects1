package com.bcpraha.prj.psafs.bl.facade.customer.contract;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCiCustomerContractTestParameter}
 * </p>
 * <p>
 * Description: Customer contract facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @date 15. 1. 2014 10:43:51
 * @version $Rev$
 */
public interface BCiCustomerContractTestParameter extends BCiCommonTestParameter,
		BCiExpectedExceptionsProvider<BCiCustomerContractExpectedExceptions> {

	/**
	 * @return the responsible user role for the customer contract overview
	 */
	BCnUserRole getCustomerContractOverviewResponsibleUserRole();

	/**
	 * @return the sales area responsible user identifier for the customer contract overview
	 */
	BCcDataId getCustomerContractOverviewSalesAreaResponsibleUserId();

	/**
	 * Gets the customer contract filter condition
	 *
	 * @return the customer contract filter condition
	 */
	BCcFilterBinaryCondition<?> getCustomerContractFilterCondition();

	/**
	 * Gets expected number of customer contracts
	 *
	 * @return expected number of customer contracts
	 */
	Integer getExpectedCustomerContractCount();

	/**
	 * Gets the "customer contract" identifier
	 *
	 * @return "customer contract" identifier
	 */
	BCcDataId getCustomerContractId();

	/**
	 * Gets the "customer contract period" identifier
	 *
	 * @return "customer contract period" identifier
	 */
	BCcDataId getCustomerContractPeriodId();

	/**
	 * Gets the "customer" identifier
	 *
	 * @return "customer" identifier
	 */
	BCcDataId getCustomerId();

	/* Additional attributes */

	/**
	 * @return the start date of the new customer contract
	 */
	Date getNewCustomerContractValidSince();

	/**
	 * @return the end date of the new customer contract
	 */
	Date getNewCustomerContractValidUntil();

	/**
	 * Gets the "customer contract type" identifier
	 *
	 * @return "customer contract type" identifier
	 */
	BCcDataId getCustomerContractTypeId();

	/**
	 * Gets the "customer contract state" identifier
	 *
	 * @return "customer contract state" identifier
	 */
	BCnCustomerContractState getCustomerContractState();

	/**
	 * Gets car line id
	 *
	 * @return car line id
	 */
	BCcDataId getCarLineId();

}
