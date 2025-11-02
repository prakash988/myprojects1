package com.bcpraha.prj.psafs.bl.facade.customer.subsidiary;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCiCustomerSubsidiaryTestParameter}
 * </p>
 * <p>
 * Description: Customer subsidiary test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/8/2022 6:00 PM
 */
public interface BCiCustomerSubsidiaryTestParameter extends BCiExpectedExceptionsProvider<BCiCustomerSubsidiaryExpectedExceptions> {

	/**
	 * Gets the identifier of the customer relation
	 *
	 * @return the identifier of the customer relation
	 */
	BCcDataId getCustomerRelationId();

	/**
	 * Gets the identifier of the customer
	 *
	 * @return the identifier of the customer
	 */
	BCcDataId getCustomerId();

	/**
	 * Gets the identifier of the new customer subsidiary
	 *
	 * @return the identifier of the new customer subsidiary
	 */
	BCcDataId getNewCustomerSubsidiaryId();

	/**
	 * Gets the customer subsidiary filtering condition
	 *
	 * @return the customer subsidiary filtering condition
	 */
	BCcFilterBinaryCondition<?> getCustomerSubsidiaryFilterCondition();

	/**
	 * Gets the valid since
	 *
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * Gets the valid until
	 *
	 * @return valid until
	 */
	Date getValidUntil();

	/**
	 * Gets customer subsidiary data file name for import
	 *
	 * @return customer subsidiary data file name for import
	 */
	String getImportCustomerSubsidiaryDataFileName();

	/**
	 * Gets expected number of customer subsidiary
	 *
	 * @return expected number of customer subsidiary
	 */
	Integer getExpectedCustomerSubsidiaryCount();

}
