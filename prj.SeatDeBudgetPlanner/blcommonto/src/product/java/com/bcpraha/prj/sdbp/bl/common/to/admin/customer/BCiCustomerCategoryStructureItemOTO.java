package com.bcpraha.prj.sdbp.bl.common.to.admin.customer;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryStructureState;

/**
 * <p>
 * Title: {@link BCiCustomerCategoryStructureItemOTO}
 * </p>
 * <p>
 * Description: Customer category structure item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 7/24/2023 12:41 PM
 */
@BlTO
@PlTO(idProperty = "customerCategoryStructureId")
public interface BCiCustomerCategoryStructureItemOTO extends BCiOutputDataObject {

	/**
	 * Gets customer category structure identifier
	 *
	 * @return customer category structure identifier
	 */
	BCcDataId getCustomerCategoryStructureId();

	/**
	 * Gets customer category structure code
	 *
	 * @return customer category structure code
	 */
	String getCustomerCategoryStructureCode();

	/**
	 * Gets customer category structure name
	 *
	 * @return customer category structure name
	 */
	String getCustomerCategoryStructureName();

	/**
	 * @return customer structure version
	 */
	String getCustomerStructureVersion();

	/**
	 * Gets customer category structure state
	 *
	 * @return customer category structure state
	 */
	BCnCustomerCategoryStructureState getCustomerCategoryStructureState();

	/**
	 * Gets whether customer category structure is active
	 *
	 * @return true when customer category structure is active
	 */
	boolean isActive();

	/**
	 * Gets valid since
	 *
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * Gets valid until
	 *
	 * @return valid until
	 */
	Date getValidUntil();

	/**
	 * Gets created by user name
	 *
	 * @return created by user name
	 */
	String getCreatedByUserName();

	/**
	 * Gets created at
	 *
	 * @return created at
	 */
	Date getCreatedAt();

	/**
	 * Gets changed by user name
	 *
	 * @return changed by user name
	 */
	String getChangedByUserName();

	/**
	 * Gets changed at
	 *
	 * @return changed at
	 */
	Date getChangedAt();
}
