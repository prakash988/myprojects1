package com.bcpraha.prj.sdbp.bl.facade.admin.customer;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryStructureState;
import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiCustomerCategoryStructureTestParameter}
 * </p>
 * <p>
 * Description: Customer category structure test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 7/24/2023 3:13 PM
 */
public interface BCiCustomerCategoryStructureTestParameter extends BCiCommonTestParameter, BCiExpectedExceptionsProvider<BCiCustomerCategoryStructureExpectedExceptions> {

	/**
	 * Gets customer category structure identifier
	 *
	 * @return customer category structure identifier
	 */
	BCcDataId getCustomerCategoryStructureId();

	/**
	 * Gets customer category identifier
	 *
	 * @return customer category identifier
	 */
	BCcDataId getCustomerCategoryId();

	/**
	 * Gets parent customer category identifier
	 *
	 * @return parent customer category identifier
	 */
	BCcDataId getParentCustomerCategoryId();

	/**
	 * Gets Customer Category Structure Id for test of method getCustomerCategoryStructureDetailForNew
	 *
	 * @return Customer Category Structure Id for test of method getCustomerCategoryStructureDetailForNew
	 */
	BCcDataId getDetailForNewCustomerCategoryStructureId();

	/**
	 * Gets whether is customer category channel
	 *
	 * @return whether is customer category channel
	 */
	boolean isCustomerCategoryChannel();

	/**
	 * Returns whether to create a transaction or not
	 *
	 * @return whether to create a transaction or not
	 */
	boolean createTransaction();

	/**
	 * Gets expected customer category structure item count
	 *
	 * @return expected customer category structure item count
	 */
	Integer getExpectedCustomerCategoryStructureItemCount();

	/**
	 * Gets expected available parent customer category item count
	 *
	 * @return expected available parent customer category item count
	 */
	Integer getExpectedAvailableParentCustomerCategoryItemCount();

	/**
	 * Gets expected available customer category item count
	 *
	 * @return expected available customer category item count
	 */
	Integer getExpectedAvailableCustomerCategoryItemCount();

	/**
	 * Gets Customer Category Id For Customer Category Structure Member Creation
	 *
	 * @return Customer Category Id For Customer Category Structure Member Creation
	 */
	BCcDataId getCustomerCategoryIdForCustomerCategoryStructureMemberTest();

	/**
	 * Whether to Create New Customer Category Structure
	 *
	 * @return Create New Customer Category Structure
	 */
	boolean createNewCustomerCategoryStructure();

	/**
	 * Whether to Create New Customer Category Structure member
	 *
	 * @return Create New Customer Category Structure member
	 */
	boolean createNewCustomerCategoryStructureMember();

	/**
	 * Whether customer category structure member is a channel
	 *
	 * @return customer category structure member is a channel
	 */
	boolean isCustomerCategoryStructureMemberChannel();

	/**
	 * Gets customer category code
	 *
	 * @return customer category code
	 */
	String getCustomerCategoryCode();

	/**
	 * Gets customer category name
	 *
	 * @return customer category name
	 */
	String getCustomerCategoryName();

	/**
	 * Gets customer category structure state
	 *
	 * @return Gets customer category structure state
	 */
	BCnCustomerCategoryStructureState getCustomerCategoryStructureState();

	/**
	 * Gets child customer category id list for order test
	 *
	 * @return child customer category id list for order test
	 */
	List<BCcDataId> getCustomerCategoryChildListForOrderTest();
}
