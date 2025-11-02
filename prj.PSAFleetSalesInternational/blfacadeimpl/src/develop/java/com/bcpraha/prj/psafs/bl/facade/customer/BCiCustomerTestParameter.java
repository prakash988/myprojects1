package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiCustomerTestParameter}
 * </p>
 * <p>
 * Description: Customer test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 28. 11. 2013 18:45:10
 */
public interface BCiCustomerTestParameter extends BCiExpectedExceptionsProvider<BCiCustomerExpectedExceptions> {

	/**
	 * Gets the customer id
	 *
	 * @return the customer id
	 */
	BCcDataId getCustomerId();

	/**
	 * @return leaser id
	 */
	BCcDataId getLeaserId();

	/**
	 * @return leaser person id
	 */
	BCcDataId getLeaserPersonId();

	/**
	 * Gets the car segment id car count map
	 *
	 * @return the car segment id car count map
	 */
	Map<BCcDataId, Map<String, Integer>> getCarSegmentIdCarCountMap();

	/**
	 * @return estimated car count map
	 */
	Map<String, Integer> getEstimatedCarCountMap();

	/**
	 * Gets the customer filtering condition
	 *
	 * @return the customer filtering condition
	 */
	BCiAbstractFilterNode getCustomerFilterCondition();

	/**
	 * Gets the isExternalCustomerIdentificationListModified
	 *
	 * @return the isExternalCustomerIdentificationListModified
	 */
	boolean isExternalCustomerIdentificationListModified();

	/**
	 * Gets expected number of found customers
	 *
	 * @return expected number of found customers
	 */
	Integer getExpectedCustomerCount();

	/**
	 * @return customer subsidiary source file name
	 */
	String getImportCustomerSubsidiaryGlobalDataFileName();

	/**
	 * @return list of customer DVLA codes
	 */
	List<String> getCustomerDvlaCodeList();

}
