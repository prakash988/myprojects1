package com.bcpraha.prj.sdbp.bl.common.customer;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiEffectiveCustomerCategoryStructureInfo}
 * </p>
 * <p>
 * Description: Customer category structure info
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.06.2020 11:31
 */
public interface BCiEffectiveCustomerCategoryStructureInfo extends BCiCustomerCategoryInfo {

	/**
	 * @return parent customer category id
	 */
	BCcDataId getParentCustomerCategoryId();

	/**
	 * @return parent customer category code
	 */
	String getParentCustomerCategoryCode();

	/**
	 * @return parent customer category name
	 */
	String getParentCustomerCategoryName();

	/**
	 * @return sort order
	 */
	Integer getSortOrder();

	/**
	 * @return description
	 */
	String getDescription();

	/**
	 * @return demo car customer category
	 */
	boolean isDemoCarCustomerCategory();

	/**
	 * @return incentive type
	 */
	BCnCustomerCategoryIncentiveType getIncentiveType();

	/**
	 * @return active
	 */
	boolean isActive();

	/**
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * @return valid until
	 */
	Date getValidUntil();

	/**
	 * @return customer cluster id
	 */
	BCcDataId getCustomerClusterId();

	/**
	 * @return customer cluster code
	 */
	String getCustomerClusterCode();

	/**
	 * @return customer cluster name
	 */
	String getCustomerClusterName();

	/**
	 * @return created by user name
	 */
	String getCreatedByUserName();

	/**
	 * @return created at
	 */
	Date getCreatedAt();

	/**
	 * @return changed by user name
	 */
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	Date getChangedAt();

	/**
	 * @return customer category kpi identifier
	 */
	BCcDataId getCustomerCategoryKpiId();

	/**
	 * @return customer category kpi name
	 */
	String getCustomerCategoryKpiName();

}
